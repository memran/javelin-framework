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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

final class DatabaseRateLimitStoreTest {
    private static final Duration WINDOW = Duration.ofMinutes(1);

    @Test
    void incrementsReadsAndPrunesWindows() {
        FakeDatabase database = new FakeDatabase();
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        DatabaseRateLimitStore store = new DatabaseRateLimitStore(database, clock);

        assertEquals(1, store.increment("1.2.3.4", WINDOW));
        assertEquals(2, store.increment("1.2.3.4", WINDOW));
        assertEquals(1, database.createTableStatements);

        clock.advance(Duration.ofSeconds(61));
        assertEquals(1, store.increment("1.2.3.4", WINDOW));

        assertEquals(1, store.prune(WINDOW));
        assertEquals(1, database.rows.size());
    }

    @Test
    void survivesLostInsertRace() {
        FakeDatabase database = new FakeDatabase();
        DatabaseRateLimitStore store = new DatabaseRateLimitStore(database, Clock.systemUTC());
        database.failNextInsertAsConflict = true;

        assertEquals(2, store.increment("1.2.3.4", WINDOW));
    }

    @Test
    void rejectsInvalidInput() {
        FakeDatabase database = new FakeDatabase();
        DatabaseRateLimitStore store = new DatabaseRateLimitStore(database, Clock.systemUTC());
        assertThrows(NullPointerException.class, () -> store.increment(null, WINDOW));
        assertThrows(NullPointerException.class, () -> store.increment("key", null));
        assertThrows(IllegalArgumentException.class, () -> store.increment("key", Duration.ZERO));
        assertThrows(NullPointerException.class, () -> new DatabaseRateLimitStore(null));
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

    /** Minimal Database double that understands the store's three fixed statements. */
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
            if (sql.startsWith("create table if not exists rate_limits")) {
                createTableStatements++;
                return 0;
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public int execute(String sql, List<Object> bindings) {
            if (sql.startsWith("update rate_limits set hit_count")) {
                Map<String, Object> row = rows.get(key(bindings.get(0), bindings.get(1)));
                if (row == null) {
                    return 0;
                }
                row.put("hit_count", ((Number) row.get("hit_count")).longValue() + 1);
                return 1;
            }
            if (sql.startsWith("delete from rate_limits")) {
                long cutoff = ((Number) bindings.get(0)).longValue();
                List<String> stale = new ArrayList<>();
                rows.forEach((rowKey, row) -> {
                    if (((Number) row.get("window_start")).longValue() < cutoff) {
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

        private static String key(Object rateKey, Object windowStart) {
            return rateKey + "|" + windowStart;
        }

        private final class FakeQueryBuilder implements QueryBuilder {
            private String rateKey;
            private Object windowStart;
            private List<String> columns = List.of();

            @Override
            public QueryBuilder where(String column, Object value) {
                if ("rate_key".equals(column)) {
                    rateKey = Objects.toString(value);
                } else if ("window_start".equals(column)) {
                    windowStart = value;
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
                Map<String, Object> row = rows.get(rateKey + "|" + windowStart);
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
                    rows.put(key(values.get("rate_key"), values.get("window_start")),
                            new LinkedHashMap<>(Map.of("rate_key", values.get("rate_key"),
                                    "window_start", values.get("window_start"), "hit_count", 1L)));
                    throw new IllegalStateException("Insert failed",
                            new SQLException("duplicate key", "23505"));
                }
                Map<String, Object> row = new LinkedHashMap<>(values);
                if (rows.putIfAbsent(key(row.get("rate_key"), row.get("window_start")), row) != null) {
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
