package io.javelin.events.outbox;

import io.javelin.core.Database;
import io.javelin.core.queue.Job;
import io.javelin.events.QueuedEvent;

import java.time.Clock;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Publishes unpublished outbox rows to the queue and marks them published.
 *
 * <p>Delivery is at-least-once: a crash between publishing and marking can
 * republish a row, so queued listeners must be idempotent. Each row is
 * published and marked inside one database transaction, so a relay crash never
 * loses an event.
 */
public final class OutboxRelay implements AutoCloseable {
    private static final String UNPUBLISHED =
            "select id, event_type, payload from javelin_outbox"
                    + " where published_at = 0 order by created_at limit ?";
    private static final String MARK_PUBLISHED =
            "update javelin_outbox set published_at = ? where id = ? and published_at = 0";

    private final Database database;
    private final Consumer<Job> publisher;
    private final int batchSize;
    private final Duration pollInterval;
    private final Clock clock;

    private volatile boolean running;
    private Thread loop;

    public OutboxRelay(Database database, Consumer<Job> publisher) {
        this(database, publisher, 50, Duration.ofMillis(500), Clock.systemUTC());
    }

    public OutboxRelay(Database database, Consumer<Job> publisher, int batchSize, Duration pollInterval) {
        this(database, publisher, batchSize, pollInterval, Clock.systemUTC());
    }

    public OutboxRelay(Database database, Consumer<Job> publisher, int batchSize,
            Duration pollInterval, Clock clock) {
        this.database = Objects.requireNonNull(database, "database");
        this.publisher = Objects.requireNonNull(publisher, "publisher");
        if (batchSize < 1) {
            throw new IllegalArgumentException("batchSize must be at least 1");
        }
        this.batchSize = batchSize;
        this.pollInterval = Objects.requireNonNull(pollInterval, "pollInterval");
        if (pollInterval.isNegative()) {
            throw new IllegalArgumentException("pollInterval must not be negative");
        }
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        Outbox.ensureTable(database);
        loop = Thread.ofPlatform().daemon(true).name("javelin-outbox-relay").start(this::loop);
    }

    /** Publishes one batch of unpublished rows. Returns the published count. */
    public int relayOnce() {
        List<Map<String, Object>> rows = database.select(UNPUBLISHED, List.of(batchSize));
        int published = 0;
        for (Map<String, Object> row : rows) {
            String id = Objects.toString(row.get("id"));
            String eventType = Objects.toString(row.get("event_type"));
            String payload = Objects.toString(row.get("payload"));
            long now = clock.millis();
            database.transaction(tx -> {
                publisher.accept(Job.of("queued.event", new QueuedEvent(eventType, payload)));
                return tx.execute(MARK_PUBLISHED, List.of(now, id));
            });
            published++;
        }
        return published;
    }

    private void loop() {
        while (running) {
            try {
                if (relayOnce() == 0) {
                    Thread.sleep(pollInterval.toMillis());
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            } catch (RuntimeException exception) {
                // A failed poll must not kill the relay; retry on the next tick.
                try {
                    Thread.sleep(pollInterval.toMillis());
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    @Override
    public void close() {
        running = false;
        if (loop != null) {
            loop.interrupt();
        }
    }
}
