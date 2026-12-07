# Quick Start

This gets you from zero to a running Javelin app in a few minutes. It uses the released CLI and Maven Central artifacts; to build the framework itself, see [Working on the framework from source](installation.md#working-on-the-framework-from-source). For detailed setup and troubleshooting, see the [Installation Guide](installation.md).

## 1. Prerequisites

- **JDK 25+** (`java -version`, with `JAVA_HOME` set)
- **Maven 3.9+** (`mvn -v`)
- Optional: **npm** or **bun** for frontend assets (`web` and `saas` templates), **Docker** for the full Compose stack

## 2. Install the CLI

The published CLI is a self-contained GraalVM native executable. Install it with one line:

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
javelin --version   # Javelin CLI 1.0.0
javelin doctor
```

The installer detects the OS and CPU, downloads the matching binary from the latest GitHub Release, verifies its SHA-256 checksum, installs it under `~/.javelin/bin` (Windows: `%USERPROFILE%\.javelin\bin`), and adds that directory to your user PATH. Use `sh -s -- --update` / `.\install.ps1 -Update` to upgrade, `--uninstall` to remove it, or `JAVELIN_VERSION=v1.0.0` to pin a release.

Working from a source checkout? Use `scripts/dev-install.sh` or `scripts/dev-install.ps1` instead; see [Building the CLI from a checkout](installation.md#building-the-cli-from-a-checkout).

## 3. Create an app

```bash
javelin new my-app --template=web
cd my-app
```

The templates are `web` (default), `api`, `minimal` and `saas`. `web` and `saas` include Pebble views, Tailwind/Alpine assets and Docker scaffolding; `api` and `minimal` are backend-only.

This generates a flat Maven workspace — no `src/` tree:

```
my-app/
  Main.java  pom.xml  .env  README.md  AGENTS.md
  build.sh  build.ps1  install.sh  install.ps1
  package.json  Dockerfile  docker-compose.yml
  app/controllers/  app/providers/  app/validation/  app/views/
  config/app.yaml  config/view.yml  config/native-image.txt
  logback.xml  logback-prod.xml  errors/500.html
  otel-collector-config.yml
  resources/views/welcome.peb
  resources/assets/app.css  resources/assets/app.js
  routes/web.java  scripts/dev.mjs
  public/  database/migrations/  storage/  tests/  modules/
```

Useful flags: `--validation-rule TeenAge` changes the generated starter rule, and `--force` allows writing into an existing directory.

Every template also generates `AGENTS.md`. It points AI coding agents at the version-matched [Agent Guide](agent-guide.md) and at these docs as the single source of truth, then summarizes how to register providers, add routes and verify the app. Read it before asking an agent to change generated code.

The generated `pom.xml` imports `io.github.memran:javelin-bom` at the CLI version (1.0.0 for this release) and declares Javelin modules without versions. Maven resolves them from Maven Central, so no local framework install is required.

## 4. Build the frontend assets

Only the `web` and `saas` templates include a frontend; skip this section for `api` and `minimal`.

The welcome page uses the locally built Tailwind CSS and Alpine.js bundle — there is no CDN reference.

```bash
bun install && bun run build
# or
npm install && npm run build
```

Equivalently, `./build.sh` (or `.\build.ps1`) auto-detects bun, then npm. Output lands in `public/css/app.css` and `public/js/app.js`.

For watch mode: `npm run dev`, or `bun run dev:bun`.

## 5. Verify the workspace

```bash
./install.sh          # macOS / Linux
.\install.ps1         # Windows
```

The workspace installer checks Java and Maven, then runs `mvn package`. This compiles the app, runs the tests, and creates the runnable jar in `target/`. Pass `--skip-build` / `-SkipBuild` to skip the build.

> A released CLI generates a project that imports `javelin-bom:1.0.0` from Maven Central. If you use a source-built development CLI (`0.1.0-SNAPSHOT`), run `mvn install` once from the framework repository root first (see [Working on the framework from source](installation.md#working-on-the-framework-from-source)).

## 6. Run the app

```bash
javelin serve
```

Open <http://127.0.0.1:8080>. You should see the welcome page with working Tailwind styling and an Alpine.js click counter. `GET /health` returns `{"status":"ok"}`.

If you change the app code, rebuild it with `javelin build` before restarting `serve`.

`javelin dev` currently prints development guidance only; it does not watch files or restart the server. Rebuild and restart manually until a future release wires the watcher.

Press Ctrl+C to stop; the runtime shutdown hook now closes the HTTP server, cache and queue clients.

### How the generated app boots

`Main.java` is deliberately small:

```java
import io.javelin.starter.Javelin;

public final class Main {
    public static void main(String[] args) {
        System.exit(Javelin.run(Main.class, args));
    }
}
```

`Javelin.run` resolves the application root (override it with `-Djavelin.root=/path/to/app`), builds the application with `Javelin.create(root)`, boots it, and hands `args` to `ConsoleKernel`. `create` loads `.env` with `DotenvEnv.load`, loads `config/` with `YamlConfig.loadDirectory`, registers the default providers in order (logging → HTTP driver selection → views → database → security → cache → console → starter), then loads the `providers:` list from `config/app.yaml` through `ProviderLoader`.

The HTTP driver is selected by `javelin.starter.http-driver` (`netty` by default; `jdk` and `undertow` are alternatives), not hardcoded. Your `app/providers/AppServiceProvider.java` implements `ServiceProvider`; its `boot(Application)` calls `routes.web.register(app)`, which is where `Routes.add(app.router(), get(...))` calls live. Adding a provider means adding its class to the `providers:` list in `config/app.yaml`, never scanning the classpath. See [Application Flow](application-flow.md#boot-sequence) for the full trace.

## 7. Add a route

Edit `routes/web.java`:

```java
import io.javelin.core.Response;
import static io.javelin.core.Routes.add;
import static io.javelin.core.Routes.get;

add(app.router(), get("/hello/{name:[A-Za-z]+}", request ->
        Response.text("Hello, " + request.param("name").orElseThrow())));
```

The `{name:[A-Za-z]+}` syntax is an inline constraint — `/hello/Ada` matches, `/hello/123` returns 404. Revalidate parameters before database or filesystem use.

Other useful commands: `javelin routes:list`, `javelin make:controller User`, `javelin make:migration create_users_table`, `javelin migrate`, `javelin doctor`. See the [CLI Reference](cli-reference.md).

## 8. Configure the app

- `.env` holds local secrets and overrides. `javelin new` writes a random per-project `APP_KEY` (JWT signing) plus `APP_ENV` and `SERVER_PORT`; any other variable used by `config/app.yaml` (for example `DATABASE_HOST`, `CACHE_DRIVER` or `QUEUE_DRIVER`) can be added there or supplied by the process environment. The generated `.gitignore` excludes `.env`, so the secret never lands in git.
- `config/app.yaml` holds the rest. Defaults: `server.host=127.0.0.1`, `server.port=8080`, `javelin.starter.http-driver=netty`. To use the JDK built-in server or Undertow instead of Netty, see [Starter → Switching drivers](modules/starter.md#switching-drivers).
- `APP_ENV=prod` (or `production`) enables production behavior; anything else is dev. See [Application Profile](modules/profile.md).

Note that a `.env` value overrides a process environment variable of the same name.

## 9. Frontend assets

| File | Purpose |
|---|---|
| `resources/assets/app.css` | Tailwind v4 entry, `@source` scan rules, custom CSS |
| `resources/assets/app.js` | Alpine.js bootstrap, bundled by esbuild |
| `public/css/app.css` | Built stylesheet served by Javelin |
| `public/js/app.js` | Built JavaScript served by Javelin |

Edit the sources, rebuild with `build.sh`, and refresh. The welcome page links to `/css/app.css` and `/js/app.js`.

## 10. Full stack with Docker (optional)

The `web` and `saas` templates include a `docker-compose.yml` that starts the app, PostgreSQL, Valkey and NATS with JetStream. The Compose environment selects the `valkey` cache and `nats` queue providers. (`api` and `minimal` are backend-only and include no Docker scaffold.)

From the generated app directory:

```bash
docker compose up --build
```

What the generated stack contains:

| Service | Image | Purpose |
|---|---|---|
| `app` | built from `Dockerfile` (node assets → maven jar → JRE runtime) | your app on `:8080`, `APP_ENV=prod` |
| `db` | `postgres:16-alpine` | PostgreSQL with healthcheck; data in `pgdata` |
| `valkey` | `valkey/valkey:8-alpine` | Valkey cache; data in `valkeydata` |
| `nats` | `nats:2-alpine` (`-js`) | NATS JetStream queue; data in `natsdata` |
| `otel-collector` | `otel/opentelemetry-collector` | debug exporter for traces (`otel-collector-config.yml`) |
| `nginx` / `caddy` | opt-in via `--profile nginx` / `--profile caddy` | frontend proxy on `:8081` / `:8082` |

Key environment (set in `docker-compose.yml`, overridable in `.env`): `DATABASE_*` (default password `secret` — change `DB_PASSWORD`), `CACHE_DRIVER=valkey` with `VALKEY_URL`, `QUEUE_DRIVER=nats` with `NATS_URL`/`NATS_STREAM`, and `TRACING_DRIVER=otel` with `OTEL_EXPORTER_OTLP_ENDPOINT`. Valkey (`127.0.0.1:6379`), NATS (`127.0.0.1:4222`, monitoring `:8222`) and the collector (`127.0.0.1:4317/4318`) also publish localhost ports for local tooling.

Because the app uses the released 1.0.0 BOM, the image resolves Javelin from Maven Central and needs no local framework artifacts. Docker builds for `0.1.0-SNAPSHOT` apps need those artifacts inside the build; for local framework development, use the repository demo stack instead:

```bash
docker compose -f demo-app/docker-compose.yml up --build
```

To put a frontend proxy in front of the app, start the opt-in profile:

```bash
docker compose --profile nginx up --build   # http://localhost:8081
# or: docker compose --profile caddy up --build   # http://localhost:8082
```

The generated `nginx.conf` / `Caddyfile` forward `X-Forwarded-*` headers, and the app trusts Docker's bridge network so client IPs resolve correctly. See [Deployment](deployment.md) for details and the demo endpoints that let you exercise cache and queue behavior.

## Next reading

- [Agent Guide](agent-guide.md) — how AI agents read the docs, bootstrap an app and write Javelin code
- [Testing tutorial](tutorials/testing.md) — unit, route and wiring tests with `javelin test`
- [Database CRUD tutorial](tutorials/database-crud.md) — migration, model, controller and routes for a JSON resource API
- [Kotlin tutorial](tutorials/kotlin.md) — Kotlin setup, SAM handlers, providers and container interop
- [Installation Guide](installation.md) — prerequisites, CLI install, Maven Central/BOM, source builds, troubleshooting
- [CLI Reference](cli-reference.md) — every command and its output
- [Core](modules/core.md) — container, providers, routing, request/response
- [Cache Valkey](modules/cache-valkey.md) and [Queue NATS](modules/queue-nats.md) — backend adapters
