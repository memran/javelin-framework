# Application Flow

This page is the short version of how a Javelin application starts, handles a request, and shuts down.

[![Javelin application flow](application-flow.svg)](application-flow.svg)

## Startup

`Javelin.run(Main.class, args)` performs the boot sequence:

1. **Resolve the application root.** Use `-Djavelin.root=/path` when the app is not started from its project directory.
2. **Load configuration.** `.env` is loaded first, then `config/*.yaml` and `config/*.yml`. Values use `${ENV_VAR:default}` expansion.
3. **Create the application and container.** Core instances are registered: `Application`, `Container`, `Config`, `Env`, `AppProfile`, `Router`, `ExceptionHandler`, and the root `Path`.
4. **Register default providers.** Logging, HTTP driver, views, database, security, cache, console, and starter services.
5. **Load configured providers.** Classes listed under `providers:` in `config/app.yaml` are registered in order. This is where the application's `AppServiceProvider` and routes are wired.
6. **Boot providers.** Each provider's `boot(Application)` runs once. Global middleware and application routes are registered here.
7. **Dispatch the CLI command.** `ConsoleKernel` parses the arguments and runs the matching command.

There is no classpath scanning. Providers are explicit classes, and configured provider names are loaded by class name.

## Command dispatch

| Command | What happens |
|---|---|
| `serve` | Resolve `HttpServerAdapter`, install the shutdown hook, start the server, and block until shutdown. |
| `migrate` / `migrate:rollback` | Run the JDBC migration runner against `database/migrations`. |
| `make:*` | Render a stub from the bundled templates and write it into the workspace. |
| `queue:work` | Poll the configured queue adapter and dispatch jobs to registered handlers. |
| `schedule:run` | Run scheduled tasks through the configured scheduler. |
| `javelin doctor`, `routes:list`, `config:*` | Inspect the workspace or application state. |

The `serve` command is idempotent: if the application is already booted, it reuses that state.

## HTTP request

Every HTTP adapter (Netty, JDK, or Undertow) follows the same path:

```text
Native request
    ↓
HTTP adapter converts it to core Request
    ↓
Static asset fallback (if configured)
    ↓
Router.resolve(method, path)
    ↓
Global middleware → route middleware
    ↓
Route handler
    ↓
Response
    ↓
HTTP adapter writes status, headers, and body
```

### Routing

The router checks static routes first, then dynamic routes. Dynamic paths such as `/users/{id}` are compiled to regular expressions. A match produces a new `Request` with route parameters attached.

If no route matches, the router returns a `404`. JSON clients receive a JSON error; other clients receive the HTML error page. A `405` includes the allowed methods.

### Middleware

Middleware is a chain of responsibility:

```text
SecureHeaders → RequestSizeLimit → route middleware → handler
```

- Global middleware runs for every request.
- Route middleware runs after global middleware.
- A middleware can return a response directly to short-circuit the chain.
- Exceptions are caught by the global exception handler and converted to an error response.

Static assets are served before routes by default. Set `server.static_after_routes: true` to let routes take precedence.

## Shutdown

`serve` blocks until `SIGINT` / `SIGTERM`:

1. The JVM shutdown hook runs.
2. The HTTP adapter stops accepting requests.
3. AutoCloseable container bindings are closed.
4. Provider shutdown hooks release caches, queues, database pools, and other resources.

The process exits after cleanup.

## Design guarantees

- **Explicit wiring.** Providers and routes are registered in code or in the `providers:` list; nothing is discovered by scanning.
- **One container per app.** The container is created before providers boot and is available to every provider and handler.
- **Deterministic order.** Default providers register first; configured providers follow in listed order.
- **Same request contract across drivers.** Adapters translate to the same `Request` and `Response`, so middleware and handlers are driver-independent.
- **No hidden request state.** Each request gets its own `Request` object and response.

## Read next

- [Architecture](architecture.md) — module boundaries and dependency direction.
- [HTTP Common](modules/http-common.md) — static assets, trusted proxies, and adapter configuration.
- [HTTP Netty](modules/http-netty.md) / [HTTP JDK](modules/http-jdk.md) / [HTTP Undertow](modules/http-undertow.md) — driver details.
- [Core](modules/core.md) — `Application`, `Container`, `Router`, `Request`, and `Response`.
- [Module Authoring](module-authoring.md) — creating a provider or module.
