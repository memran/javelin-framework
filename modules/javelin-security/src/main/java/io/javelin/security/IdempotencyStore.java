package io.javelin.security;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;

/**
 * Stores handler responses by client-supplied idempotency key so a retried
 * request returns the original response instead of executing twice.
 *
 * <p>Keys are scoped by the middleware to {@code METHOD path:key}, so the same
 * header value on different endpoints never collides. Implementations must be
 * thread-safe. Entries expire {@code ttl} after they are claimed; expired
 * entries behave as a miss.
 */
public interface IdempotencyStore {
    /** Result of looking up a scoped key. */
    sealed interface Lookup permits Lookup.Miss, Lookup.InProgress, Lookup.Hit {
        /** No usable entry: the middleware should claim the key and execute. */
        record Miss() implements Lookup {
        }

        /** Another request is executing right now: the middleware answers 409. */
        record InProgress() implements Lookup {
        }

        /** A completed response: the middleware replays it without executing. */
        record Hit(int status, Map<String, String> headers, byte[] body) implements Lookup {
            public Hit {
                headers = Map.copyOf(headers);
                body = body.clone();
            }
        }
    }

    /** Returns the current state of {@code key}: miss, in-progress or completed. */
    Lookup lookup(String key);

    /**
     * Marks {@code key} in-progress. Returns false when the key is already
     * present (the caller must re-read it with {@link #lookup}).
     */
    boolean claim(String key, Duration ttl);

    /** Records a completed buffered response for {@code key}. */
    void complete(String key, int status, Map<String, String> headers, byte[] body, Duration ttl);

    /** Drops an in-progress claim, usually after the handler failed. */
    void abandon(String key);

    /**
     * Deletes expired entries. Returns the deleted count. Call it on a schedule
     * you already own; lookups also treat expired entries as a miss.
     */
    default long prune() {
        return 0;
    }

    /** Reads the completed response body, or empty when there is none. */
    default Optional<Lookup.Hit> find(String key) {
        return lookup(key) instanceof Lookup.Hit hit ? Optional.of(hit) : Optional.empty();
    }
}
