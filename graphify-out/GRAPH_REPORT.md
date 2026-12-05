# Graph Report - javelin-framework  (2026-12-05)

## Corpus Check
- 526 files · ~129,881 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 76 file(s) not represented in the graph (top: .stub 55, (none) 10, .xml 3)

## Summary
- 5293 nodes · 13178 edges · 285 communities (177 shown, 108 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1853 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `82657528`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- ModuleManager
- Override
- CommandContext
- io.github.memran:javelin-starter
- Collection
- Application
- .text
- StaticAssetResolver
- .from
- path
- ValidationRuleRegistry
- Response
- DatabaseQueue
- Model
- CLI Reference
- Date
- Core Module
- Middleware
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- TestConfig
- Validation
- duration
- io.javelin.core.ServiceProvider
- MigrationRunner
- YamlConfig
- JdkHttpServerIntegrationTest
- ApplicationTest
- Support Module
- NettyHttpServer
- Handle
- Input
- app.yaml
- list
- StorageServiceProvider
- Container
- Console Module
- PasswordHashStrategy
- docker-app.yaml
- with
- Javelin Framework
- Config
- Deployment
- Disk
- Route
- Override
- Database Queue Module
- HttpServerAdapter
- JacksonJsonServiceProvider.java
- JdbcDatabase
- pebble
- Agent Notes
- .write
- ValidationRule
- StorageManager
- Validator
- .resolve
- JdbcQueryBuilder
- ValidationRule
- jobs
- caddy
- package.json
- XFileDisk
- Session
- CaffeineCache
- Log
- FileQueue
- Module Authoring
- nginx
- otel-collector-config.yml
- Str
- Override
- environment
- Docker Compose
- JobQueue
- Database JDBC Module
- NettyHttpServer
- Authenticated
- .stringify
- .run
- Env
- .of
- AdultAgeRule
- Quick Start
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- AppProfile
- Config
- JsonLogEncoder
- UndertowHttpServerIntegrationTest
- io.javelin.core.Application
- install.sh script
- install.ps1
- ScheduledTask
- .sustainsLoopbackThroughputThroughTheJdkAdapter
- Slf4jLogger
- steps
- Config
- with
- NatsQueue.java
- .handle
- SqlTimer
- .output
- .validate
- .headers
- Tracer
- Installation Guide
- Cache Valkey Module
- db
- SupportUtilitiesTest
- dev.mjs
- .middlewareServesHealthReadyAndMetrics
- depends_on
- healthcheck
- .of
- Arr
- .application
- services
- File
- app
- nats
- valkey
- Architecture
- PebbleViewExtensions
- ScheduleSpec
- HtmlResponse
- HealthRegistry
- MailComposer
- TestConfig
- Scheduler
- JsonMapper
- io.javelin.core.queue.Job
- RabbitMqQueue
- OpenTelemetryTracerTest.java
- primary
- worker
- build.sh script
- log
- database
- server
- ProjectLauncher
- MapConfig
- CliException.java
- Cache
- private
- org.junit.jupiter.api.Test
- Full Worked Example
- queue
- .resolve
- .manager
- .handle
- ValkeyCache
- SmtpTransport.java
- primary
- log
- Logger
- ProviderLoader
- .handle
- Production Performance Tuning
- QueryBuilder
- Queue Adapters
- DefaultValidator
- .config
- database
- Obj
- CapturingQueue
- Override
- session
- .adapterFor
- RecordingLogger
- InMemoryFileRecorder
- Security
- security
- WorkspaceAgeRule
- MetricsRegistry
- Scheduler Module
- ConsoleKernel
- security
- linkedhashmap
- cache
- aggregate-performance.py
- cors
- cache
- .router
- StubSession
- scheduler
- scheduler
- CronExpression
- Config
- AdultAgeRule
- Request
- Cache
- .query
- io.javelin.core.Database
- otel-collector
- Mail Module
- MailManager
- io.javelin.core.Env
- Application Flow
- NoopLogger
- Javelin.java
- Scheduling and events
- JdbcDatabaseServiceProvider.java
- MigrateCommand
- Exception Module
- native
- steps
- NoopTracer
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Production deployment
- mail
- mail
- StartupProfile
- Database
- TestMailTransport
- env
- Status
- observability
- GenerateCommandSupport
- templates
- session
- on
- io.javelin.cli.CommandContext
- .withAttribute
- provider
- Javelin Docs
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- tutorials/README.md
- server
- need_command
- Build a secure web app and API
- InMemorySchedulerLock
- CircularA
- .load
- Config Module
- SchedulerLock

## God Nodes (most connected - your core abstractions)
1. `Application` - 85 edges
2. `Response` - 84 edges
3. `Request` - 83 edges
4. `Collection` - 63 edges
5. `CommandContext` - 58 edges
6. `Router` - 53 edges
7. `ServiceProvider` - 52 edges
8. `Config` - 44 edges
9. `Handle` - 43 edges
10. `JobQueue` - 43 edges

## Surprising Connections (you probably didn't know these)
- `Architecture at a glance` --references--> `ServiceProvider`  [INFERRED]
  README.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java
- `Boot Flow` --references--> `Container`  [INFERRED]
  README.md → modules/javelin-core/src/main/java/io/javelin/core/Container.java
- `Notes` --references--> `ValkeyCacheServiceProvider`  [INFERRED]
  docs/modules/cache.md → modules/javelin-cache-valkey/src/main/java/io/javelin/cache/valkey/ValkeyCacheServiceProvider.java
- `ConsoleServiceProvider` --references--> `ConsoleServiceProvider`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/console/ConsoleServiceProvider.java
- `Trusted proxy configuration` --references--> `JdkHttpServiceProvider`  [INFERRED]
  docs/deployment.md → modules/javelin-http-jdk/src/main/java/io/javelin/http/jdk/JdkHttpServiceProvider.java

## Import Cycles
- None detected.

## Communities (285 total, 108 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.12
Nodes (9): ProviderSorter, ServiceProvider, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider (+1 more)

### Community 2 - "ModuleManager"
Cohesion: 0.13
Nodes (3): ModuleCatalog, ModuleInfo, ModuleManager

### Community 4 - "Override"
Cohesion: 0.14
Nodes (5): MigrationCommandTest, Config, Env, RecordingDatabase, RecordingQueryBuilder

### Community 5 - "CommandContext"
Cohesion: 0.06
Nodes (17): AbstractCommand, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand, ConfigCacheCommand (+9 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+26 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 12 - "Application"
Cohesion: 0.10
Nodes (5): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application

### Community 13 - ".text"
Cohesion: 0.09
Nodes (13): ExceptionHandler, HttpKernel, Router, ResolvedRoute, HttpKernelTest, RouterTest, CorePerformanceRegressionTest, DeepService (+5 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.15
Nodes (8): StaticAssetResolver, StaticCachePolicy, HttpAdapterConfig, StaticAssetResolver, ByteRange, EtagEntry, EtagStats, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.18
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 21 - "ValidationRuleRegistry"
Cohesion: 0.12
Nodes (6): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv, ValidationRuleRegistry

### Community 22 - "Response"
Cohesion: 0.05
Nodes (8): HomeController, DefaultExceptionHandler, JsonResponse, RedirectResponse, Response, LimitedInputStream, ValidationErrors, ValidationErrorsTest

### Community 25 - "Model"
Cohesion: 0.08
Nodes (7): Model overridable methods, Database, Model, QueryBuilder, ModelTest, SampleHydratedUser, SampleUser

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (47): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, build — Package the application, cache:clear — Clear application cache, CLI Reference (+39 more)

### Community 28 - "Core Module"
Cohesion: 0.08
Nodes (23): Application, Config, Container, Container, Core Module, DefaultExceptionHandler, Env, ExceptionHandler (+15 more)

### Community 29 - "Middleware"
Cohesion: 0.05
Nodes (22): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, make:middleware — Generate middleware, Core interfaces you can implement (+14 more)

### Community 30 - "ProviderRegistry"
Cohesion: 0.06
Nodes (11): ProviderInstallCommand, ProviderListCommand, JavelinVersion, ProviderConflict, ProviderManifest, ProviderRegistry, ProviderVersion, ProviderRegistryTest (+3 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - "TestConfig"
Cohesion: 0.19
Nodes (3): JavelinStarterServiceProviderTest, TestConfig, TestEnv

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.10
Nodes (15): Application profile, SecretsServiceProvider, DevProfileMiddleware, ExceptionHandlerServiceProvider, HttpDriverConfig, StaticFallbackConfig, JdkHttpServiceProvider, NettyHttpServiceProvider (+7 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.12
Nodes (9): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationRunner, MigrationFile, MigrationRecord (+1 more)

### Community 39 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 42 - "Handle"
Cohesion: 0.06
Nodes (7): Ai, Handle, Message, Reply, Http, Handle, Response

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.13
Nodes (10): Container, Binding, ContainerTest, Alpha, Ambiguous, CloseableResource, Dependency, Failing (+2 more)

### Community 49 - "Console Module"
Cohesion: 0.13
Nodes (12): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+4 more)

### Community 50 - "PasswordHashStrategy"
Cohesion: 0.11
Nodes (6): Password hashing, BcryptStrategy, PasswordHasher, PasswordHashStrategy, Pbdkdf2Strategy, PasswordHashStrategyTest

### Community 51 - "docker-app.yaml"
Cohesion: 0.11
Nodes (18): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+10 more)

### Community 52 - "with"
Cohesion: 0.07
Nodes (34): runs-on, steps, strategy, jobs, cli-e2e, native-cli, verify, os (+26 more)

### Community 53 - "Javelin Framework"
Cohesion: 0.07
Nodes (27): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, CLI, Create a workspace, Database (+19 more)

### Community 54 - "Config"
Cohesion: 0.08
Nodes (6): Config, DatabaseConfig, Connection, DatabaseConfigTest, ExceptionConfig, JacksonJsonConfig

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 56 - "Disk"
Cohesion: 0.16
Nodes (6): Configuration, File recorder, Service provider, Storage Module, Disk, StoredFile

### Community 57 - "Route"
Cohesion: 0.08
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.13
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Database Queue Module"
Cohesion: 0.50
Nodes (3): Behavior, Configuration, Database Queue Module

### Community 60 - "HttpServerAdapter"
Cohesion: 0.12
Nodes (13): HttpServerAdapter, HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Behavior (+5 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 68 - "StorageManager"
Cohesion: 0.16
Nodes (3): DownloadPolicy, StorageManager, Storage

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 73 - "jobs"
Cohesion: 0.15
Nodes (14): jobs, publish-maven, release, verify, name, permissions, contents, needs (+6 more)

### Community 74 - "caddy"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, caddy

### Community 75 - "package.json"
Cohesion: 0.11
Nodes (19): devDependencies, alpinejs@^3.13.0, esbuild@^0.24.0, tailwindcss@^4.0.0, @tailwindcss/cli@^4.0.0, name, private, scripts (+11 more)

### Community 77 - "Session"
Cohesion: 0.06
Nodes (10): Cookie, Session, SessionStore, CookieAndSessionContractTest, StubSession, InMemorySessionStore, MemorySession, SessionConfig (+2 more)

### Community 78 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 81 - "Module Authoring"
Cohesion: 0.06
Nodes (33): Adding Tests, Adding the module to the parent POM, `bind(A, B)` — reusable factory, Binding Strategies, Checklist for new modules, Config-Driven Modules, Creating a New Interface, Creating your own facade (+25 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.11
Nodes (18): verbosity, exporters, debug, endpoint, endpoint, protocols, traces, processors (+10 more)

### Community 86 - "Override"
Cohesion: 0.21
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "Docker Compose"
Cohesion: 0.08
Nodes (18): AppServiceProvider, Boot Sequence, Phase 1: Entry Point, Phase 2: Boot, Phase 3: Dispatch, Docker Compose, Dockerfile, .dockerignore (+10 more)

### Community 89 - "JobQueue"
Cohesion: 0.13
Nodes (3): JobQueue, QueueWorker, QueueWorkerConfig

### Community 90 - "Database JDBC Module"
Cohesion: 0.20
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 91 - "NettyHttpServer"
Cohesion: 0.16
Nodes (3): JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 92 - "Authenticated"
Cohesion: 0.11
Nodes (13): Bearer authentication, JWT adapter, 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching (+5 more)

### Community 94 - ".run"
Cohesion: 0.13
Nodes (7): FileGenerator, Generator Helpers, Names, TemplateEngine, MakeMigrationCommand, FileGenerator, TemplateEngine

### Community 96 - ".of"
Cohesion: 0.13
Nodes (11): make:job — Generate a queued job, Developer API, Errors, Events Module, Queued listeners, Service provider, QueuedEvent, JobHandlerRegistry (+3 more)

### Community 98 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.11
Nodes (8): AutomationExampleController, UserRegisteredEvent, DefaultEventDispatcher, EventDispatcher, EventListener, Events, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.21
Nodes (3): DemoScheduleJob, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "AppProfile"
Cohesion: 0.16
Nodes (8): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD, ChannelInitializer<SocketChannel>

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.06
Nodes (14): BackendController, web, Service provider, Developer API, 1. Configure, CaffeineCacheConfig, CaffeineCacheServiceProvider, JdbcDatabaseServiceProvider (+6 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.05
Nodes (18): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+10 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (27): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+19 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 123 - "NatsQueue.java"
Cohesion: 0.10
Nodes (5): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module, NatsQueue

### Community 124 - ".handle"
Cohesion: 0.07
Nodes (9): 3. Browser login with CSRF, What happens on a bad CSRF token, RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger, CorsConfig, CorsMiddleware, CsrfMiddleware (+1 more)

### Community 125 - "SqlTimer"
Cohesion: 0.24
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 127 - ".validate"
Cohesion: 0.20
Nodes (3): Production validation, ProductionValidator, ValidationIssue

### Community 128 - ".headers"
Cohesion: 0.14
Nodes (7): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest

### Community 129 - "Tracer"
Cohesion: 0.11
Nodes (8): Endpoints, Health checks, Metrics, Observability Module, Tracing, Observability, OpenTelemetryTracer, Tracer

### Community 130 - "Installation Guide"
Cohesion: 0.17
Nodes (12): 1. Requirements, 2. Install the `javelin` CLI, 3. Framework dependencies, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+4 more)

### Community 131 - "Cache Valkey Module"
Cohesion: 0.50
Nodes (4): Cache Valkey Module, Notes, ValkeyCache, ValkeyCacheServiceProvider

### Community 132 - "db"
Cohesion: 0.25
Nodes (8): environment, image, restart, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER, db

### Community 133 - "SupportUtilitiesTest"
Cohesion: 0.31
Nodes (3): SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 135 - ".middlewareServesHealthReadyAndMetrics"
Cohesion: 0.26
Nodes (3): ObservabilityConfig, ObservabilityTest, TestConfig

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - ".of"
Cohesion: 0.11
Nodes (12): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), Queue Module, Reliability, Job (+4 more)

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 143 - "app"
Cohesion: 0.29
Nodes (7): build, ports, restart, context, dockerfile, services, app

### Community 144 - "nats"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, nats

### Community 145 - "valkey"
Cohesion: 0.33
Nodes (6): valkey, command, image, ports, restart, volumes

### Community 146 - "Architecture"
Cohesion: 0.18
Nodes (11): Architecture, Container (DI), Core Abstractions, Core owns contracts; adapters implement them, Guiding Principles, Middleware pipeline, Module Boundaries, Module Export Diagram (+3 more)

### Community 147 - "PebbleViewExtensions"
Cohesion: 0.06
Nodes (17): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider (+9 more)

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (7): Schedules, Cron, Daily, Interval, Monthly, Weekly, ScheduleSpec

### Community 149 - "HtmlResponse"
Cohesion: 0.23
Nodes (5): Developer API, HtmlResponse, View, ViewRenderer, ViewTest

### Community 150 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 152 - "MailComposer"
Cohesion: 0.12
Nodes (3): Attachment, MailComposer, MailTest

### Community 154 - "Scheduler"
Cohesion: 0.17
Nodes (6): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest

### Community 155 - "JsonMapper"
Cohesion: 0.09
Nodes (11): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, DefaultJsonMapper, JsonMapper (+3 more)

### Community 156 - "io.javelin.core.queue.Job"
Cohesion: 0.15
Nodes (4): Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 157 - "RabbitMqQueue"
Cohesion: 0.18
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 159 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 160 - "worker"
Cohesion: 0.13
Nodes (15): dir, queue, driver, file, retry, worker, backoff, initial_ms (+7 more)

### Community 161 - "build.sh script"
Cohesion: 0.83
Nodes (3): build.sh script, build_assets(), build_java()

### Community 162 - "log"
Cohesion: 0.22
Nodes (9): netty, io, root, log, channel, correlation_id_header, level, request_id_header (+1 more)

### Community 163 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 166 - "server"
Cohesion: 0.22
Nodes (9): server, host, idle_timeout_seconds, port, request_timeout_seconds, static_after_routes, static_cache_immutable, static_cache_seconds (+1 more)

### Community 167 - "ProjectLauncher"
Cohesion: 0.19
Nodes (5): JavelinCli, ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.11
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (9): HttpAdapterConfig, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, RequestInputTest, HttpTimeoutConfig, HttpTimeoutConfigTest, NettyHttpServerIntegrationTest (+1 more)

### Community 174 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 179 - "ValkeyCache"
Cohesion: 0.13
Nodes (8): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes, ValkeyCache, ValkeyCacheTest, Cache

### Community 180 - "SmtpTransport.java"
Cohesion: 0.11
Nodes (4): MailMessage, SmtpConfig, SmtpTransport, Authenticator

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.19
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "ProviderLoader"
Cohesion: 0.11
Nodes (14): Config-List Provider Loading, ProviderLoader, ServiceProvider, Configuration, Diagnostics, Distribution, Manifest, Provider Loader Module (+6 more)

### Community 186 - ".handle"
Cohesion: 0.17
Nodes (4): ConfigurableExceptionHandler, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 188 - "QueryBuilder"
Cohesion: 0.15
Nodes (4): CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder

### Community 189 - "Queue Adapters"
Cohesion: 0.13
Nodes (13): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`), 1. Configure the queue (+5 more)

### Community 190 - "DefaultValidator"
Cohesion: 0.18
Nodes (9): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, 4. Validation and error rendering, DefaultValidator, Validator (+1 more)

### Community 191 - ".config"
Cohesion: 0.09
Nodes (3): TracingProvider, MailServiceProvider, JwtAuthServiceProvider

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 197 - ".adapterFor"
Cohesion: 0.26
Nodes (3): HttpServerDriverProviderTest, DriverConfig, DriverEnv

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 204 - "Scheduler Module"
Cohesion: 0.40
Nodes (5): Configuration, Developer API, Dispatching to queues, Scheduler Module, Schedules

### Community 205 - "ConsoleKernel"
Cohesion: 0.12
Nodes (9): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry (+1 more)

### Community 206 - "security"
Cohesion: 0.15
Nodes (13): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+5 more)

### Community 208 - "cache"
Cohesion: 0.33
Nodes (6): cache, caffeine, driver, url, default_ttl_seconds, maximum_size

### Community 210 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 213 - "cache"
Cohesion: 0.40
Nodes (5): cache, caffeine, driver, default_ttl_seconds, maximum_size

### Community 214 - ".router"
Cohesion: 0.06
Nodes (18): Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Cookie-backed sessions, CORS, CSRF, HSTS and CSP, PasswordHasher (+10 more)

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 222 - "Request"
Cohesion: 0.07
Nodes (8): UserController, Key Design Decisions, Cookies and sessions, Request, MultipartData, PartDisposition, UploadedFile, RequestMultipartTest

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.11
Nodes (4): DatabaseManager, JdbcDatabaseServiceProviderTest, DatabaseExecutionHistory, DatabaseSchedulerLock

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 228 - "Mail Module"
Cohesion: 0.17
Nodes (7): Address validation, Configuration, Logging, Mail Module, Queued delivery and failures, Test transport, MailSubmissionLogger

### Community 229 - "MailManager"
Cohesion: 0.26
Nodes (3): MailManager, MailTransport, Mail

### Community 230 - "io.javelin.core.Env"
Cohesion: 0.24
Nodes (3): EnvSecretProvider, TypeReference<>, TypeReference<>

### Community 231 - "Application Flow"
Cohesion: 0.12
Nodes (17): Application Flow, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development), Error Handling (+9 more)

### Community 233 - "Javelin.java"
Cohesion: 0.07
Nodes (25): Main, Registration order matters, Behavior, Configuration, HTTP Netty Module, Programmatic use, SecurityServiceProvider, Default Service Providers (+17 more)

### Community 234 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 237 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 243 - "UpdateCommand"
Cohesion: 0.18
Nodes (3): UpdateCommand, VersionCommand, Provider

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.05
Nodes (9): SecurityExampleController, StorageExampleController, InvoiceJob, Cache, Json, ErrorPageResolver, FileErrorPageResolver, JwtTokenIssuer (+1 more)

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Production deployment"
Cohesion: 0.25
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 251 - "Database"
Cohesion: 0.67
Nodes (3): Database, QueryBuilder, TransactionCallback

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

### Community 254 - "Status"
Cohesion: 0.67
Nodes (3): Status, DRAFT, PUBLISHED

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "GenerateCommandSupport"
Cohesion: 0.06
Nodes (10): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand (+2 more)

### Community 257 - "templates"
Cohesion: 0.67
Nodes (3): templates, needs, runs-on

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 259 - "on"
Cohesion: 0.67
Nodes (3): on, push, tags

### Community 260 - "io.javelin.cli.CommandContext"
Cohesion: 0.04
Nodes (17): BenchCommand, DeployNativeConfigCommand, DeployServiceCommand, DeployValidateCommand, DockerCommand, DoctorCommand, LogsCommand, MakeViewCommand (+9 more)

### Community 261 - ".withAttribute"
Cohesion: 0.11
Nodes (9): Bearer authentication and authorization, Middleware, RequiresAuthenticationMiddleware, RequestAttributesTest, AuthorizationMiddlewareTest, SessionAuthMiddleware, SessionPrincipalResolver, SessionAuthMiddlewareTest (+1 more)

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 264 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 267 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 268 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 269 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 272 - "tutorials/README.md"
Cohesion: 0.12
Nodes (12): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail, 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose (+4 more)

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 281 - "Build a secure web app and API"
Cohesion: 0.10
Nodes (12): Notes, 1. Enable the providers, 2. Build and start the demo, 5. JWT for the API, 6. CORS preflight, 7. Secrets, Build a secure web app and API, Where to go next (+4 more)

### Community 290 - ".load"
Cohesion: 0.19
Nodes (5): ConfigServiceProvider, ConfigServiceProvider, DotenvEnv, Entry, DotenvEnvTest

### Community 296 - "Config Module"
Cohesion: 0.29
Nodes (7): Config interface methods, Config Module, DotenvEnv, Environment expression resolution, Notes, Secret providers, YamlConfig

## Knowledge Gaps
- **17 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+12 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1239 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **108 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `JobQueue` connect `JobQueue` to `io.javelin.cli.CommandContext`, `.of`, `path`, `MailComposer`, `DatabaseQueue`, `io.javelin.core.queue.Job`, `RabbitMqQueue`, `Core Module`, `duration`, `io.javelin.core.ServiceProvider`, `Database Queue Module`, `HttpServerAdapter`, `Queue Adapters`, `CapturingQueue`, `Override`, `FileQueue`, `Docker Compose`, `.stringify`, `.of`, `io.javelin.core.Request`, `NatsQueue.java`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _17 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.12162162162162163 - nodes in this community are weakly interconnected._
- **Why does `Response` connect `Response` to `.headers`, `duration`, `.withAttribute`, `NettyHttpServer`, `.text`, `Session`, `list`, `NettyHttpServer.java`, `path`, `StaticAssetResolver.java`, `io.javelin.core.Request`, `HtmlResponse`, `NettyHttpServer`, `.handle`, `Middleware`, `Request`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `ModuleManager` be split into smaller, more focused modules?**
  _Cohesion score 0.12550607287449392 - nodes in this community are weakly interconnected._
- **Why does `CommandContext` connect `CommandContext` to `GenerateCommandSupport`, `Override`, `Application`, `list`, `ConsoleKernel`, `linkedhashmap`, `io.javelin.core.Application`, `path`, `.run`, `.output`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.13675213675213677 - nodes in this community are weakly interconnected._