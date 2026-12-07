package io.javelin.security;

import io.javelin.core.JsonResponse;
import io.javelin.core.Middleware;
import io.javelin.core.Request;
import io.javelin.core.Response;

import java.time.Duration;
import java.util.Objects;

public final class RateLimitMiddleware implements Middleware {
    private final RateLimitStore store;
    private final String name;
    private final int maxRequests;
    private final Duration window;

    public RateLimitMiddleware(int maxRequests, long windowMillis) {
        this(new MemoryRateLimitStore(), "default", maxRequests, Duration.ofMillis(windowMillis));
    }

    public RateLimitMiddleware(RateLimitStore store, int maxRequests, long windowMillis) {
        this(store, "default", maxRequests, Duration.ofMillis(windowMillis));
    }

    public RateLimitMiddleware(RateLimitStore store, String name, int maxRequests, long windowMillis) {
        this(store, name, maxRequests, Duration.ofMillis(windowMillis));
    }

    public RateLimitMiddleware(RateLimitStore store, String name, int maxRequests, Duration window) {
        this.store = Objects.requireNonNull(store, "store");
        this.name = Objects.requireNonNull(name, "name");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (maxRequests < 1) {
            throw new IllegalArgumentException("maxRequests must be at least 1");
        }
        Objects.requireNonNull(window, "window");
        if (window.isZero() || window.isNegative()) {
            throw new IllegalArgumentException("window must be positive");
        }
        this.maxRequests = maxRequests;
        this.window = window;
    }

    @Override
    public Response handle(Request request, Next next) throws Exception {
        long hits = store.increment(name + ":" + request.remoteAddress(), window);
        if (hits > maxRequests) {
            return JsonResponse.error("Too Many Requests", 429);
        }
        return next.handle(request);
    }
}
