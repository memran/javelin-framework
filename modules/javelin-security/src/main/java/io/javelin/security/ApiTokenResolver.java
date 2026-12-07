package io.javelin.security;

import io.javelin.core.security.Authenticated;
import io.javelin.core.security.BearerTokenResolver;

import java.util.Objects;
import java.util.Optional;

/**
 * Verifies opaque API tokens against an {@link ApiTokenStore} so the existing
 * {@code BearerAuthMiddleware} (and permission middleware) work unchanged.
 *
 * <p>Bind the store in your own provider and wire this resolver explicitly per
 * route; it deliberately does not replace the global {@code BearerTokenResolver}
 * binding, so JWT and API-token routes can coexist.
 */
public final class ApiTokenResolver implements BearerTokenResolver {
    private final ApiTokenStore store;

    public ApiTokenResolver(ApiTokenStore store) {
        this.store = Objects.requireNonNull(store, "store");
    }

    @Override
    public Optional<Authenticated> resolve(String token) {
        return store.verify(token);
    }
}
