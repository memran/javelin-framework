package io.javelin.support;

import java.time.Clock;
import java.time.Duration;
import java.util.Objects;

/**
 * A tiny circuit breaker for outbound calls. After {@code failureThreshold}
 * consecutive failures the breaker opens and rejects calls immediately; after
 * {@code resetTimeout} it lets one trial through, closing again on success.
 *
 * <p>Failures and successes are recorded by the caller (see
 * {@code Http.Handle}); this class only tracks state and is thread-safe.
 */
public final class CircuitBreaker {
    private final int failureThreshold;
    private final Duration resetTimeout;
    private final Clock clock;

    private State state = State.CLOSED;
    private int consecutiveFailures;
    private long openedAt;

    public CircuitBreaker(int failureThreshold, Duration resetTimeout) {
        this(failureThreshold, resetTimeout, Clock.systemUTC());
    }

    public CircuitBreaker(int failureThreshold, Duration resetTimeout, Clock clock) {
        if (failureThreshold < 1) {
            throw new IllegalArgumentException("failureThreshold must be at least 1");
        }
        this.failureThreshold = failureThreshold;
        this.resetTimeout = Objects.requireNonNull(resetTimeout, "resetTimeout");
        if (resetTimeout.isZero() || resetTimeout.isNegative()) {
            throw new IllegalArgumentException("resetTimeout must be positive");
        }
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public enum State {
        CLOSED, OPEN, HALF_OPEN
    }

    /** Returns true when a call may proceed, moving an expired open breaker to half-open. */
    public synchronized boolean allowCall() {
        if (state == State.OPEN && clock.millis() - openedAt >= resetTimeout.toMillis()) {
            state = State.HALF_OPEN;
        }
        return state != State.OPEN;
    }

    /** Records a success: closes the breaker and clears the failure count. */
    public synchronized void recordSuccess() {
        state = State.CLOSED;
        consecutiveFailures = 0;
    }

    /** Records a failure: opens the breaker once the threshold is reached. */
    public synchronized void recordFailure() {
        if (state == State.HALF_OPEN) {
            open();
            return;
        }
        consecutiveFailures++;
        if (consecutiveFailures >= failureThreshold) {
            open();
        }
    }

    public synchronized State state() {
        if (state == State.OPEN && clock.millis() - openedAt >= resetTimeout.toMillis()) {
            return State.HALF_OPEN;
        }
        return state;
    }

    private void open() {
        state = State.OPEN;
        openedAt = clock.millis();
    }
}
