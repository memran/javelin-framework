package io.javelin.support;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class HttpResilienceTest {
    @Test
    void retriesRetryableStatusesThenReturns() throws Exception {
        AtomicInteger calls = new AtomicInteger();
        try (Fixture fixture = new Fixture(exchange -> {
            int call = calls.incrementAndGet();
            if (call <= 2) {
                respond(exchange, 503, "down");
            } else {
                respond(exchange, 200, "recovered");
            }
        })) {
            Http.Response response = Http.of(fixture.baseUrl())
                    .retry(3, Duration.ofMillis(1))
                    .timeout(Duration.ofSeconds(5))
                    .get("/flaky");

            assertEquals(200, response.status());
            assertEquals("recovered", response.bodyText());
            assertEquals(3, calls.get());
        }
    }

    @Test
    void doesNotRetryClientErrors() throws Exception {
        AtomicInteger calls = new AtomicInteger();
        try (Fixture fixture = new Fixture(exchange -> {
            calls.incrementAndGet();
            respond(exchange, 400, "bad");
        })) {
            Http.Response response = Http.of(fixture.baseUrl())
                    .retry(3, Duration.ofMillis(1))
                    .get("/bad");

            assertEquals(400, response.status());
            assertEquals(1, calls.get());
        }
    }

    @Test
    void retriesIoFailuresUntilExhausted() {
        Http.Handle client = Http.of("http://127.0.0.1:1")
                .connectTimeout(Duration.ofMillis(100))
                .timeout(Duration.ofMillis(200))
                .retry(2, Duration.ofMillis(1));

        long started = System.nanoTime();
        assertThrows(IllegalStateException.class, () -> client.get("/unreachable"));
        assertTrue(System.nanoTime() - started < Duration.ofSeconds(20).toNanos());
    }

    @Test
    void openBreakerRejectsWithoutCalling() throws Exception {
        AtomicInteger calls = new AtomicInteger();
        CircuitBreaker breaker = new CircuitBreaker(1, Duration.ofMinutes(1));
        try (Fixture fixture = new Fixture(exchange -> {
            calls.incrementAndGet();
            respond(exchange, 500, "boom");
        })) {
            Http.Handle client = Http.of(fixture.baseUrl()).circuitBreaker(breaker);

            Http.Response first = client.get("/x");
            assertEquals(500, first.status());
            assertEquals(CircuitBreaker.State.OPEN, breaker.state());

            assertThrows(IllegalStateException.class, () -> client.get("/x"));
            assertEquals(1, calls.get());
        }
    }

    private static void respond(com.sun.net.httpserver.HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private interface Handler {
        void handle(com.sun.net.httpserver.HttpExchange exchange) throws IOException;
    }

    private static final class Fixture implements AutoCloseable {
        private final HttpServer server;

        private Fixture(Handler handler) throws IOException {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/", exchange -> {
                try {
                    handler.handle(exchange);
                } finally {
                    exchange.close();
                }
            });
            server.start();
        }

        private String baseUrl() {
            return "http://127.0.0.1:" + server.getAddress().getPort();
        }

        @Override
        public void close() {
            server.stop(0);
        }
    }
}
