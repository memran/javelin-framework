package io.javelin.security;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class MemoryIdempotencyStoreTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void missesClaimsCompletesAndHits() {
        MemoryIdempotencyStore store = new MemoryIdempotencyStore();

        assertTrue(store.lookup("POST /pay:k1") instanceof IdempotencyStore.Lookup.Miss);
        assertTrue(store.claim("POST /pay:k1", TTL));
        assertTrue(store.lookup("POST /pay:k1") instanceof IdempotencyStore.Lookup.InProgress);

        store.complete("POST /pay:k1", 201, Map.of("Content-Type", "application/json"),
                "{\"id\":1}".getBytes(), TTL);

        IdempotencyStore.Lookup lookup = store.lookup("POST /pay:k1");
        assertTrue(lookup instanceof IdempotencyStore.Lookup.Hit hit
                && hit.status() == 201
                && hit.body() != null);
        assertEquals("{\"id\":1}", new String(((IdempotencyStore.Lookup.Hit) lookup).body()));
    }

    @Test
    void duplicateClaimFailsAndAbandonReleases() {
        MemoryIdempotencyStore store = new MemoryIdempotencyStore();

        assertTrue(store.claim("POST /pay:k2", TTL));
        assertFalse(store.claim("POST /pay:k2", TTL));

        store.abandon("POST /pay:k2");
        assertTrue(store.lookup("POST /pay:k2") instanceof IdempotencyStore.Lookup.Miss);
        assertTrue(store.claim("POST /pay:k2", TTL));
    }

    @Test
    void abandonKeepsCompletedEntries() {
        MemoryIdempotencyStore store = new MemoryIdempotencyStore();

        assertTrue(store.claim("POST /pay:k3", TTL));
        store.complete("POST /pay:k3", 200, Map.of(), new byte[0], TTL);
        store.abandon("POST /pay:k3");

        assertTrue(store.lookup("POST /pay:k3") instanceof IdempotencyStore.Lookup.Hit);
    }

    @Test
    void entriesExpireAndPruneCountsThem() {
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        MemoryIdempotencyStore store = new MemoryIdempotencyStore(clock);

        assertTrue(store.claim("POST /pay:k4", Duration.ofMinutes(10)));
        store.complete("POST /pay:k4", 200, Map.of(), new byte[0], Duration.ofMinutes(10));
        clock.advance(Duration.ofMinutes(11));

        assertTrue(store.lookup("POST /pay:k4") instanceof IdempotencyStore.Lookup.Miss);
        assertEquals(0, store.prune());

        assertTrue(store.claim("POST /pay:k5", Duration.ofMinutes(10)));
        clock.advance(Duration.ofMinutes(11));
        assertEquals(1, store.prune());
    }

    @Test
    void rejectsInvalidInput() {
        MemoryIdempotencyStore store = new MemoryIdempotencyStore();
        assertThrows(NullPointerException.class, () -> store.lookup(null));
        assertThrows(NullPointerException.class, () -> store.claim(null, TTL));
        assertThrows(NullPointerException.class, () -> store.claim("k", null));
        assertThrows(IllegalArgumentException.class, () -> store.claim("k", Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> store.complete("k", 200, Map.of(), new byte[0], Duration.ZERO));
        assertThrows(NullPointerException.class, () -> new MemoryIdempotencyStore(null));
    }

    private static final class MutableClock extends Clock {
        private Instant now;

        private MutableClock(Instant now) {
            this.now = now;
        }

        private void advance(Duration duration) {
            now = now.plus(duration);
        }

        @Override
        public ZoneId getZone() {
            return ZoneId.of("UTC");
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return now;
        }
    }
}
