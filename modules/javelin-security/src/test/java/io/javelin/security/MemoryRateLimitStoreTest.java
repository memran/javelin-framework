package io.javelin.security;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

final class MemoryRateLimitStoreTest {
    private static final Duration WINDOW = Duration.ofMinutes(1);

    @Test
    void countsHitsWithinOneWindowAndResetsInTheNext() {
        MutableClock clock = new MutableClock(Instant.parse("2026-01-01T00:00:00Z"));
        MemoryRateLimitStore store = new MemoryRateLimitStore(clock);

        assertEquals(1, store.increment("1.2.3.4", WINDOW));
        assertEquals(2, store.increment("1.2.3.4", WINDOW));
        assertEquals(1, store.increment("5.6.7.8", WINDOW));

        clock.advance(Duration.ofSeconds(61));
        assertEquals(1, store.increment("1.2.3.4", WINDOW));
    }

    @Test
    void rejectsInvalidInput() {
        MemoryRateLimitStore store = new MemoryRateLimitStore();
        assertThrows(NullPointerException.class, () -> store.increment(null, WINDOW));
        assertThrows(NullPointerException.class, () -> store.increment("key", null));
        assertThrows(IllegalArgumentException.class, () -> store.increment("key", Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> store.increment("key", Duration.ofMillis(-1)));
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
