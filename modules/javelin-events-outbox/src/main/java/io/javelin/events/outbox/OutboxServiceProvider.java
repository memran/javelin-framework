package io.javelin.events.outbox;

import io.javelin.core.Application;
import io.javelin.core.Database;
import io.javelin.core.ServiceProvider;
import io.javelin.queue.JobQueue;

import java.time.Duration;

/**
 * Starts an {@link OutboxRelay} when {@code events.outbox.enabled} is true.
 * Requires a {@code Database} and a {@code JobQueue}; without both, registration
 * silently does nothing. The relay publishes through the configured queue, so
 * the {@code queued.event} handler registered by {@code EventServiceProvider}
 * receives outbox rows unchanged.
 *
 * <pre>{@code
 * events:
 *   outbox:
 *     enabled: true
 *     batch_size: 50
 *     poll_interval_ms: 500
 * }</pre>
 */
public final class OutboxServiceProvider implements ServiceProvider {
    @Override
    public void register(Application app) {
        if (!app.config().getBoolean("events.outbox.enabled").orElse(false)) {
            return;
        }
        if (!app.has(Database.class) || !app.has(JobQueue.class)) {
            return;
        }
        int batchSize = app.config().getInt("events.outbox.batch_size", 50);
        long pollIntervalMs = app.config().getLong("events.outbox.poll_interval_ms", 500);
        app.singleton(OutboxRelay.class, () -> new OutboxRelay(
                app.make(Database.class),
                job -> app.make(JobQueue.class).dispatch(job),
                batchSize,
                Duration.ofMillis(pollIntervalMs)));
    }

    @Override
    public void boot(Application app) {
        if (!app.has(OutboxRelay.class)) {
            return;
        }
        Outbox.ensureTable(app.make(Database.class));
        app.make(OutboxRelay.class).start();
    }

    @Override
    public void shutdown(Application app) {
        if (app.has(OutboxRelay.class)) {
            app.make(OutboxRelay.class).close();
        }
    }
}
