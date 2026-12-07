package io.javelin.security;

import io.javelin.core.HttpMethod;
import io.javelin.core.Request;
import io.javelin.core.Response;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class IdempotencyMiddlewareTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void replaysStoredResponseWithoutReexecuting() throws Exception {
        IdempotencyMiddleware middleware = new IdempotencyMiddleware(TTL);
        AtomicInteger executions = new AtomicInteger();

        Response first = middleware.handle(post("key-1"),
                request -> {
                    executions.incrementAndGet();
                    return Response.json(Map.of("id", 1), 201);
                });
        Response second = middleware.handle(post("key-1"),
                request -> {
                    executions.incrementAndGet();
                    return Response.json(Map.of("id", 2), 201);
                });

        assertEquals(1, executions.get());
        assertEquals(201, second.status());
        assertEquals("true", second.headers().get("Idempotent-Replayed"));
        assertEquals(first.status(), second.status());
    }

    @Test
    void scopesKeysByMethodAndPath() throws Exception {
        IdempotencyMiddleware middleware = new IdempotencyMiddleware(TTL);
        AtomicInteger executions = new AtomicInteger();

        middleware.handle(post("/pay", "key-1"), request -> {
            executions.incrementAndGet();
            return Response.text("pay");
        });
        middleware.handle(post("/refund", "key-1"), request -> {
            executions.incrementAndGet();
            return Response.text("refund");
        });

        assertEquals(2, executions.get());
    }

    @Test
    void passesThroughWithoutHeaderAndSkipsSafeMethods() throws Exception {
        IdempotencyMiddleware middleware = new IdempotencyMiddleware(TTL);
        AtomicInteger executions = new AtomicInteger();

        Response plain = middleware.handle(
                new Request(HttpMethod.POST, "/pay", Map.of(), Map.of(), Map.of(), new byte[0], "127.0.0.1"),
                request -> {
                    executions.incrementAndGet();
                    return Response.text("ok");
                });
        assertEquals(200, plain.status());

        Response get = middleware.handle(
                new Request(HttpMethod.GET, "/pay", Map.of("Idempotency-Key", List.of("key-1")),
                        Map.of(), Map.of(), new byte[0], "127.0.0.1"),
                request -> {
                    executions.incrementAndGet();
                    return Response.text("ok");
                });
        assertEquals(200, get.status());
        assertEquals(2, executions.get());
    }

    @Test
    void rejectsBlankKeyAndReportsConflicts() throws Exception {
        IdempotencyMiddleware middleware = new IdempotencyMiddleware(TTL);

        Response blank = middleware.handle(post("  "), request -> Response.text("ok"));
        assertEquals(400, blank.status());

        IdempotencyStore store = new MemoryIdempotencyStore();
        IdempotencyMiddleware guarded = new IdempotencyMiddleware(store, TTL);
        assertTrue(store.claim("POST /pay:key-9", TTL));

        Response conflict = guarded.handle(post("key-9"), request -> Response.text("ok"));
        assertEquals(409, conflict.status());
    }

    @Test
    void doesNotStoreServerErrorsAndReleasesOnException() throws Exception {
        IdempotencyMiddleware middleware = new IdempotencyMiddleware(TTL);
        AtomicInteger executions = new AtomicInteger();

        Response error = middleware.handle(post("key-err"),
                request -> {
                    executions.incrementAndGet();
                    return Response.text("boom", 500);
                });
        assertEquals(500, error.status());

        Response retry = middleware.handle(post("key-err"),
                request -> {
                    executions.incrementAndGet();
                    return Response.text("recovered");
                });
        assertEquals(200, retry.status());
        assertEquals(2, executions.get());

        assertThrows(IllegalStateException.class, () -> middleware.handle(post("key-ex"),
                request -> {
                    throw new IllegalStateException("downstream failure");
                }));
        Response afterFailure = middleware.handle(post("key-ex"),
                request -> Response.text("recovered"));
        assertEquals(200, afterFailure.status());
        assertTrue(afterFailure.headers().get("Idempotent-Replayed") == null);
    }

    @Test
    void rejectsInvalidTtl() {
        assertThrows(IllegalArgumentException.class, () -> new IdempotencyMiddleware(Duration.ZERO));
        assertThrows(NullPointerException.class, () -> new IdempotencyMiddleware(null, TTL));
        assertThrows(NullPointerException.class, () -> new IdempotencyMiddleware(null));
    }

    private static Request post(String key) {
        return post("/pay", key);
    }

    private static Request post(String path, String key) {
        return new Request(HttpMethod.POST, path, Map.of("Idempotency-Key", List.of(key)),
                Map.of(), Map.of(), new byte[0], "127.0.0.1");
    }
}
