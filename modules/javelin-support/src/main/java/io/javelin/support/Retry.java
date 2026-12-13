package io.javelin.support;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Predicate;

/**
 * Retries flaky operations with a constant backoff. For HTTP calls prefer
 * {@code Http.Handle.retry(...)}, which also understands retryable statuses
 * and circuit breakers; use this for everything else (queue handlers,
 * file imports, ad-hoc remote calls in tests and jobs).
 */
public final class Retry {
    private Retry() {
    }

    public static <T> T call(int maxAttempts, Duration backoff, Callable<T> operation) throws Exception {
        return call(maxAttempts, backoff, exception -> true, operation);
    }

    public static <T> T call(int maxAttempts, Duration backoff, Predicate<Exception> retryOn, Callable<T> operation) throws Exception {
        Objects.requireNonNull(backoff, "backoff");
        Objects.requireNonNull(retryOn, "retryOn");
        Objects.requireNonNull(operation, "operation");
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1");
        }
        if (backoff.isNegative()) {
            throw new IllegalArgumentException("backoff must not be negative");
        }
        Exception lastFailure = null;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return operation.call();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw exception;
            } catch (Exception exception) {
                lastFailure = exception;
                if (!retryOn.test(exception) || attempt == maxAttempts) {
                    throw exception;
                }
                sleep(backoff);
            }
        }
        if (lastFailure != null) {
            throw lastFailure;
        }
        throw new IllegalStateException("Retry exhausted without an attempt");
    }

    public static void run(int maxAttempts, Duration backoff, ThrowingRunnable operation) throws Exception {
        Objects.requireNonNull(operation, "operation");
        call(maxAttempts, backoff, () -> {
            operation.run();
            return null;
        });
    }

    public static void run(int maxAttempts, Duration backoff, Predicate<Exception> retryOn, ThrowingRunnable operation) throws Exception {
        Objects.requireNonNull(operation, "operation");
        call(maxAttempts, backoff, retryOn, () -> {
            operation.run();
            return null;
        });
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    private static void sleep(Duration backoff) {
        if (backoff.isZero()) {
            return;
        }
        try {
            Thread.sleep(backoff.toMillis());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Retry interrupted", exception);
        }
    }
}
