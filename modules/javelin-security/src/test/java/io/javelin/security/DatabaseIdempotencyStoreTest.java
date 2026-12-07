package io.javelin.security;

import io.javelin.core.Database;
import io.javelin.core.QueryBuilder;
import io.javelin.core.TransactionCallback;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class DatabaseIdempotencyStoreTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void claimsCompletesHitsAndPrunes() {
        FakeDatabase database = new FakeDatabase();
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        DatabaseIdempotencyStore store = new DatabaseIdempotencyStore(database, clock);

        assertTrue(store.lookup("POST /pay:k1") instanceof IdempotencyStore.Lookup.Miss);
        assertTrue(store.claim("POST /pay:k1", TTL));
        assertFalse(store.claim("POST /pay:k1", TTL));
        assertTrue(store.lookup("POST /pay:k1") instanceof IdempotencyStore.Lookup.InProgress);

        store.complete("POST /pay:k1", 201, Map.of("Content-Type", "application/json"),
                "{\"id\":1}".getBytes(), TTL);
        IdempotencyStore.Lookup lookup = store.lookup("POST /pay:k1");
        assertTrue(lookup instanceof IdempotencyStore.Lookup.Hit hit && hit.status() == 201);
        assertEquals("{\"id\":1}", new String(((IdempotencyStore.Lookup.Hit) lookup).body()));

        store.abandon("POST /pay:k1");
        assertTrue(store.lookup("POST /pay:k1") instanceof IdempotencyStore.Lookup.Hit);

        assertTrue(store.claim("POST /pay:k2", Duration.ofMinutes(10)));
        clock.advance(Duration.ofMinutes(11));
        assertTrue(store.lookup("POST /pay:k2") instanceof IdempotencyStore.Lookup.Miss);
        assertTrue(store.claim("POST /pay:k2", Duration.ofMinutes(10)));

        assertTrue(store.claim("POST /pay:k3", Duration.ofMinutes(10)));
        clock.advance(Duration.ofMinutes(11));
        assertEquals(2, store.prune());
        assertEquals(1, database.createTableStatements);
    }

    @Test
    void survivesLostClaimRace() {
        FakeDatabase database = new FakeDatabase();
        DatabaseIdempotencyStore store = new DatabaseIdempotencyStore(database, Clock.systemUTC());
        database.failNextInsertAsConflict = true;

        assertFalse(store.claim("POST /pay:k9", TTL));
        assertTrue(store.lookup("POST /pay:k9") instanceof IdempotencyStore.Lookup.InProgress);
    }

    @Test
    void rejectsInvalidInput() {
        FakeDatabase database = new FakeDatabase();
        DatabaseIdempotencyStore store = new DatabaseIdempotencyStore(database, Clock.systemUTC());
        assertThrows(NullPointerException.class, () -> store.lookup(null));
        assertThrows(NullPointerException.class, () -> store.claim(null, TTL));
        assertThrows(IllegalArgumentException.class, () -> store.claim("k", Duration.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> store.complete("k", 200, Map.of(), new byte[0], Duration.ZERO));
        assertThrows(NullPointerException.class, () -> new DatabaseIdempotencyStore(null));
    }

    private static final class MutableClock extends Clock {
        private Instant now;

        private MutableClock(Instant now) {
            this.now = now;
        }

        private void advance(Duration duration) {
            now = now.plus(duration);
        }

        @Override
        public ZoneId getZone() {
            return ZoneId.of("UTC");
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return now;
        }
    }

    /** Minimal Database double that understands the store's fixed statements. */
    private static final class FakeDatabase implements Database {
        private final Map<String, Map<String, Object>> rows = new LinkedHashMap<>();
        private int createTableStatements;
        private boolean failNextInsertAsConflict;

        @Override
        public QueryBuilder table(String table) {
            return new FakeQueryBuilder();
        }

        @Override
        public int execute(String sql) {
            if (sql.startsWith("create table if not exists idempotency_keys")) {
                createTableStatements++;
                return 0;
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public int execute(String sql, List<Object> bindings) {
            if (sql.startsWith("update idempotency_keys set state")) {
                String key = Objects.toString(bindings.get(4));
                Map<String, Object> row = rows.get(key);
                if (row == null) {
                    return 0;
                }
                row.put("state", "COMPLETED");
                row.put("status_code", bindings.get(0));
                row.put("headers", bindings.get(1));
                row.put("body", bindings.get(2));
                row.put("expires_at", bindings.get(3));
                return 1;
            }
            if (sql.startsWith("delete from idempotency_keys where expires_at")) {
                long cutoff = ((Number) bindings.get(0)).longValue();
                List<String> stale = new ArrayList<>();
                rows.forEach((rowKey, row) -> {
                    if (((Number) row.get("expires_at")).longValue() <= cutoff) {
                        stale.add(rowKey);
                    }
                });
                stale.forEach(rows::remove);
                return stale.size();
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public <T> T transaction(TransactionCallback<T> callback) {
            try {
                return callback.run(this);
            } catch (Exception exception) {
                throw new IllegalStateException(exception);
            }
        }

        @Override
        public void close() {
        }

        private final class FakeQueryBuilder implements QueryBuilder {
            private String key;
            private String state;
            private List<String> columns = List.of();

            @Override
            public QueryBuilder where(String column, Object value) {
                if ("idempotency_key".equals(column)) {
                    key = Objects.toString(value);
                } else if ("state".equals(column)) {
                    state = Objects.toString(value);
                }
                return this;
            }

            @Override
            public QueryBuilder select(String... columns) {
                this.columns = List.of(columns);
                return this;
            }

            @Override
            public Optional<Map<String, Object>> first() {
                Map<String, Object> row = rows.get(key);
                if (row == null) {
                    return Optional.empty();
                }
                Map<String, Object> copy = new LinkedHashMap<>();
                (columns.isEmpty() ? row.keySet() : columns).forEach(column -> copy.put(column, row.get(column)));
                return Optional.of(copy);
            }

            @Override
            public List<Map<String, Object>> get() {
                return first().map(List::of).orElseGet(List::of);
            }

            @Override
            public List<Map<String, Object>> paginate(int page, int perPage) {
                return get();
            }

            @Override
            public long insert(Map<String, Object> values) {
                if (failNextInsertAsConflict) {
                    failNextInsertAsConflict = false;
                    rows.put(Objects.toString(values.get("idempotency_key")),
                            row(Objects.toString(values.get("idempotency_key")),
                                    "IN_PROGRESS", 0, "", "", number(values.get("expires_at"))));
                    throw new IllegalStateException("Insert failed",
                            new SQLException("duplicate key", "23505"));
                }
                Map<String, Object> row = new LinkedHashMap<>(values);
                row.putIfAbsent("state", "IN_PROGRESS");
                row.putIfAbsent("status_code", 0);
                row.putIfAbsent("headers", "");
                row.putIfAbsent("body", Base64.getEncoder().encodeToString(new byte[0]));
                if (rows.putIfAbsent(Objects.toString(row.get("idempotency_key")), row) != null) {
                    throw new IllegalStateException("Insert failed",
                            new SQLException("duplicate key", "23505"));
                }
                return 1;
            }

            @Override
            public int update(Map<String, Object> values) {
                return 0;
            }

            @Override
            public int delete() {
                Map<String, Object> row = rows.get(key);
                if (row == null) {
                    return 0;
                }
                if (state != null && !state.equals(String.valueOf(row.get("state")))) {
                    return 0;
                }
                rows.remove(key);
                return 1;
            }

            private static Map<String, Object> row(String key, String state, int status,
                    String headers, String body, long expiresAt) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("idempotency_key", key);
                row.put("state", state);
                row.put("status_code", status);
                row.put("headers", headers);
                row.put("body", body);
                row.put("expires_at", expiresAt);
                return row;
            }

            private static long number(Object value) {
                return value instanceof Number number ? number.longValue() : 0L;
            }
        }
    }
}
