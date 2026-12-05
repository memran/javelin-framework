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
  Main.java  pom.xml  .env  README.md
  build.sh  build.ps1  install.sh  install.ps1
  package.json  Dockerfile  docker-compose.yml
  app/controllers/  app/providers/  app/validation/  app/views/
  config/app.yaml  config/view.yml
  resources/views/welcome.peb
  resources/assets/app.css  resources/assets/app.js
  routes/web.java  scripts/dev.mjs
  public/  database/migrations/  storage/  tests/  modules/
```

Useful flags: `--validation-rule TeenAge` changes the generated starter rule, and `--force` allows writing into an existing directory.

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

For rebuild-on-change during development, use `javelin dev`.

Press Ctrl+C to stop; the runtime shutdown hook now closes the HTTP server, cache and queue clients.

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

- `.env` holds local secrets and overrides. `SERVER_PORT`, `APP_ENV`, `DATABASE_HOST`, `CACHE_DRIVER` and `QUEUE_DRIVER` are read from here or the process environment.
- `config/app.yaml` holds the rest. Defaults: `server.host=127.0.0.1`, `server.port=8080`, `javelin.starter.http-driver=netty`.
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

The `web` and `saas` templates include a `docker-compose.yml` that starts the app, PostgreSQL, Valkey and NATS with JetStream. The Compose environment selects the `valkey` cache and `nats` queue providers.

From the generated app directory:

```bash
docker compose up --build
```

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

- [Installation Guide](installation.md) — prerequisites, CLI install, Maven Central/BOM, source builds, troubleshooting
- [CLI Reference](cli-reference.md) — every command and its output
- [Core](modules/core.md) — container, providers, routing, request/response
- [Cache Valkey](modules/cache-valkey.md) and [Queue NATS](modules/queue-nats.md) — backend adapters
