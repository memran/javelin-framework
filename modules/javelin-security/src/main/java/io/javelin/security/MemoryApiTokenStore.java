package io.javelin.security;

import io.javelin.core.security.Authenticated;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Duration;
import java.util.Base64;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Process-local {@link ApiTokenStore}. Cheap and dependency-free, but tokens
 * reset on restart and are not shared between instances. Use
 * {@link DatabaseApiTokenStore} when more than one instance serves traffic.
 */
public final class MemoryApiTokenStore implements ApiTokenStore {
    private static final SecureRandom RANDOM = new SecureRandom();

    private final Clock clock;
    private final Map<String, Entry> entries = new ConcurrentHashMap<>();

    public MemoryApiTokenStore() {
        this(Clock.systemUTC());
    }

    public MemoryApiTokenStore(Clock clock) {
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
        Set<String> granted = permissions == null ? Set.of() : Set.copyOf(permissions);
        while (true) {
            String id = randomId();
            String secret = randomSecret();
            long expiresAt = clock.millis() + ttl.toMillis();
            Entry entry = new Entry(hash(secret), subject, granted, expiresAt, false);
            if (entries.putIfAbsent(id, entry) == null) {
                return new CreatedToken(id, "jvt_" + id + "." + secret, expiresAt);
            }
        }
    }

    @Override
    public Optional<Authenticated> verify(String rawToken) {
        Parsed parsed = parse(rawToken);
        if (parsed == null) {
            return Optional.empty();
        }
        Entry entry = entries.get(parsed.id());
        if (entry == null || entry.revoked() || entry.expiresAt() <= clock.millis()) {
            return Optional.empty();
        }
        if (!MessageDigest.isEqual(hash(parsed.secret()), entry.secretHash())) {
            return Optional.empty();
        }
        return Optional.of(new Authenticated(entry.subject(), entry.permissions()));
    }

    @Override
    public boolean revoke(String tokenId) {
        Objects.requireNonNull(tokenId, "tokenId");
        java.util.concurrent.atomic.AtomicBoolean revokedNow = new java.util.concurrent.atomic.AtomicBoolean();
        Entry result = entries.computeIfPresent(tokenId, (ignored, current) -> {
            if (current.revoked()) {
                return current;
            }
            revokedNow.set(true);
            return new Entry(current.secretHash(), current.subject(), current.permissions(),
                    current.expiresAt(), true);
        });
        return result != null && revokedNow.get();
    }

    @Override
    public long revokeAll(String subject) {
        Objects.requireNonNull(subject, "subject");
        long revoked = 0;
        for (Map.Entry<String, Entry> candidate : entries.entrySet()) {
            Entry current = candidate.getValue();
            if (!current.revoked() && current.subject().equals(subject)
                    && entries.replace(candidate.getKey(), current,
                            new Entry(current.secretHash(), current.subject(), current.permissions(),
                                    current.expiresAt(), true))) {
                revoked++;
            }
        }
        return revoked;
    }

    @Override
    public long prune() {
        long removed = 0;
        for (Map.Entry<String, Entry> candidate : entries.entrySet()) {
            if (candidate.getValue().expiresAt() <= clock.millis()
                    && entries.remove(candidate.getKey(), candidate.getValue())) {
                removed++;
            }
        }
        return removed;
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

    private record Entry(byte[] secretHash, String subject, Set<String> permissions,
            long expiresAt, boolean revoked) {
    }
}
