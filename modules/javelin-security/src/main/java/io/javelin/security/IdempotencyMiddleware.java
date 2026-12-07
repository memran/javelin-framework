package io.javelin.security;

import io.javelin.core.HttpMethod;
import io.javelin.core.JsonResponse;
import io.javelin.core.Middleware;
import io.javelin.core.Request;
import io.javelin.core.Response;

import java.time.Duration;
import java.util.Map;
import java.util.Objects;

/**
 * Replays the stored response when a request repeats its {@code Idempotency-Key}.
 *
 * <p>Send a unique key per operation (a UUID is ideal) in the
 * {@code Idempotency-Key} header on mutating requests. The first request
 * executes and its buffered response is stored for {@code ttl}; a retry with
 * the same key on the same {@code METHOD path} gets the original status,
 * headers and body without executing the handler again. Requests without the
 * header pass straight through.
 *
 * <ul>
 *   <li>Replays add an {@code Idempotent-Replayed: true} header.</li>
 *   <li>A key claimed by a request still executing answers {@code 409}.</li>
 *   <li>Server errors ({@code 5xx}) and streaming responses are never stored,
 *   so a retry re-executes instead of replaying the failure.</li>
 * </ul>
 */
public final class IdempotencyMiddleware implements Middleware {
    static final String HEADER = "Idempotency-Key";
    static final String REPLAYED = "Idempotent-Replayed";

    private final IdempotencyStore store;
    private final Duration ttl;

    public IdempotencyMiddleware(Duration ttl) {
        this(new MemoryIdempotencyStore(), ttl);
    }

    public IdempotencyMiddleware(IdempotencyStore store, Duration ttl) {
        this.store = Objects.requireNonNull(store, "store");
        Objects.requireNonNull(ttl, "ttl");
        if (ttl.isZero() || ttl.isNegative()) {
            throw new IllegalArgumentException("ttl must be positive");
        }
        this.ttl = ttl;
    }

    @Override
    public Response handle(Request request, Next next) throws Exception {
        String key = request.header(HEADER).orElse(null);
        if (key == null) {
            return next.handle(request);
        }
        if (key.isBlank()) {
            return JsonResponse.error("Idempotency-Key must not be blank", 400);
        }
        if (request.method() == HttpMethod.GET || request.method() == HttpMethod.HEAD) {
            return next.handle(request);
        }
        String scoped = request.method() + " " + request.path() + ":" + key;
        IdempotencyStore.Lookup lookup = store.lookup(scoped);
        if (lookup instanceof IdempotencyStore.Lookup.Hit hit) {
            return replay(hit);
        }
        if (lookup instanceof IdempotencyStore.Lookup.InProgress) {
            return JsonResponse.error("Conflicting request in progress", 409);
        }
        if (!store.claim(scoped, ttl)) {
            return switch (store.lookup(scoped)) {
                case IdempotencyStore.Lookup.Hit hit -> replay(hit);
                case IdempotencyStore.Lookup.InProgress ignored -> JsonResponse.error("Conflicting request in progress", 409);
                case IdempotencyStore.Lookup.Miss ignored -> JsonResponse.error("Conflicting request in progress", 409);
            };
        }
        Response response;
        try {
            response = next.handle(request);
        } catch (Exception failure) {
            store.abandon(scoped);
            throw failure;
        }
        if (response.status() >= 500 || response.bodyStream().isPresent()) {
            store.abandon(scoped);
            return response;
        }
        store.complete(scoped, response.status(), response.headers(), response.body(), ttl);
        return response;
    }

    private static Response replay(IdempotencyStore.Lookup.Hit hit) {
        Map<String, String> headers = new java.util.LinkedHashMap<>(hit.headers());
        headers.put(REPLAYED, "true");
        return new Response(hit.status(), headers, hit.body());
    }
}
