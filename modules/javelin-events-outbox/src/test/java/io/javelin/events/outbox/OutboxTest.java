package io.javelin.events.outbox;

import io.javelin.core.Database;
import io.javelin.core.Json;
import io.javelin.core.QueryBuilder;
import io.javelin.core.TransactionCallback;
import io.javelin.core.queue.Job;
import io.javelin.events.QueuedEvent;
import org.junit.jupiter.api.Test;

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
import static org.junit.jupiter.api.Assertions.assertTrue;

final class OutboxTest {
    @Test
    void appendsInsideATransactionAndRelayPublishesOnce() {
        FakeDatabase database = new FakeDatabase();
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        List<Job> published = new ArrayList<>();
        OutboxRelay relay = new OutboxRelay(database, published::add, 10, Duration.ofMillis(1), clock);

        Outbox.ensureTable(database);
        assertEquals(1, database.createTableStatements);

        String id = database.transaction(tx -> Outbox.append(tx, new OrderPlaced("order-1")));
        assertTrue(id != null && !id.isBlank());

        assertEquals(1, relay.relayOnce());
        assertEquals(0, relay.relayOnce());
        assertEquals(1, published.size());
        assertEquals("queued.event", published.get(0).subject());

        QueuedEvent envelope = Json.parse(published.get(0).payload(), QueuedEvent.class);
        assertEquals(OrderPlaced.class.getName(), envelope.eventType());
        assertTrue(envelope.payload().contains("order-1"));
    }

    @Test
    void failedPublishLeavesRowUnpublished() {
        FakeDatabase database = new FakeDatabase();
        Outbox.ensureTable(database);
        database.transaction(tx -> Outbox.append(tx, new OrderPlaced("order-9")));

        OutboxRelay failing = new OutboxRelay(database, job -> {
            throw new IllegalStateException("broker down");
        }, 10, Duration.ofMillis(1), Clock.systemUTC());

        assertThrows(IllegalStateException.class, failing::relayOnce);

        List<Job> published = new ArrayList<>();
        OutboxRelay relay = new OutboxRelay(database, published::add, 10, Duration.ofMillis(1), Clock.systemUTC());
        assertEquals(1, relay.relayOnce());
        assertEquals(1, published.size());
    }

    @Test
    void pruneDeletesOnlyOldPublishedRows() {
        FakeDatabase database = new FakeDatabase();
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        Outbox.ensureTable(database);
        List<Job> published = new ArrayList<>();
        OutboxRelay relay = new OutboxRelay(database, published::add, 10, Duration.ofMillis(1), clock);

        database.transaction(tx -> Outbox.append(tx, new OrderPlaced("old")));
        assertEquals(1, relay.relayOnce());

        clock.advance(Duration.ofHours(2));
        database.transaction(tx -> Outbox.append(tx, new OrderPlaced("fresh")));

        assertEquals(1, Outbox.prune(database, Duration.ofHours(1).toMillis(), clock));
        assertEquals(1, relay.relayOnce());
        assertEquals(2, published.size());
    }

    @Test
    void rejectsInvalidInput() {
        FakeDatabase database = new FakeDatabase();
        assertThrows(NullPointerException.class, () -> Outbox.append(null, new OrderPlaced("x")));
        assertThrows(NullPointerException.class, () -> Outbox.append(database, null));
        assertThrows(NullPointerException.class, () -> Outbox.ensureTable(null));
        assertThrows(IllegalArgumentException.class,
                () -> new OutboxRelay(database, job -> {
                }, 0, Duration.ofMillis(1), Clock.systemUTC()));
        assertThrows(IllegalArgumentException.class,
                () -> new OutboxRelay(database, job -> {
                }, 10, Duration.ofMillis(-1), Clock.systemUTC()));
        assertThrows(NullPointerException.class, () -> new OutboxRelay(null, job -> {
        }));
    }

    record OrderPlaced(String orderId) {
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

    /** Minimal Database double that understands the outbox's fixed statements. */
    private static final class FakeDatabase implements Database {
        private final Map<String, Map<String, Object>> rows = new LinkedHashMap<>();
        private int createTableStatements;

        @Override
        public QueryBuilder table(String table) {
            return new FakeQueryBuilder();
        }

        @Override
        public int execute(String sql) {
            if (sql.startsWith("create table if not exists javelin_outbox")) {
                createTableStatements++;
                return 0;
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public int execute(String sql, List<Object> bindings) {
            if (sql.startsWith("update javelin_outbox set published_at")) {
                Map<String, Object> row = rows.get(Objects.toString(bindings.get(1)));
                if (row == null || number(row.get("published_at")) != 0) {
                    return 0;
                }
                row.put("published_at", bindings.get(0));
                return 1;
            }
            if (sql.startsWith("delete from javelin_outbox")) {
                long cutoff = ((Number) bindings.get(0)).longValue();
                List<String> stale = new ArrayList<>();
                rows.forEach((id, row) -> {
                    long publishedAt = number(row.get("published_at"));
                    if (publishedAt != 0 && publishedAt < cutoff) {
                        stale.add(id);
                    }
                });
                stale.forEach(rows::remove);
                return stale.size();
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public List<Map<String, Object>> select(String sql, List<Object> bindings) {
            if (sql.startsWith("select id, event_type, payload from javelin_outbox")) {
                int limit = ((Number) bindings.get(0)).intValue();
                return rows.values().stream()
                        .filter(row -> number(row.get("published_at")) == 0)
                        .sorted((left, right) -> Long.compare(
                                number(left.get("created_at")), number(right.get("created_at"))))
                        .limit(limit)
                        .map(row -> {
                            Map<String, Object> copy = new LinkedHashMap<>();
                            copy.put("id", row.get("id"));
                            copy.put("event_type", row.get("event_type"));
                            copy.put("payload", row.get("payload"));
                            return copy;
                        })
                        .toList();
            }
            throw new IllegalStateException("Unexpected SQL: " + sql);
        }

        @Override
        public <T> T transaction(TransactionCallback<T> callback) {
            try {
                return callback.run(this);
            } catch (Exception exception) {
                throw new IllegalStateException("Transaction failed", exception);
            }
        }

        @Override
        public void close() {
        }

        private static long number(Object value) {
            return value instanceof Number number ? number.longValue() : 0L;
        }

        private final class FakeQueryBuilder implements QueryBuilder {
            @Override
            public QueryBuilder where(String column, Object value) {
                return this;
            }

            @Override
            public Optional<Map<String, Object>> first() {
                return Optional.empty();
            }

            @Override
            public List<Map<String, Object>> get() {
                return List.of();
            }

            @Override
            public List<Map<String, Object>> paginate(int page, int perPage) {
                return List.of();
            }

            @Override
            public long insert(Map<String, Object> values) {
                Map<String, Object> row = new LinkedHashMap<>(values);
                if (rows.putIfAbsent(Objects.toString(row.get("id")), row) != null) {
                    throw new IllegalStateException("Duplicate outbox id");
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
