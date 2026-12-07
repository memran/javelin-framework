package io.javelin.security;

import java.time.Duration;

/**
 * Counts hits in the current fixed window. Implementations must be thread-safe.
 *
 * <p>Windows are fixed, not sliding: the current window starts at
 * {@code now - (now % window.toMillis())}. Two calls in the same window share
 * a count; the first call in a new window starts back at one.
 */
public interface RateLimitStore {
    /**
     * Records one hit for {@code key} and returns the hits in the current window.
     */
    long increment(String key, Duration window);
}
