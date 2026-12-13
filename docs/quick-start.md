# Quick Start

Get from zero to a running Javelin app in a few minutes. This guide uses the released CLI, the `api` template, and Maven Central artifacts.

## 1. Install the CLI

Requirements:

- JDK 25+
- Maven 3.9+

```bash
# macOS / Linux
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

```powershell
# Windows PowerShell
irm https://memran.github.io/javelin-framework/install.ps1 | iex
```

Open a new terminal and verify:

```bash
javelin --version
javelin doctor
```

The installed CLI is a native executable and does not need a JVM.

## 2. Create and run an app

```bash
javelin new my-app --template=api
cd my-app
./install.sh          # Windows: .\install.ps1
javelin serve
```

Open <http://127.0.0.1:8080/health>. It returns:

```json
{"status":"ok"}
```

The install script runs `mvn package` once. After changing application code, rebuild before restarting:

```bash
javelin build
javelin serve
```

Press `Ctrl+C` to stop the server.

## 3. Add a route

Edit `routes/web.java` and add one route inside `register`:

```java
package routes;

import app.controllers.HomeController;
import io.javelin.core.Application;
import io.javelin.core.Response;
import static io.javelin.core.Routes.add;
import static io.javelin.core.Routes.get;

public final class web {
    private web() {
    }

    public static void register(Application app) {
        HomeController home = app.make(HomeController.class);

        add(app.router(), get("/", home::index));
        add(app.router(), get("/health", home::health));
        add(app.router(), get("/hello/{name:[A-Za-z]+}", request ->
                Response.text("Hello, " + request.param("name").orElseThrow())));
    }
}
```

Rebuild, start the app, and test it:

```bash
javelin build
javelin serve
curl http://127.0.0.1:8080/hello/Ada
```

`/hello/Ada` returns `Hello, Ada`; `/hello/123` returns `404` because of the inline `[A-Za-z]+` constraint.

## 4. Choose a template

| Template | Best for |
|---|---|
| `api` | JSON APIs with no frontend assets (simplest first app). |
| `minimal` | The smallest backend-only project. |
| `web` | Pebble views, Tailwind CSS, Alpine.js, and Docker scaffolding. |
| `saas` | `web` plus billing/provider scaffolding. |

Every generated project includes a local `README.md`, `install.sh` / `install.ps1`, and `AGENTS.md` for AI coding agents.

## Next steps

- [Docker Tutorial](docker.md) — run the generated `web`/`saas` stack with PostgreSQL, Valkey, NATS, and OpenTelemetry.
- [Installation](installation.md) — source builds, Maven coordinates, and troubleshooting.
- [Application Flow](application-flow.md) — boot sequence and request lifecycle.
- [CLI Reference](cli-reference.md) — generators, migrations, diagnostics, and queue commands.
- [Database CRUD](tutorials/database-crud.md) — migration, controller, and routes for a JSON resource.
- [Kotlin](kotlin.md) — write the app in Kotlin: setup, SAM handlers, providers and container interop.
- [Deployment](deployment.md) — Docker, config, proxies, and health checks.
- [Module reference](README.md) — public API and examples for every module.
- [Working on the framework from source](installation.md#working-on-the-framework-from-source) — build and run the framework itself.
