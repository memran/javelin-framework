package io.javelin.security;

import io.javelin.core.Database;
import io.javelin.core.Json;
import io.javelin.core.security.Authenticated;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * {@link ApiTokenStore} backed by the application's {@link Database}, so tokens
 * survive restarts and revocations apply to every instance. The table is
 * created lazily with {@code create table if not exists} on first use.
 *
 * <p>Only SHA-256 hashes of token secrets are stored. Expired tokens behave as
 * unknown on verification and are removed lazily; call {@link #prune()} on a
 * schedule you already own to reclaim the rest.
 */
public final class DatabaseApiTokenStore implements ApiTokenStore {
    static final String TABLE = "api_tokens";
    private static final String CREATE_TABLE = "create table if not exists api_tokens ("
            + "token_id varchar(32) not null, "
            + "secret_hash varchar(64) not null, "
            + "subject varchar(255) not null, "
            + "permissions text not null default '[]', "
            + "expires_at bigint not null, "
            + "revoked integer not null default 0, "
            + "primary key (token_id))";
    private static final String REVOKE = "update api_tokens set revoked = 1 where token_id = ? and revoked = 0";
    private static final String REVOKE_ALL = "update api_tokens set revoked = 1 where subject = ? and revoked = 0";
    private static final String DELETE_EXPIRED = "delete from api_tokens where expires_at <= ?";

    private static final SecureRandom RANDOM = new SecureRandom();

    private final Database database;
    private final Clock clock;
    private final java.util.concurrent.atomic.AtomicBoolean initialized = new java.util.concurrent.atomic.AtomicBoolean();

    public DatabaseApiTokenStore(Database database) {
        this(database, Clock.systemUTC());
    }

    public DatabaseApiTokenStore(Database database, Clock clock) {
        this.database = Objects.requireNonNull(database, "database");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public CreatedToken create(String subject, Set<String> permissions, Duration ttl) {
        Objects.requireNonNull(subject, "subject");
        if (subject.isBlank()) {
            throw new IllegalArgumentException("subject must not be blank");
        }
        Objects.requireNonNull(ttl, "ttl");
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("ttl must be positive");
        }
        ensureTable();
        Set<String> granted = permissions == null ? Set.of() : Set.copyOf(permissions);
        for (int attempt = 0; attempt < 4; attempt++) {
            String id = randomId();
            String secret = randomSecret();
            long expiresAt = clock.millis() + ttl.toMillis();
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("token_id", id);
            row.put("secret_hash", hex(hash(secret)));
            row.put("subject", subject);
            row.put("permissions", Json.stringify(new ArrayList<>(granted)));
            row.put("expires_at", expiresAt);
            row.put("revoked", 0);
            try {
                database.table(TABLE).insert(row);
                return new CreatedToken(id, "jvt_" + id + "." + secret, expiresAt);
            } catch (IllegalStateException conflict) {
                if (!isConflict(conflict)) {
                    throw conflict;
                }
            }
        }
        throw new IllegalStateException("Unable to issue a unique token id");
    }

    @Override
    public Optional<Authenticated> verify(String rawToken) {
        Parsed parsed = parse(rawToken);
        if (parsed == null) {
            return Optional.empty();
        }
        ensureTable();
        Optional<Map<String, Object>> found = database.table(TABLE)
                .select("secret_hash", "subject", "permissions", "expires_at", "revoked")
                .where("token_id", parsed.id())
                .first();
        if (found.isEmpty()) {
            return Optional.empty();
        }
        Map<String, Object> row = found.get();
        if (number(row.get("revoked")) != 0 || number(row.get("expires_at")) <= clock.millis()) {
            return Optional.empty();
        }
        if (!MessageDigest.isEqual(hash(parsed.secret()), unhex(String.valueOf(row.get("secret_hash"))))) {
            return Optional.empty();
        }
        return Optional.of(new Authenticated(String.valueOf(row.get("subject")), permissionsOf(row)));
    }

    @Override
    public boolean revoke(String tokenId) {
        Objects.requireNonNull(tokenId, "tokenId");
        ensureTable();
        return database.execute(REVOKE, List.of(tokenId)) == 1;
    }

    @Override
    public long revokeAll(String subject) {
        Objects.requireNonNull(subject, "subject");
        ensureTable();
        return database.execute(REVOKE_ALL, List.of(subject));
    }

    /**
     * Deletes expired tokens. Returns the deleted row count.
     */
    @Override
    public long prune() {
        ensureTable();
        return database.execute(DELETE_EXPIRED, List.of(clock.millis()));
    }

    private void ensureTable() {
        if (initialized.compareAndSet(false, true)) {
            database.execute(CREATE_TABLE);
        }
    }

    private record Parsed(String id, String secret) {
    }

    private static Parsed parse(String rawToken) {
        if (rawToken == null || !rawToken.startsWith("jvt_")) {
            return null;
        }
        String rest = rawToken.substring(4);
        int dot = rest.indexOf('.');
        if (dot <= 0 || dot == rest.length() - 1) {
            return null;
        }
        return new Parsed(rest.substring(0, dot), rest.substring(dot + 1));
    }

    static byte[] hash(String secret) {
        try {
            return MessageDigest.getInstance("SHA-256")
                    .digest(secret.getBytes(StandardCharsets.UTF_8));
        } catch (Exception exception) {
            throw new IllegalStateException("SHA-256 is not available", exception);
        }
    }

    private static String hex(byte[] bytes) {
        StringBuilder hex = new StringBuilder(bytes.length * 2);
        for (byte value : bytes) {
            hex.append(Character.forDigit((value >> 4) & 0xF, 16));
            hex.append(Character.forDigit(value & 0xF, 16));
        }
        return hex.toString();
    }

    private static byte[] unhex(String hex) {
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("Invalid hex hash");
        }
        byte[] bytes = new byte[hex.length() / 2];
        for (int index = 0; index < bytes.length; index++) {
            bytes[index] = (byte) Integer.parseInt(hex, index * 2, index * 2 + 2, 16);
        }
        return bytes;
    }

    @SuppressWarnings("unchecked")
    private static Set<String> permissionsOf(Map<String, Object> row) {
        Object raw = row.get("permissions");
        if (raw == null || String.valueOf(raw).isBlank()) {
            return Set.of();
        }
        List<Object> parsed = Json.parse(String.valueOf(raw), List.class);
        Set<String> permissions = new java.util.LinkedHashSet<>();
        for (Object permission : parsed) {
            permissions.add(String.valueOf(permission));
        }
        return permissions;
    }

    private static long number(Object value) {
        return value instanceof Number number ? number.longValue() : 0L;
    }

    private static String randomId() {
        byte[] bytes = new byte[8];
        RANDOM.nextBytes(bytes);
        StringBuilder id = new StringBuilder(16);
        for (byte value : bytes) {
            id.append(Character.forDigit((value >> 4) & 0xF, 16));
            id.append(Character.forDigit(value & 0xF, 16));
        }
        return id.toString();
    }

    private static String randomSecret() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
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
