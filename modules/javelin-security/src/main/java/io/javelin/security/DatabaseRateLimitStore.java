package io.javelin.security;

import io.javelin.core.Database;

import java.sql.SQLException;
import java.time.Clock;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * {@link RateLimitStore} backed by the application's {@link Database}, so
 * counters survive restarts and are shared by every instance. The table is
 * created lazily with {@code create table if not exists} on first use.
 *
 * <p>Increments are a single atomic {@code UPDATE}; concurrent first hits in a
 * new window resolve through the primary key. Call {@link #prune(Duration)}
 * on a schedule you already own (scheduler task, cron, admin endpoint) to
 * delete old windows.
 */
public final class DatabaseRateLimitStore implements RateLimitStore {
    static final String TABLE = "rate_limits";
    private static final String CREATE_TABLE = "create table if not exists rate_limits ("
            + "rate_key varchar(255) not null, "
            + "window_start bigint not null, "
            + "hit_count bigint not null, "
            + "primary key (rate_key, window_start))";
    private static final String INCREMENT =
            "update rate_limits set hit_count = hit_count + 1 where rate_key = ? and window_start = ?";
    private static final String DELETE_OLD = "delete from rate_limits where window_start < ?";

    private final Database database;
    private final Clock clock;
    private final AtomicBoolean initialized = new AtomicBoolean();

    public DatabaseRateLimitStore(Database database) {
        this(database, Clock.systemUTC());
    }

    public DatabaseRateLimitStore(Database database, Clock clock) {
        this.database = Objects.requireNonNull(database, "database");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public long increment(String key, Duration window) {
        Objects.requireNonNull(key, "key");
        long windowMillis = windowMillis(window);
        ensureTable();
        long windowStart = windowStart(windowMillis);
        if (database.execute(INCREMENT, List.of(key, windowStart)) == 0) {
            try {
                database.table(TABLE).insert(Map.of(
                        "rate_key", key, "window_start", windowStart, "hit_count", 1L));
                return 1;
            } catch (IllegalStateException conflict) {
                if (!isConflict(conflict)) {
                    throw conflict;
                }
                database.execute(INCREMENT, List.of(key, windowStart));
            }
        }
        return readCount(key, windowStart);
    }

    /**
     * Deletes windows older than the current one. Returns the deleted row count.
     */
    public long prune(Duration window) {
        long windowMillis = windowMillis(window);
        ensureTable();
        return database.execute(DELETE_OLD, List.of(windowStart(windowMillis)));
    }

    private long readCount(String key, long windowStart) {
        return ((Number) database.table(TABLE)
                .select("hit_count")
                .where("rate_key", key)
                .where("window_start", windowStart)
                .first()
                .orElseThrow(() -> new IllegalStateException("Rate limit row missing"))
                .get("hit_count")).longValue();
    }

    private void ensureTable() {
        if (initialized.compareAndSet(false, true)) {
            database.execute(CREATE_TABLE);
        }
    }

    private long windowStart(long windowMillis) {
        long now = clock.millis();
        return now - (now % windowMillis);
    }

    private static long windowMillis(Duration window) {
        Objects.requireNonNull(window, "window");
        if (window.isZero() || window.isNegative()) {
            throw new IllegalArgumentException("window must be positive");
        }
        return window.toMillis();
    }

    private static boolean isConflict(Throwable failure) {
        Throwable current = failure;
        while (current != null) {
            if (current instanceof SQLException sql
                    && sql.getSQLState() != null
                    && sql.getSQLState().startsWith("23")) {
                return true;
            }
            current = current.getCause();
        }
        return false;
    }
}
