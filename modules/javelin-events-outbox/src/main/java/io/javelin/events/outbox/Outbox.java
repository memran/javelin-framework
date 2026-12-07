package io.javelin.events.outbox;

import io.javelin.core.Database;
import io.javelin.core.Json;

import java.time.Clock;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Transactional outbox writer. Call {@link #append} inside the same
 * {@code db.transaction(...)} as the business writes; the row commits or rolls
 * back atomically with them. An {@link OutboxRelay} later publishes unpublished
 * rows to the queue, so broker failures can never lose an event or publish one
 * whose transaction failed.
 *
 * <p>When {@code queue.driver} is {@code database}, a plain
 * {@code Queue.dispatch} inside the transaction is already atomic and no outbox
 * is needed. Use this module with the file, Valkey, RabbitMQ and NATS backends.
 */
public final class Outbox {
    static final String TABLE = "javelin_outbox";
    private static final String CREATE_TABLE = "create table if not exists javelin_outbox ("
            + "id varchar(64) not null, "
            + "event_type varchar(255) not null, "
            + "payload text not null, "
            + "created_at bigint not null, "
            + "published_at bigint not null default 0, "
            + "primary key (id))";
    private static final String DELETE_PUBLISHED =
            "delete from javelin_outbox where published_at <> 0 and published_at < ?";

    private static final Clock CLOCK = Clock.systemUTC();

    private Outbox() {
    }

    /**
     * Creates the outbox table when it does not exist. Safe to call on every boot.
     */
    public static void ensureTable(Database database) {
        Objects.requireNonNull(database, "database");
        database.execute(CREATE_TABLE);
    }

    /**
     * Appends {@code event} to the outbox using the given database handle. Call
     * this with the transaction handle inside {@code db.transaction(...)} so the
     * row shares the transaction. Returns the outbox row id.
     */
    public static String append(Database database, Object event) {
        Objects.requireNonNull(database, "database");
        Objects.requireNonNull(event, "event");
        String id = UUID.randomUUID().toString();
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", id);
        row.put("event_type", event.getClass().getName());
        row.put("payload", Json.stringify(event));
        row.put("created_at", CLOCK.millis());
        row.put("published_at", 0L);
        database.table(TABLE).insert(row);
        return id;
    }

    /**
     * Deletes published rows older than {@code ageMillis}. Run it on a schedule
     * you already own; the relay only ever reads unpublished rows.
     */
    public static long prune(Database database, long ageMillis, Clock clock) {
        Objects.requireNonNull(database, "database");
        Objects.requireNonNull(clock, "clock");
        if (ageMillis < 0) {
            throw new IllegalArgumentException("ageMillis must not be negative");
        }
        return database.execute(DELETE_PUBLISHED, List.of(clock.millis() - ageMillis));
    }
}
