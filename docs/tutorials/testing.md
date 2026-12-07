# Testing your app

Generated apps ship with JUnit 5 (`junit-jupiter`, test scope) and a `tests/` directory wired as the Maven test source root. `javelin test` runs `mvn test`; for a single class, run Maven directly:

```bash
javelin test
mvn -Dtest=UserControllerTest test
```

`javelin test` forwards no extra arguments — `-Dtest=...` only works through `mvn` (see [CLI Reference](../cli-reference.md)).

## 1. Unit-test framework pieces directly

Most Javelin pieces are plain objects, so start without a container. Put the test in `tests/` (mirroring the `app/` layout, e.g. `tests/UserServiceTest.java`):

```java
import io.javelin.security.PasswordHasher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

final class PasswordServiceTest {
    @Test
    void hashesAndVerifies() {
        PasswordHasher hasher = new PasswordHasher();

        String stored = hasher.hash("user-secret-123");

        assertTrue(hasher.verify("user-secret-123", stored));
    }
}
```

The same style works for validation rules, `Collection`/`Str` helpers, JWT issue/resolve round-trips and scheduler specs — anything that does not need config or I/O.

## 2. Test routes without a server

Build a `Router` and drive it through `HttpKernel` in-process. No socket, no running app:

```java
import io.javelin.core.DefaultExceptionHandler;
import io.javelin.core.HttpKernel;
import io.javelin.core.HttpMethod;
import io.javelin.core.Request;
import io.javelin.core.Response;
import io.javelin.core.Router;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class HelloRouteTest {
    @Test
    void greetsByName() {
        Router router = new Router();
        router.get("/hello/{name}", request ->
                Response.text("Hello, " + request.param("name").orElseThrow()));
        HttpKernel kernel = new HttpKernel(router, new DefaultExceptionHandler());

        Request request = new Request(
                HttpMethod.GET, "/hello/Ada",
                Map.of(), Map.of(), Map.of("name", "Ada"),
                new byte[0], "127.0.0.1");
        Response response = kernel.handle(request);

        assertEquals(200, response.status());
        assertEquals("Hello, Ada", new String(response.body(), StandardCharsets.UTF_8));
    }
}
```

The `Request` constructor takes `(method, path, headers, query, params, body, remoteAddress)`; the router normally fills `params` from `{placeholders}` (see [Core](../modules/core.md#request)). For JSON bodies, use `request.json(MyForm.class)` in the handler and pass the serialized bytes as the body.

## 3. Test with a container when you need wiring

When the code under test resolves services from the container, build a minimal `Application` with an inline `Config` (no files needed):

```java
import io.javelin.core.Application;
import io.javelin.core.Config;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class ProviderWiringTest {
    @Test
    void providerBindsService() {
        Config config = new Config() {
            @Override public Optional<String> getString(String key) { return Optional.empty(); }
            @Override public Optional<Integer> getInt(String key) { return Optional.empty(); }
            @Override public Optional<Boolean> getBoolean(String key) { return Optional.empty(); }
            @Override public List<String> getStringList(String key) { return List.of(); }
        };
        Application app = new Application(config, (key) -> Optional.empty());
        app.register(new MyServiceProvider());
        app.boot();

        assertEquals("ready", app.make(MyService.class).name());
    }
}
```

`app.register(...)` after `boot()` is rejected, so register everything first. Prefer this pattern for provider ordering and container bindings; reserve full `Javelin.create(root)` boots for smoke tests because they load the real `.env` and `config/` directory.

## 4. What to run before you ship

```bash
javelin build     # compiles, runs tests, packages target/<name>-<version>.jar
javelin routes:list
javelin doctor
javelin deploy:validate
```

`deploy:validate` reports production findings (placeholder secrets, test mail driver, wildcard proxies) — see [Production deployment](production-deployment.md). Keep `tests/` fast: the framework's own suites stay deterministic by avoiding brokers and servers (Valkey/RabbitMQ/NATS integration tests are opt-in via environment URLs; see [Queue Adapters](../modules/queue-adapters.md#broker-backed-integration-tests)).
