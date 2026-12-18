package io.javelin.core;

import java.util.Map;

/** Explicit per-request session contract. Implementations decide where state is stored. */
public interface Session {
    String ATTRIBUTE = "javelin.session";

    String id();

    Object get(String key);

    void put(String key, Object value);

    void remove(String key);

    Map<String, Object> all();

    void clear();

    /** Persists changes and refreshes expiry when applicable. */
    void save();

    /** Removes all state; the middleware issues an expired cookie. */
    void invalidate();

    /**
     * Issues a new session id while keeping the data, for rotation after
     * login, 2FA or OAuth (prevents session fixation). The middleware writes
     * the new id as the cookie after the handler. Stores that cannot rotate
     * IDs reject this; {@code InMemorySessionStore} supports it.
     */
    default void regenerate() {
        throw new UnsupportedOperationException("Session does not support id rotation");
    }

    /** False after {@link #invalidate()}. */
    default boolean isValid() {
        return true;
    }
}
