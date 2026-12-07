package io.javelin.security;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class MemoryApiTokenStoreTest {
    private static final Duration TTL = Duration.ofHours(1);

    @Test
    void issuesUniqueTokensAndVerifiesThem() {
        MemoryApiTokenStore store = new MemoryApiTokenStore();

        ApiTokenStore.CreatedToken first = store.create("alice", Set.of("users.read"), TTL);
        ApiTokenStore.CreatedToken second = store.create("alice", Set.of("users.read"), TTL);

        assertNotEquals(first.token(), second.token());
        assertTrue(first.token().startsWith("jvt_"));
        assertTrue(store.verify(first.token()).isPresent());
        assertEquals("alice", store.verify(first.token()).orElseThrow().subject());
        assertTrue(store.verify(first.token()).orElseThrow().hasPermission("users.read"));
    }

    @Test
    void rejectsUnknownMalformedAndWrongSecretTokens() {
        MemoryApiTokenStore store = new MemoryApiTokenStore();
        ApiTokenStore.CreatedToken issued = store.create("alice", Set.of(), TTL);

        assertTrue(store.verify("jvt_deadbeef." + "x".repeat(43)).isEmpty());
        assertTrue(store.verify("not-a-token").isEmpty());
        assertTrue(store.verify("jvt_missingdot").isEmpty());
        assertTrue(store.verify(null).isEmpty());

        String tampered = issued.token().substring(0, issued.token().length() - 1) + "A";
        if (!tampered.equals(issued.token())) {
            assertTrue(store.verify(tampered).isEmpty());
        }
    }

    @Test
    void revokeAndRevokeAllTakeEffectImmediately() {
        MemoryApiTokenStore store = new MemoryApiTokenStore();

        ApiTokenStore.CreatedToken first = store.create("alice", Set.of(), TTL);
        ApiTokenStore.CreatedToken second = store.create("alice", Set.of(), TTL);
        ApiTokenStore.CreatedToken other = store.create("bob", Set.of(), TTL);

        assertTrue(store.revoke(first.id()));
        assertFalse(store.revoke(first.id()));
        assertTrue(store.verify(first.token()).isEmpty());
        assertTrue(store.verify(second.token()).isPresent());

        assertEquals(1, store.revokeAll("alice"));
        assertTrue(store.verify(second.token()).isEmpty());
        assertTrue(store.verify(other.token()).isPresent());
        assertEquals(0, store.revokeAll("nobody"));
    }

    @Test
    void expiredTokensVerifyEmptyAndPruneCountsThem() {
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        MemoryApiTokenStore store = new MemoryApiTokenStore(clock);

        ApiTokenStore.CreatedToken issued = store.create("alice", Set.of(), Duration.ofMinutes(10));
        assertTrue(store.verify(issued.token()).isPresent());

        clock.advance(Duration.ofMinutes(11));
        assertTrue(store.verify(issued.token()).isEmpty());
        assertEquals(1, store.prune());
        assertEquals(0, store.prune());
    }

    @Test
    void rejectsInvalidInput() {
        MemoryApiTokenStore store = new MemoryApiTokenStore();
        assertThrows(NullPointerException.class, () -> store.create(null, Set.of(), TTL));
        assertThrows(IllegalArgumentException.class, () -> store.create("  ", Set.of(), TTL));
        assertThrows(IllegalArgumentException.class, () -> store.create("alice", Set.of(), Duration.ZERO));
        assertThrows(NullPointerException.class, () -> store.revoke(null));
        assertThrows(NullPointerException.class, () -> store.revokeAll(null));
        assertThrows(NullPointerException.class, () -> new MemoryApiTokenStore(null));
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
