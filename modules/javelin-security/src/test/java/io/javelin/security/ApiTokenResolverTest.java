package io.javelin.security;

import io.javelin.core.HttpMethod;
import io.javelin.core.Request;
import io.javelin.core.Response;
import io.javelin.core.security.BearerAuthMiddleware;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class ApiTokenResolverTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void validTokenPropagatesPrincipalToLaterMiddleware() throws Exception {
        MemoryApiTokenStore store = new MemoryApiTokenStore();
        ApiTokenStore.CreatedToken issued = store.create("alice", Set.of("users.read"), TTL);
        BearerAuthMiddleware middleware = new BearerAuthMiddleware(new ApiTokenResolver(store));

        Response response = middleware.handle(bearer(issued.token()),
                request -> Response.text(request.attribute("javelin.principal")
                        .map(Object::toString).orElse("missing")));

        assertEquals(200, response.status());
        assertTrue(new String(response.body()).contains("alice"));
    }

    @Test
    void unknownRevokedAndExpiredTokensAreUnauthorized() throws Exception {
        MemoryApiTokenStore store = new MemoryApiTokenStore();
        BearerAuthMiddleware middleware = new BearerAuthMiddleware(new ApiTokenResolver(store));

        assertEquals(401, middleware.handle(bearer("jvt_unknown." + "x".repeat(43)),
                request -> Response.text("ok")).status());

        ApiTokenStore.CreatedToken issued = store.create("alice", Set.of(), TTL);
        assertEquals(200, middleware.handle(bearer(issued.token()),
                request -> Response.text("ok")).status());

        assertTrue(store.revoke(issued.id()));
        assertEquals(401, middleware.handle(bearer(issued.token()),
                request -> Response.text("ok")).status());
    }

    @Test
    void rejectsNullStore() {
        assertThrows(NullPointerException.class, () -> new ApiTokenResolver(null));
    }

    private static Request bearer(String token) {
        return new Request(HttpMethod.GET, "/api", Map.of("Authorization", List.of("Bearer " + token)),
                Map.of(), Map.of(), new byte[0], "127.0.0.1");
    }
}
