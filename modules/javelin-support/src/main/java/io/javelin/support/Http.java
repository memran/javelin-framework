package io.javelin.support;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public final class Http {
    private Http() {
    }

    public static Handle client() {
        return new Handle(null, HttpClient.newHttpClient(), Map.of(), Map.of(), null, 1, null, null, null);
    }

    /**
     * Returns a handle that serves canned responses without touching the
     * network, for unit tests. Responses are served in order; once exhausted,
     * the last one repeats. Query, headers, retry and circuit-breaker
     * configuration is accepted but ignored by the fake.
     */
    public static Handle fake(Response response) {
        return fake(List.of(response));
    }

    public static Handle fake(List<Response> responses) {
        Objects.requireNonNull(responses, "responses");
        if (responses.isEmpty()) {
            throw new IllegalArgumentException("responses must not be empty");
        }
        ArrayDeque<Response> remaining = new ArrayDeque<>(responses);
        AtomicReference<Response> last = new AtomicReference<>(responses.getLast());
        Supplier<Response> script = () -> {
            Response next = remaining.poll();
            if (next != null) {
                last.set(next);
            }
            return last.get();
        };
        return new Handle(null, HttpClient.newHttpClient(), Map.of(), Map.of(), null, 1, null, null, script);
    }

    public static Handle of(String baseUrl) {
        return client().baseUrl(baseUrl);
    }

    public static Handle of(URI baseUrl) {
        return client().baseUrl(baseUrl);
    }

    public static final class Handle {
        private final URI baseUrl;
        private final HttpClient client;
        private final Map<String, String> headers;
        private final Map<String, List<String>> queryParams;
        private final Duration timeout;
        private final int maxAttempts;
        private final Duration backoff;
        private final CircuitBreaker breaker;
        private final Supplier<Response> fake;

        private Handle(URI baseUrl, HttpClient client, Map<String, String> headers,
                Map<String, List<String>> queryParams, Duration timeout,
                int maxAttempts, Duration backoff, CircuitBreaker breaker, Supplier<Response> fake) {
            this.baseUrl = baseUrl;
            this.client = Objects.requireNonNull(client, "client");
            this.headers = Map.copyOf(headers);
            Map<String, List<String>> query = new LinkedHashMap<>();
            queryParams.forEach((name, values) -> query.put(name, List.copyOf(values)));
            this.queryParams = Collections.unmodifiableMap(query);
            this.timeout = timeout;
            if (maxAttempts < 1) {
                throw new IllegalArgumentException("maxAttempts must be at least 1");
            }
            this.maxAttempts = maxAttempts;
            this.backoff = backoff;
            this.breaker = breaker;
            this.fake = fake;
        }

        public Handle baseUrl(String baseUrl) {
            return baseUrl(baseUrl == null ? null : URI.create(baseUrl));
        }

        public Handle baseUrl(URI baseUrl) {
            return new Handle(normalizeBaseUrl(baseUrl), client, headers, queryParams, timeout, maxAttempts, backoff, breaker, fake);
        }

        public Handle timeout(Duration timeout) {
            return new Handle(baseUrl, client, headers, queryParams, Objects.requireNonNull(timeout, "timeout"),
                    maxAttempts, backoff, breaker, fake);
        }

        /**
         * Sets a connect timeout by rebuilding the underlying client. Applies to
         * new connections; the per-request {@link #timeout(Duration)} still bounds
         * each attempt.
         */
        public Handle connectTimeout(Duration connectTimeout) {
            Objects.requireNonNull(connectTimeout, "connectTimeout");
            return new Handle(baseUrl,
                    HttpClient.newBuilder().connectTimeout(connectTimeout).build(),
                    headers, queryParams, timeout, maxAttempts, backoff, breaker, fake);
        }

        /**
         * Retries idempotent failures up to {@code maxAttempts} times with a constant
         * {@code backoff} between attempts. Retried: IO failures and statuses
         * {@code 408/429/502/503/504}. Other statuses return immediately.
         */
        public Handle retry(int maxAttempts, Duration backoff) {
            Objects.requireNonNull(backoff, "backoff");
            if (backoff.isNegative()) {
                throw new IllegalArgumentException("backoff must not be negative");
            }
            return new Handle(baseUrl, client, headers, queryParams, timeout, maxAttempts, backoff, breaker, fake);
        }

        /**
         * Rejects calls while the breaker is open. IO failures and {@code 5xx}
         * statuses count against the breaker; other results reset it.
         */
        public Handle circuitBreaker(CircuitBreaker breaker) {
            return new Handle(baseUrl, client, headers, queryParams, timeout, maxAttempts, backoff,
                    Objects.requireNonNull(breaker, "breaker"), fake);
        }

        public Handle withHeader(String name, String value) {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(value, "value");
            Map<String, String> next = new LinkedHashMap<>(headers);
            next.put(name, value);
            return new Handle(baseUrl, client, next, queryParams, timeout, maxAttempts, backoff, breaker, fake);
        }

        public Handle withHeaders(Map<String, String> values) {
            Objects.requireNonNull(values, "values");
            Map<String, String> next = new LinkedHashMap<>(headers);
            values.forEach((name, value) -> {
                if (name != null && value != null) {
                    next.put(name, value);
                }
            });
            return new Handle(baseUrl, client, next, queryParams, timeout, maxAttempts, backoff, breaker, fake);
        }

        /**
         * Appends an encoded query parameter to every request made by the
         * returned handle. Repeat calls with the same name keep every value
         * ({@code ?tag=a&tag=b}). Merges with any query already in the path.
         */
        public Handle query(String name, String value) {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(value, "value");
            Map<String, List<String>> next = copyQueryParams();
            next.computeIfAbsent(name, ignored -> new ArrayList<>()).add(value);
            return new Handle(baseUrl, client, headers, next, timeout, maxAttempts, backoff, breaker, fake);
        }

        public Handle query(Map<String, String> params) {
            Objects.requireNonNull(params, "params");
            Handle handle = this;
            for (Map.Entry<String, String> entry : params.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    handle = handle.query(entry.getKey(), entry.getValue());
                }
            }
            return handle;
        }

        public Handle when(boolean condition, UnaryOperator<Handle> callback) {
            Objects.requireNonNull(callback, "callback");
            return condition ? Objects.requireNonNull(callback.apply(this), "callback result") : this;
        }

        public Handle unless(boolean condition, UnaryOperator<Handle> callback) {
            return when(!condition, callback);
        }

        public Response get(String path) {
            return send("GET", path, null, null);
        }

        public Response getJson(String path) {
            return withHeader("Accept", "application/json").get(path);
        }

        public Response head(String path) {
            return send("HEAD", path, null, null);
        }

        public Response delete(String path) {
            return send("DELETE", path, null, null);
        }

        public Response postJson(String path, String json) {
            return send("POST", path, json, "application/json");
        }

        public Response putJson(String path, String json) {
            return send("PUT", path, json, "application/json");
        }

        public Response patchJson(String path, String json) {
            return send("PATCH", path, json, "application/json");
        }

        public Response postText(String path, String text) {
            return send("POST", path, text, "text/plain; charset=utf-8");
        }

        public Response postForm(String path, Map<String, String> form) {
            return send("POST", path, formEncode(form), "application/x-www-form-urlencoded; charset=utf-8");
        }

        public Path download(String path, Path target) {
            Objects.requireNonNull(target, "target");
            Response response = get(path);
            try {
                File.ensureParentDirectory(target);
                Files.write(target, response.body());
                return target;
            } catch (IOException exception) {
                throw new IllegalStateException("Unable to save download to " + target, exception);
            }
        }

        public Response send(String method, String path, String body, String contentType) {
            Objects.requireNonNull(method, "method");
            Objects.requireNonNull(path, "path");
            if (fake != null) {
                return fake.get();
            }
            if (breaker != null && !breaker.allowCall()) {
                throw new IllegalStateException("Circuit is open for " + resolve(path).getHost());
            }
            IOException lastFailure = null;
            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                try {
                    HttpRequest.Builder builder = HttpRequest.newBuilder(resolve(path));
                    if (timeout != null) {
                        builder.timeout(timeout);
                    }
                    headers.forEach(builder::header);
                    if (contentType != null) {
                        builder.header("Content-Type", contentType);
                    }
                    if (body == null) {
                        builder.method(method, HttpRequest.BodyPublishers.noBody());
                    } else {
                        builder.method(method, HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8));
                    }
                    HttpResponse<byte[]> response = client.send(builder.build(), BodyHandlers.ofByteArray());
                    if (isRetryable(response.statusCode()) && attempt < maxAttempts) {
                        sleepBeforeRetry();
                        continue;
                    }
                    recordOutcome(response.statusCode());
                    return new Response(response.statusCode(), response.headers().map(), response.body());
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("HTTP request interrupted", exception);
                } catch (IOException exception) {
                    lastFailure = exception;
                    if (attempt < maxAttempts) {
                        sleepBeforeRetry();
                    }
                }
            }
            if (breaker != null) {
                breaker.recordFailure();
            }
            throw new IllegalStateException("Unable to execute HTTP request", lastFailure);
        }

        private void recordOutcome(int status) {
            if (breaker == null) {
                return;
            }
            if (status >= 500) {
                breaker.recordFailure();
            } else {
                breaker.recordSuccess();
            }
        }

        private void sleepBeforeRetry() {
            if (backoff == null || backoff.isZero()) {
                return;
            }
            try {
                Thread.sleep(backoff.toMillis());
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("HTTP retry interrupted", exception);
            }
        }

        private static boolean isRetryable(int status) {
            return status == 408 || status == 429 || status == 502 || status == 503 || status == 504;
        }

        private URI resolve(String path) {
            URI uri = URI.create(path);
            if (uri.isAbsolute() || baseUrl == null) {
                if (!uri.isAbsolute() && baseUrl == null) {
                    throw new IllegalStateException("baseUrl is required for relative request paths");
                }
                return appendQuery(uri);
            }
            String base = baseUrl.toString();
            if (!base.endsWith("/") && !path.startsWith("/")) {
                base += "/";
            }
            return appendQuery(URI.create(base + path));
        }

        private URI appendQuery(URI uri) {
            if (queryParams.isEmpty()) {
                return uri;
            }
            String text = uri.toString();
            return URI.create(text + (text.contains("?") ? "&" : "?") + encodeQuery());
        }

        private Map<String, List<String>> copyQueryParams() {
            Map<String, List<String>> copy = new LinkedHashMap<>();
            queryParams.forEach((name, values) -> copy.put(name, new ArrayList<>(values)));
            return copy;
        }

        private String encodeQuery() {
            StringBuilder builder = new StringBuilder();
            queryParams.forEach((name, values) -> {
                for (String value : values) {
                    if (!builder.isEmpty()) {
                        builder.append('&');
                    }
                    builder.append(URLEncoder.encode(name, StandardCharsets.UTF_8));
                    builder.append('=');
                    builder.append(URLEncoder.encode(value, StandardCharsets.UTF_8));
                }
            });
            return builder.toString();
        }

        private static URI normalizeBaseUrl(URI baseUrl) {
            if (baseUrl == null) {
                return null;
            }
            if (baseUrl.getScheme() == null || baseUrl.getHost() == null) {
                throw new IllegalArgumentException("baseUrl must be absolute");
            }
            return baseUrl;
        }

        private static String formEncode(Map<String, String> form) {
            Objects.requireNonNull(form, "form");
            StringBuilder builder = new StringBuilder();
            for (Map.Entry<String, String> entry : form.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    continue;
                }
                if (!builder.isEmpty()) {
                    builder.append('&');
                }
                builder.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8));
                builder.append('=');
                builder.append(URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8));
            }
            return builder.toString();
        }
    }

    public record Response(int status, Map<String, List<String>> headers, byte[] body) {
        public Response {
            headers = Map.copyOf(headers);
            body = body == null ? new byte[0] : body.clone();
        }

        public boolean successful() {
            return status >= 200 && status < 300;
        }

        public Optional<String> header(String name) {
            Objects.requireNonNull(name, "name");
            return headers.entrySet().stream()
                    .filter(entry -> entry.getKey() != null && entry.getKey().equalsIgnoreCase(name))
                    .map(Map.Entry::getValue)
                    .filter(values -> !values.isEmpty())
                    .map(values -> values.get(0))
                    .findFirst();
        }

        public Optional<String> contentType() {
            return header("Content-Type");
        }

        public String bodyText() {
            return new String(body, StandardCharsets.UTF_8);
        }
    }
}
