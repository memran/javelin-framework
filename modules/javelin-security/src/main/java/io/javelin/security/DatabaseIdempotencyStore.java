package io.javelin.security;

import io.javelin.core.Database;
import io.javelin.core.Json;

import java.sql.SQLException;
import java.time.Clock;
import java.time.Duration;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * {@link IdempotencyStore} backed by the application's {@link Database}, so
 * entries survive restarts and are shared by every instance. The table is
 * created lazily with {@code create table if not exists} on first use.
 *
 * <p>Claims are a single {@code INSERT}; concurrent first claims for the same
 * key resolve through the primary key. Expired rows are removed lazily on
 * lookup; call {@link #prune()} on a schedule you already own to reclaim the
 * rest.
 */
public final class DatabaseIdempotencyStore implements IdempotencyStore {
    static final String TABLE = "idempotency_keys";
    private static final String CREATE_TABLE = "create table if not exists idempotency_keys ("
            + "idempotency_key varchar(255) not null, "
            + "state varchar(16) not null, "
            + "status_code integer not null default 0, "
            + "headers text not null default '', "
            + "body text not null default '', "
            + "expires_at bigint not null, "
            + "primary key (idempotency_key))";
    private static final String COMPLETE =
            "update idempotency_keys set state = 'COMPLETED', status_code = ?,"
                    + " headers = ?, body = ?, expires_at = ? where idempotency_key = ?";
    private static final String DELETE_EXPIRED = "delete from idempotency_keys where expires_at <= ?";

    private static final String IN_PROGRESS = "IN_PROGRESS";

    private final Database database;
    private final Clock clock;
    private final java.util.concurrent.atomic.AtomicBoolean initialized = new java.util.concurrent.atomic.AtomicBoolean();

    public DatabaseIdempotencyStore(Database database) {
        this(database, Clock.systemUTC());
    }

    public DatabaseIdempotencyStore(Database database, Clock clock) {
        this.database = Objects.requireNonNull(database, "database");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public Lookup lookup(String key) {
        Objects.requireNonNull(key, "key");
        ensureTable();
        Map<String, Object> row = database.table(TABLE)
                .select("state", "status_code", "headers", "body", "expires_at")
                .where("idempotency_key", key)
                .first()
                .orElse(null);
        if (row == null) {
            return new Lookup.Miss();
        }
        if (longValue(row.get("expires_at")) <= clock.millis()) {
            delete(key);
            return new Lookup.Miss();
        }
        if (IN_PROGRESS.equals(String.valueOf(row.get("state")))) {
            return new Lookup.InProgress();
        }
        Map<String, String> headers = headersOf(String.valueOf(row.get("headers")));
        byte[] body = Base64.getDecoder().decode(String.valueOf(row.get("body")));
        return new Lookup.Hit(intValue(row.get("status_code")), headers, body);
    }

    @Override
    public boolean claim(String key, Duration ttl) {
        Objects.requireNonNull(key, "key");
        ensureTable();
        if (insert(key, ttl)) {
            return true;
        }
        // Lost the primary-key race. A stale expired row may be blocking us.
        if (lookup(key) instanceof Lookup.Miss && insert(key, ttl)) {
            return true;
        }
        return false;
    }

    @Override
    public void complete(String key, int status, Map<String, String> headers, byte[] body, Duration ttl) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(headers, "headers");
        Objects.requireNonNull(body, "body");
        ensureTable();
        long expiresAt = expiresAt(ttl);
        String encodedHeaders = Json.stringify(new LinkedHashMap<>(headers));
        String encodedBody = Base64.getEncoder().encodeToString(body);
        database.execute(COMPLETE, List.of(status, encodedHeaders, encodedBody, expiresAt, key));
    }

    @Override
    public void abandon(String key) {
        Objects.requireNonNull(key, "key");
        ensureTable();
        database.table(TABLE)
                .where("idempotency_key", key)
                .where("state", IN_PROGRESS)
                .delete();
    }

    /**
     * Deletes expired entries. Returns the deleted row count.
     */
    @Override
    public long prune() {
        ensureTable();
        return database.execute(DELETE_EXPIRED, List.of(clock.millis()));
    }

    private boolean insert(String key, Duration ttl) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("idempotency_key", key);
        row.put("state", IN_PROGRESS);
        row.put("expires_at", expiresAt(ttl));
        try {
            database.table(TABLE).insert(row);
            return true;
        } catch (IllegalStateException conflict) {
            if (!isConflict(conflict)) {
                throw conflict;
            }
            return false;
        }
    }

    private void delete(String key) {
        database.table(TABLE).where("idempotency_key", key).delete();
    }

    private void ensureTable() {
        if (initialized.compareAndSet(false, true)) {
            database.execute(CREATE_TABLE);
        }
    }

    private long expiresAt(Duration ttl) {
        Objects.requireNonNull(ttl, "ttl");
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("ttl must be positive");
        }
        return clock.millis() + ttl.toMillis();
    }

    @SuppressWarnings("unchecked")
    private static Map<String, String> headersOf(String json) {
        if (json == null || json.isBlank()) {
            return Map.of();
        }
        Map<String, Object> parsed = Json.parse(json, Map.class);
        Map<String, String> headers = new LinkedHashMap<>();
        parsed.forEach((name, value) -> headers.put(String.valueOf(name), String.valueOf(value)));
        return headers;
    }

    private static long longValue(Object value) {
        return value instanceof Number number ? number.longValue() : 0L;
    }

    private static int intValue(Object value) {
        return value instanceof Number number ? number.intValue() : 0;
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
