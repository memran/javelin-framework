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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class DatabaseApiTokenStoreTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void issuesVerifiesRevokesAndPrunes() {
        FakeDatabase database = new FakeDatabase();
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        DatabaseApiTokenStore store = new DatabaseApiTokenStore(database, clock);

        ApiTokenStore.CreatedToken first = store.create("alice", Set.of("users.read"), TTL);
        ApiTokenStore.CreatedToken second = store.create("alice", Set.of(), TTL);
        assertEquals(1, database.createTableStatements);

        assertTrue(store.verify(first.token()).isPresent());
        assertEquals("alice", store.verify(first.token()).orElseThrow().subject());
        assertTrue(store.verify(first.token()).orElseThrow().hasPermission("users.read"));
        assertTrue(store.verify("Bearer no").isEmpty());

        assertTrue(store.revoke(first.id()));
        assertFalse(store.revoke(first.id()));
        assertTrue(store.verify(first.token()).isEmpty());

        assertEquals(1, store.revokeAll("alice"));
        assertTrue(store.verify(second.token()).isEmpty());

        ApiTokenStore.CreatedToken expiring = store.create("bob", Set.of(), Duration.ofMinutes(10));
        clock.advance(Duration.ofMinutes(11));
        assertTrue(store.verify(expiring.token()).isEmpty());
        assertEquals(1, store.prune());
    }

    @Test
    void rejectsInvalidInput() {
        FakeDatabase database = new FakeDatabase();
        DatabaseApiTokenStore store = new DatabaseApiTokenStore(database, Clock.systemUTC());
        assertThrows(NullPointerException.class, () -> store.create(null, Set.of(), TTL));
        assertThrows(IllegalArgumentException.class, () -> store.create("  ", Set.of(), TTL));
        assertThrows(IllegalArgumentException.class, () -> store.create("alice", Set.of(), Duration.ZERO));
        assertThrows(NullPointerException.class, () -> store.revoke(null));
        assertThrows(NullPointerException.class, () -> store.revokeAll(null));
        assertThrows(NullPointerException.class, () -> new DatabaseApiTokenStore(null));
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

        @Override
        public QueryBuilder table(String table) {
            return new FakeQueryBuilder();
        }

        @Override
        public int execute(String sql) {
            if (sql.startsWith("create table if not exists api_tokens")) {
                createTableStatements++;
                return 0;
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public int execute(String sql, List<Object> bindings) {
            if (sql.startsWith("update api_tokens set revoked = 1 where token_id")) {
                Map<String, Object> row = rows.get(Objects.toString(bindings.get(0)));
                if (row == null || number(row.get("revoked")) != 0) {
                    return 0;
                }
                row.put("revoked", 1);
                return 1;
            }
            if (sql.startsWith("update api_tokens set revoked = 1 where subject")) {
                String subject = Objects.toString(bindings.get(0));
                int revoked = 0;
                for (Map<String, Object> row : rows.values()) {
                    if (subject.equals(String.valueOf(row.get("subject"))) && number(row.get("revoked")) == 0) {
                        row.put("revoked", 1);
                        revoked++;
                    }
                }
                return revoked;
            }
            if (sql.startsWith("delete from api_tokens where expires_at")) {
                long cutoff = ((Number) bindings.get(0)).longValue();
                List<String> stale = new ArrayList<>();
                rows.forEach((id, row) -> {
                    if (number(row.get("expires_at")) <= cutoff) {
                        stale.add(id);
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

        private static long number(Object value) {
            return value instanceof Number number ? number.longValue() : 0L;
        }

        private final class FakeQueryBuilder implements QueryBuilder {
            private String tokenId;
            private List<String> columns = List.of();

            @Override
            public QueryBuilder where(String column, Object value) {
                if ("token_id".equals(column)) {
                    tokenId = Objects.toString(value);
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
                Map<String, Object> row = rows.get(tokenId);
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
                Map<String, Object> row = new LinkedHashMap<>(values);
                if (rows.putIfAbsent(Objects.toString(row.get("token_id")), row) != null) {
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
                return 0;
            }
        }
    }
}
