package io.javelin.security;

import java.time.Clock;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Process-local {@link RateLimitStore}. Cheap and dependency-free, but counters
 * reset on restart and are not shared between instances. Use
 * {@link DatabaseRateLimitStore} when more than one instance serves traffic.
 */
public final class MemoryRateLimitStore implements RateLimitStore {
    private final Clock clock;
    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    public MemoryRateLimitStore() {
        this(Clock.systemUTC());
    }

    public MemoryRateLimitStore(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public long increment(String key, Duration window) {
        Objects.requireNonNull(key, "key");
        long windowMillis = windowMillis(window);
        long now = clock.millis();
        AtomicLong hits = new AtomicLong();
        buckets.compute(key, (ignored, current) -> {
            if (current == null || now - current.startedAt() >= windowMillis) {
                hits.set(1);
                return new Bucket(now, new AtomicLong(1));
            }
            hits.set(current.count().incrementAndGet());
            return current;
        });
        return hits.get();
    }

    private static long windowMillis(Duration window) {
        Objects.requireNonNull(window, "window");
        if (window.isZero() || window.isNegative()) {
            throw new IllegalArgumentException("window must be positive");
        }
        return window.toMillis();
    }

    private record Bucket(long startedAt, AtomicLong count) {
    }
}
