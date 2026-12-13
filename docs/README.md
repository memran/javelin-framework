# Javelin Docs

This folder documents the public API of each Javelin module with small usage examples and short function-usage notes. It is the single source of truth — the browsable site at <https://memran.github.io/javelin-framework/docs/> is generated from these files by `scripts/build-docs-site.py`, so edit the Markdown here, never the generated HTML.

Docs are versioned: every `v*` tag is published as a pinned snapshot at `docs/<tag>/` (for example `docs/v1.1.0/`), the newest tag is also built into `docs/` (latest stable), and `main` is served at `docs/next/`. Pushing a new `v*` tag publishes its snapshot automatically — no manual step. Each page carries a version badge and a switcher fed by `docs/versions.json`; page footers link the exact tag their Markdown came from.

- [Quick Start](quick-start.md) — Create, build and run your first Javelin app
- [Docker Tutorial](docker.md) — Run an app with PostgreSQL, Valkey, NATS and OpenTelemetry
- [Installation](installation.md) — Prerequisites, CLI install, Maven Central/BOM, Docker, troubleshooting
- [Development setup](installation.md#working-on-the-framework-from-source) — Build the framework from source, run tests and the demo app
- [Observability](modules/observability.md) — health, readiness, metrics, tracing and pool monitoring
- [Deployment](deployment.md) — production tuning, Docker, proxies, health checks, benchmarks
- [Provider Loader](modules/provider-loader.md) — manifests, compatibility checks, conflict reports and install
- [Tutorials](tutorials/README.md) — Step-by-step guides, starting with a secure web app and API
- [Architecture](architecture.md) — Module dependency graph, design principles, module boundaries, core abstractions
- [Application Flow](application-flow.md) — Startup, command dispatch, HTTP request lifecycle, middleware order and shutdown
- [Module Authoring](module-authoring.md) — How to create, structure, test, and integrate a Javelin module
- [CLI Reference](cli-reference.md) — Every `javelin` command with examples and output
- [Kotlin](kotlin.md) — Write the app in Kotlin: setup, SAM handlers, providers and container interop
- [Agent Guide](agent-guide.md) — How AI agents read these docs, bootstrap an app and write Javelin code (`javelin new` generates an `AGENTS.md` that points here)

## Module Index

- [Core](modules/core.md) — Application, Container, Router, Request, Response, Model, View, Log, Middleware, ServiceProvider, HttpKernel, QueryBuilder
- [Application Profile](modules/profile.md) — APP_ENV dev/prod behavior, detailed errors, Netty tuning
- [Starter](modules/starter.md) — Javelin, WorkspaceDefaults, ValidationRuleLoader, default provider stack
- [Config](modules/config.md) — DotenvEnv, YamlConfig, ConfigServiceProvider, environment expression resolution
- [HTTP Common](modules/http-common.md) — shared static asset resolution, trusted proxy resolution, adapter config
- [HTTP JDK](modules/http-jdk.md) — JdkHttpServer, static file serving, trusted proxy resolution, virtual threads
- [HTTP Netty](modules/http-netty.md) — NettyHttpServer, event-loop concurrency, driver selection
- [HTTP Undertow](modules/http-undertow.md) — UndertowHttpServer, worker dispatch, driver selection
- [Database JDBC](modules/db-jdbc.md) — JdbcDatabase, QueryBuilder, named connections, bounded pools, query timing
- [Database Migration](modules/db-migration.md) — YAML migrations, history table, batch rollback, SQL dialects
- [Logging SLF4J](modules/log-slf4j.md) — Slf4jLogger, structured logging, request IDs, MDC, JSON encoder, config-driven levels
- [Exception](modules/exception.md) — global handler, custom error pages, environment-dependent details, sensitive-data redaction
- [View Pebble](modules/view-pebble.md) — Pebble templates, layouts, includes, macros, escaping, caching, shared data
- [JSON Jackson](modules/json-jackson.md) — configurable Jackson mapper, JSON config keys, facade integration
- [Console](modules/console.md) — CLI commands, JavelinConsole, CommandRegistry, generator helpers, AI commands
- [Security](modules/security.md) — password strategies (PBKDF2/BCrypt), secure headers, HSTS/CSP, CORS, CSRF, sessions, session auth, JWT, revocable API tokens, idempotency keys, rate limiting, trusted proxies
- [Validation](modules/validation.md) — string-rule Validator, supported rules, 422 error rendering relationship
- [Cache](modules/cache.md) — Cache interface, InMemoryCache, CacheServiceProvider, TTL-based storage
- [Cache Valkey](modules/cache-valkey.md) — Lettuce-backed Valkey cache provider and config keys
- [Cache Caffeine](modules/cache-caffeine.md) — fast bounded local cache, per-entry TTL, static facade
- [Storage](modules/storage.md) — named disks, x-file-storage adapters, uploads, private downloads, S3/MinIO
- [Scheduler](modules/scheduler.md) — intervals, cron, daily/weekly/monthly, locks, history and queue dispatch
- [Events](modules/events.md) — synchronous, queued and transactional-outbox listeners
- [MCP](modules/mcp.md) — Model Context Protocol server: tools, provider wiring and client setup
- [Mail](modules/mail.md) — SMTP, Pebble templates, attachments, queued delivery and test transport
- [Observability](modules/observability.md) — health, readiness, metrics and tracing
- [Deployment](modules/deployment.md) — config validation, systemd, GraalVM metadata and benchmarks (see also the [deployment guide](deployment.md))
- [Queue](modules/queue.md) — JobQueue contract, handler registry, worker, dispatch/later facade, retry and shutdown
- [Queue Database](modules/queue-database.md) — broker-free durable queue using the existing database
- [Queue Adapters](modules/queue-adapters.md) — file, Valkey/Redis, RabbitMQ and NATS backends
- [Queue NATS](modules/queue-nats.md) — JetStream publish/subscribe and provider config
- [Support](modules/support.md) — Collection, Input, Validation, ValidationRule, Str, Arr, File, Image, Http, Ai, Date, Obj, Html, Security

## Reading Order

If you are an AI agent working in a Javelin app, read the [Agent Guide](agent-guide.md) first. It defines this folder as the single source of truth and the exact reading order for any change.

If you are new to Javelin:

1. Follow the [Quick Start](quick-start.md) for a working app, or [Installation](installation.md) for detailed setup. To work on Javelin itself, see [Working on the framework from source](installation.md#working-on-the-framework-from-source) and [Build And Test](../README.md#build-and-test).
2. Start with [Architecture](architecture.md) to understand the module system and design philosophy.
3. Read [Core](modules/core.md) for all foundational contracts.
4. Read [Starter](modules/starter.md) for the default boot path and entry point.
5. Read [Application Flow](application-flow.md) to trace exactly what happens during boot and request handling.
6. Read [Module Authoring](module-authoring.md) when you need to create or extend a module.
7. Read [Config](modules/config.md) for environment and YAML configuration.
8. Use the module pages for the feature you want to add:
   - [HTTP adapters](modules/http-common.md) for driver selection (`jdk`, `netty`, `undertow`) and the server adapter
   - [Database JDBC](modules/db-jdbc.md) for data access and migrations
   - [View Pebble](modules/view-pebble.md) for template rendering
   - [Security](modules/security.md) for hashing and middleware
   - [Cache Valkey](modules/cache-valkey.md) and [Queue NATS](modules/queue-nats.md) for distributed backends
   - [Logging SLF4J](modules/log-slf4j.md) for logging
9. Use [Console](modules/console.md) for the workspace toolchain and scaffolding commands.
10. Use [CLI Reference](cli-reference.md) for detailed `javelin` command examples with output.
11. See [Deployment](deployment.md) when you are ready to go to production, then [Support](modules/support.md) for helper utilities.
