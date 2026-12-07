package io.javelin.security;

import io.javelin.core.HttpMethod;
import io.javelin.core.Request;
import io.javelin.core.Response;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

final class RateLimitMiddlewareTest {
    @Test
    void allowsUpToMaxThenResponds429() throws Exception {
        RateLimitMiddleware middleware = new RateLimitMiddleware(2, 60_000);

        assertEquals(200, handle(middleware, "127.0.0.1"));
        assertEquals(200, handle(middleware, "127.0.0.1"));
        assertEquals(429, handle(middleware, "127.0.0.1"));
        assertEquals(200, handle(middleware, "10.0.0.9"));
    }

    @Test
    void namesIsolateBudgetsOnASharedStore() throws Exception {
        RateLimitStore store = new MemoryRateLimitStore();
        RateLimitMiddleware api = new RateLimitMiddleware(store, "api", 1, Duration.ofMinutes(1));
        RateLimitMiddleware search = new RateLimitMiddleware(store, "search", 1, Duration.ofMinutes(1));

        assertEquals(200, handle(api, "127.0.0.1"));
        assertEquals(429, handle(api, "127.0.0.1"));
        assertEquals(200, handle(search, "127.0.0.1"));

        RateLimitMiddleware apiAgain = new RateLimitMiddleware(store, "api", 1, Duration.ofMinutes(1));
        assertEquals(429, handle(apiAgain, "127.0.0.1"));
    }

    @Test
    void rejectsInvalidLimits() {
        assertThrows(IllegalArgumentException.class, () -> new RateLimitMiddleware(0, 60_000));
        assertThrows(IllegalArgumentException.class, () -> new RateLimitMiddleware(1, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new RateLimitMiddleware(new MemoryRateLimitStore(), " ", 1, Duration.ofMinutes(1)));
        assertThrows(NullPointerException.class,
                () -> new RateLimitMiddleware(null, "api", 1, Duration.ofMinutes(1)));
        assertThrows(NullPointerException.class,
                () -> new RateLimitMiddleware(new MemoryRateLimitStore(), "api", 1, null));
    }

    private static int handle(RateLimitMiddleware middleware, String remoteAddress) throws Exception {
        Response response = middleware.handle(
                new Request(HttpMethod.GET, "/api", Map.of(), Map.of(), Map.of(), new byte[0], remoteAddress),
                request -> Response.text("ok"));
        return response.status();
    }
}
