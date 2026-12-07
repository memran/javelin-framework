package io.javelin.security;

import io.javelin.core.security.Authenticated;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Issues and verifies opaque bearer tokens that can be revoked before they
 * expire. Unlike stateless JWTs, every token is looked up server-side, so
 * {@link #revoke} and {@link #revokeAll} take effect immediately.
 *
 * <p>Only SHA-256 hashes are stored; raw tokens are shown once at creation.
 * Implementations must be thread-safe.
 */
public interface ApiTokenStore {
    /** A newly issued token. The raw value is only available here. */
    record CreatedToken(String id, String token, long expiresAt) {
    }

    /**
     * Issues a token for {@code subject} with the given permissions, valid for
     * {@code ttl}. Returns the id, the raw token and the expiry epoch millis.
     */
    CreatedToken create(String subject, Set<String> permissions, Duration ttl);

    /** Resolves a raw token to its principal, or empty when unknown, revoked or expired. */
    Optional<Authenticated> verify(String rawToken);

    /**
     * Revokes the token with the given id. Returns true when a token was
     * actually revoked.
     */
    boolean revoke(String tokenId);

    /**
     * Revokes every token issued for {@code subject}. Returns the revoked count.
     */
    long revokeAll(String subject);

    /**
     * Deletes expired tokens. Returns the deleted count. Call it on a schedule
     * you already own; verification also treats expired tokens as unknown.
     */
    default long prune() {
        return 0;
    }

    /** Reads the stored permissions for a token id, or empty when there is none. */
    default Optional<Map<String, Object>> find(String tokenId) {
        return Optional.empty();
    }
}
