package io.javelin.security;

import java.time.Clock;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Process-local {@link IdempotencyStore}. Cheap and dependency-free, but entries
 * reset on restart and are not shared between instances. Use
 * {@link DatabaseIdempotencyStore} when more than one instance serves traffic.
 */
public final class MemoryIdempotencyStore implements IdempotencyStore {
    private final Clock clock;
    private final Map<String, Entry> entries = new ConcurrentHashMap<>();

    public MemoryIdempotencyStore() {
        this(Clock.systemUTC());
    }

    public MemoryIdempotencyStore(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public Lookup lookup(String key) {
        Objects.requireNonNull(key, "key");
        Entry entry = entries.get(key);
        if (entry == null || expired(entry)) {
            if (entry != null) {
                entries.remove(key, entry);
            }
            return new Lookup.Miss();
        }
        if (entry.response() == null) {
            return new Lookup.InProgress();
        }
        return new Lookup.Hit(entry.response().status(), entry.response().headers(), entry.response().body());
    }

    @Override
    public boolean claim(String key, Duration ttl) {
        Objects.requireNonNull(key, "key");
        long expiresAt = expiresAt(ttl);
        Entry claimed = new Entry(null, expiresAt);
        while (true) {
            Entry current = entries.putIfAbsent(key, claimed);
            if (current == null) {
                return true;
            }
            if (expired(current)) {
                if (entries.replace(key, current, claimed)) {
                    return true;
                }
                continue;
            }
            return false;
        }
    }

    @Override
    public void complete(String key, int status, Map<String, String> headers, byte[] body, Duration ttl) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(headers, "headers");
        Objects.requireNonNull(body, "body");
        entries.put(key, new Entry(
                new Stored(status, Map.copyOf(headers), body.clone()), expiresAt(ttl)));
    }

    @Override
    public void abandon(String key) {
        Objects.requireNonNull(key, "key");
        entries.computeIfPresent(key, (ignored, current) ->
                current.response() == null ? null : current);
    }

    @Override
    public long prune() {
        long removed = 0;
        for (Map.Entry<String, Entry> candidate : entries.entrySet()) {
            if (expired(candidate.getValue()) && entries.remove(candidate.getKey(), candidate.getValue())) {
                removed++;
            }
        }
        return removed;
    }

    private boolean expired(Entry entry) {
        return clock.millis() >= entry.expiresAt();
    }

    private long expiresAt(Duration ttl) {
        Objects.requireNonNull(ttl, "ttl");
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("ttl must be positive");
        }
        return clock.millis() + ttl.toMillis();
    }

    private record Entry(Stored response, long expiresAt) {
    }

    private record Stored(int status, Map<String, String> headers, byte[] body) {
    }
}
