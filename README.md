# Javelin Framework

Javelin is a lightweight, modular Java 25 web framework built around explicit service providers, constructor injection, and JDK-first primitives. It has no annotation scanning, no hidden global state, no ORM layer, and no Spring-style runtime magic.

[Website](https://memran.github.io/javelin-framework/) · [Documentation](https://memran.github.io/javelin-framework/docs/) · [Maven Central](https://repo1.maven.org/maven2/io/github/memran/) · [Releases](https://github.com/memran/javelin-framework/releases)

The current release is `v1.1.0`.

## Quick start

Install the native CLI:

```bash
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

```powershell
irm https://memran.github.io/javelin-framework/install.ps1 | iex
```

Create and run an application:

```bash
javelin new myapp --template=api
cd myapp
./install.sh
javelin serve
```

On Windows use `.\install.ps1`. Open <http://127.0.0.1:8080>.

The [Quick Start](docs/quick-start.md) covers routes, views, configuration, database access, and the generated project layout.

## Requirements

- **JDK 25+** for building and running applications.
- **Maven 3.9+** for generated application projects.
- The installed native CLI does **not** require a JVM.

## What is included

- **Explicit dependency injection and providers** — type-keyed container, constructor auto-resolution, factory bindings, circular-dependency detection, and an ordered `register()` / `boot()` lifecycle.
- **HTTP and routing** — Netty, JDK `HttpServer`, and Undertow adapters; path parameters, named routes, middleware, request limits, trusted proxies, CORS, session auth, JWT, and revocable API tokens.
- **Database and migrations** — bounded HikariCP pools, a prepared-statement query builder, transactions, typed row mappers, and dialect-aware YAML migrations with history and batch rollback.
- **Views, JSON, and validation** — Pebble templates, a configurable Jackson mapper, HTML/JSON responses, cookies, and 422 validation rendering.
- **Async and operational building blocks** — memory/Caffeine/Valkey caches, durable file/database/Valkey/RabbitMQ/NATS queues, scheduler, events, transactional outbox, mail, storage, health checks, metrics, and OpenTelemetry.
- **Developer tooling** — a native `javelin` CLI with project generators, route and queue inspection, provider installation, diagnostics, and AI/MCP helpers.

Adapters are opt-in: list their service providers in `config/app.yaml` and register only the backends the application needs. See the [module reference](docs/README.md) for the complete list.

## Maven coordinates

Use `javelin-starter` for the default runtime stack, with the BOM managing module versions:

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>io.github.memran</groupId>
            <artifactId>javelin-bom</artifactId>
            <version>${javelin.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>io.github.memran</groupId>
        <artifactId>javelin-starter</artifactId>
    </dependency>
</dependencies>
```

Set `<javelin.version>` to the release you want to use. The [installation guide](docs/installation.md) explains BOM usage, driver selection, and local source builds.

## Documentation

- [Quick Start](docs/quick-start.md) — create and run your first application.
- [Docker Tutorial](docs/docker.md) — run the generated stack with PostgreSQL, Valkey, NATS, and OpenTelemetry.
- [Installation](docs/installation.md) — CLI installation, Maven coordinates, source builds, and troubleshooting.
- [Architecture](docs/architecture.md) — design principles and module boundaries.
- [Application Flow](docs/application-flow.md) — boot sequence and request lifecycle.
- [Module reference](docs/README.md) — public API and examples for every module.
- [CLI Reference](docs/cli-reference.md) — every `javelin` command.
- [Deployment](docs/deployment.md) — production configuration, Docker, proxies, and publishing.
- [Tutorials](docs/tutorials/README.md) — CRUD, security, jobs, events, mail, AI, and deployment walkthroughs.

The docs site is generated from the Markdown under [`docs/`](docs/). Edit those files rather than the generated site.

## Build and test

```bash
mvn verify
mvn -pl demo-app -am package -DskipTests
```

Run the demo application:

```bash
javelin --project demo-app build
javelin --project demo-app serve
```

For CLI development, build the console first:

```bash
mvn -pl :javelin-console -am package -DskipTests
```

Then use the repository launchers, `./javelin` on Linux/macOS or `.\javelin.cmd` on Windows. See [Installation](docs/installation.md#working-on-the-framework-from-source) for local framework installation.

## Releasing

A `v*` tag validates, tests, and builds the native CLI and template archives, then creates the GitHub Release. **Tag pushes do not publish to Maven Central.**

Maven Central publishing is a separate manual workflow:

- Go to **Actions → Maven Release → Run workflow**.
- Enter the release version.
- Enter only the modules that need publishing, for example `javelin-core,javelin-http-netty`.
- Type `publish` in the confirmation field.

The workflow validates the module list, publishes only the selected modules (plus upstream reactor dependencies when requested), and verifies the selected artifacts. See [Publishing to Maven Central](docs/modules/deployment.md#publishing-to-maven-central) for the exact rules and the shared-version/BOM caveat.

## License

Apache License 2.0 — see [LICENSE](LICENSE).
