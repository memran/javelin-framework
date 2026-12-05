# Graph Report - javelin-framework  (2026-12-05)

## Corpus Check
- 527 files · ~130,802 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 77 file(s) not represented in the graph (top: .stub 55, (none) 10, .xml 3)

## Summary
- 5341 nodes · 13245 edges · 298 communities (173 shown, 125 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1858 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8808bae2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- ModuleCatalog
- Override
- CommandContext
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- .text
- StaticAssetResolver
- .from
- Application
- Response
- DatabaseQueue
- Model
- CLI Reference
- Date
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- Middleware
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- ModuleManager
- Validation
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
- .of
- Route
- Override
- Database
- HttpServerAdapter
- Middleware
- JdbcDatabase
- pebble
- Agent Notes
- .write
- ValidationRule
- Disk
- Validator
- .resolve
- JdbcQueryBuilder
- ValidationRule
- jobs
- caddy
- package.json
- with
- Session
- CaffeineCache
- Logger
- FileQueue
- Module Authoring
- nginx
- map
- otel-collector-config.yml
- Str
- Override
- environment
- QueryBuilder
- JobQueue
- Database JDBC Module
- io.javelin.core.HttpKernel
- JsonMapper
- .stringify
- Security Module
- Env
- .instance
- AdultAgeRule
- Quick Start
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- JavelinViewExtension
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
- Provider Loader Module
- SqlTimer
- .output
- .run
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
- Override
- PebbleViewExtensions
- services
- app
- nats
- valkey
- Architecture
- PebbleViewRenderer
- ScheduleSpec
- ViewRenderer
- HealthRegistry
- JdkHttpServer
- MailComposer
- TestConfig
- Scheduler
- com.fasterxml.jackson.databind.ObjectMapper
- CapturingQueue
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
- .header
- queue
- .resolve
- .manager
- StartupProfile
- ValkeyCache
- SmtpTransport.java
- primary
- log
- Logger
- Cache
- .handle
- Production Performance Tuning
- QueryBuilder
- Queue Adapters
- DefaultValidator
- .register
- database
- Obj
- CapturingQueue
- Override
- session
- HTTP JDK Module
- io.javelin.core.StructuredLogger
- NettyHttpServerIntegrationTest
- Security
- security
- WorkspaceAgeRule
- MetricsRegistry
- Core Module
- .queue
- security
- Json.java
- cache
- aggregate-performance.py
- cors
- cache
- io.pebbletemplates.pebble.extension.Filter
- StubSession
- scheduler
- DatabaseExecutionHistory
- scheduler
- CronExpression
- Config
- Distributing providers
- Request
- XFileDisk
- java.util.regex.Pattern
- io.javelin.core.Database
- .render
- otel-collector
- Mail Module
- MailManager
- Application Flow
- NoopLogger
- Javelin.java
- TestConfig
- GraalvmConfigGenerator
- MigrateCommand
- InMemoryFileRecorder
- native
- steps
- ProfileConfig
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Production deployment
- mail
- mail
- NoopLogger
- .execute
- TestMailTransport
- env
- DefaultJsonMapper
- observability
- GenerateCommandSupport
- templates
- session
- on
- path
- .handle
- provider
- Javelin Docs
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- NoopTracer
- Observability Module
- tutorials/README.md
- io.javelin.core.AppProfile
- server
- JdbcDatabaseServiceProvider.java
- MailMessage
- need_command
- Build a secure web app and API
- InMemorySchedulerLock
- AdultAgeRule
- Exception Module
- Scheduler Module
- RecordingLogger
- HTTP Common Module
- HTTP Netty Module
- HTTP Undertow Module
- SchedulerLock
- Queue NATS Module
- Cache Module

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
- `make:job — Generate a queued job` --references--> `JobHandlerRegistry`  [INFERRED]
  docs/cli-reference.md → modules/javelin-queue/src/main/java/io/javelin/queue/JobHandlerRegistry.java
- `LoggingConfig` --references--> `Slf4jLogServiceProvider`  [INFERRED]
  docs/modules/log-slf4j.md → modules/javelin-log-slf4j/src/main/java/io/javelin/log/slf4j/Slf4jLogServiceProvider.java
- `Configuration` --references--> `Disk`  [INFERRED]
  docs/modules/storage.md → modules/javelin-storage/src/main/java/io/javelin/storage/Disk.java
- `File recorder` --references--> `InMemoryFileRecorder`  [INFERRED]
  docs/modules/storage.md → modules/javelin-storage/src/main/java/io/javelin/storage/InMemoryFileRecorder.java
- `Service provider` --references--> `StorageServiceProvider`  [INFERRED]
  docs/modules/storage.md → modules/javelin-storage/src/main/java/io/javelin/storage/StorageServiceProvider.java

## Import Cycles
- None detected.

## Communities (298 total, 125 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.08
Nodes (17): Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, The ServiceProvider Contract, ConfigServiceProvider, ProviderSorter, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider (+9 more)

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

### Community 13 - ".text"
Cohesion: 0.15
Nodes (7): RouteHandler, Router, Routes, Routing, Router, ResolvedRoute, RouterTest

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.22
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 21 - "Application"
Cohesion: 0.06
Nodes (9): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application, JacksonJsonServiceProvider, JavelinStarterServiceProviderTest, TestConfig (+1 more)

### Community 22 - "Response"
Cohesion: 0.06
Nodes (9): DefaultExceptionHandler, HtmlResponse, JsonResponse, RedirectResponse, Response, LimitedInputStream, ValidationErrors, ValidationErrorsTest (+1 more)

### Community 25 - "Model"
Cohesion: 0.09
Nodes (7): Model overridable methods, Behavior, Configuration, Database Queue Module, Database, Model, SampleUser

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (48): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, build — Package the application, cache:clear — Clear application cache, CLI Reference (+40 more)

### Community 28 - ".typedCacheAccessConvertsJsonBackToTheRequestedType"
Cohesion: 0.19
Nodes (6): Model, Model instance methods, Model static methods, ValkeyCacheTest, Cache, User

### Community 29 - "Middleware"
Cohesion: 0.11
Nodes (5): Next, SecurityResponses, AuthorizationMiddlewareTest, RateLimitMiddleware, Bucket

### Community 30 - "ProviderRegistry"
Cohesion: 0.06
Nodes (11): ProviderInstallCommand, ProviderListCommand, JavelinVersion, ProviderConflict, ProviderManifest, ProviderRegistry, ProviderVersion, ProviderRegistryTest (+3 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.10
Nodes (8): Example, Javelin Support, Public API, Arr, Image, Dimensions, Handle, Info

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.06
Nodes (29): Application Profile, Programmatic use, Selecting the profile, What changes, CORS, CSRF, Application profile, CaffeineCacheServiceProvider (+21 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.15
Nodes (5): MigrationRunner, MigrationRunner, MigrationFile, MigrationRecord, TypeReference<>

### Community 37 - "YamlConfig"
Cohesion: 0.05
Nodes (21): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, Secret providers, YamlConfig (+13 more)

### Community 39 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "NettyHttpServer"
Cohesion: 0.28
Nodes (3): NettyHttpServer, RequestHandler, ChannelInitializer<SocketChannel>

### Community 42 - "Handle"
Cohesion: 0.05
Nodes (8): Ai, Handle, Message, Reply, File, Http, Handle, Response

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.10
Nodes (12): Container, Binding, ContainerTest, Alpha, Ambiguous, CircularA, CircularB, CloseableResource (+4 more)

### Community 49 - "Console Module"
Cohesion: 0.06
Nodes (25): AbstractCommand, CLI Commands, CliException, Command, CommandContext, CommandRegistry, Console Module, ConsoleKernel (cli package) (+17 more)

### Community 50 - "PasswordHashStrategy"
Cohesion: 0.09
Nodes (6): Password hashing, BcryptStrategy, PasswordHasher, PasswordHashStrategy, Pbdkdf2Strategy, PasswordHashStrategyTest

### Community 51 - "docker-app.yaml"
Cohesion: 0.11
Nodes (18): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+10 more)

### Community 52 - "with"
Cohesion: 0.07
Nodes (34): runs-on, steps, strategy, jobs, cli-e2e, native-cli, verify, os (+26 more)

### Community 53 - "Javelin Framework"
Cohesion: 0.07
Nodes (28): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, CLI, Create a workspace, Database (+20 more)

### Community 54 - "Config"
Cohesion: 0.09
Nodes (9): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, HttpAdapterConfig (+1 more)

### Community 55 - "Deployment"
Cohesion: 0.11
Nodes (19): Caddy alternative, Deployment, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Graceful Shutdown (+11 more)

### Community 57 - "Route"
Cohesion: 0.10
Nodes (14): Route, HttpMethod, DELETE, GET, HEAD, OPTIONS, PATCH, POST (+6 more)

### Community 58 - "Override"
Cohesion: 0.14
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Database"
Cohesion: 0.67
Nodes (3): Database, QueryBuilder, TransactionCallback

### Community 60 - "HttpServerAdapter"
Cohesion: 0.13
Nodes (10): Core interfaces you can implement, HttpServerAdapter, JdkHttpServiceProvider, Configuration, Configuration, HttpServerAdapter, HttpServerDriverProvider, HttpServerDriverProviderTest (+2 more)

### Community 61 - "Middleware"
Cohesion: 0.12
Nodes (9): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, make:middleware — Generate middleware, Middleware (+1 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 68 - "Disk"
Cohesion: 0.11
Nodes (5): Disk, DownloadPolicy, StorageManager, StoredFile, Storage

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

### Community 76 - "with"
Cohesion: 0.05
Nodes (44): GH_REPO, GH_TOKEN, GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, version, jobs (+36 more)

### Community 77 - "Session"
Cohesion: 0.05
Nodes (12): Cookies and sessions, Cookie-backed sessions, Cookie, Session, SessionStore, CookieAndSessionContractTest, StubSession, InMemorySessionStore (+4 more)

### Community 78 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 81 - "Module Authoring"
Cohesion: 0.05
Nodes (43): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+35 more)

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

### Community 88 - "QueryBuilder"
Cohesion: 0.23
Nodes (3): QueryBuilder, RecordingDatabase, RecordingQueryBuilder

### Community 89 - "JobQueue"
Cohesion: 0.09
Nodes (4): JobQueue, QueueWorker, QueueWorkerConfig, Queue

### Community 90 - "Database JDBC Module"
Cohesion: 0.20
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 92 - "JsonMapper"
Cohesion: 0.20
Nodes (7): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, JsonMapper

### Community 94 - "Security Module"
Cohesion: 0.14
Nodes (7): JWT adapter, 3. Private downloads, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest, AuthenticatedDownloadPolicy

### Community 96 - ".instance"
Cohesion: 0.13
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 98 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.12
Nodes (8): Developer API, DefaultEventDispatcher, EventDispatcher, EventListener, Events, QueuedEvent, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 104 - "JavelinViewExtension"
Cohesion: 0.30
Nodes (3): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (14): web, Developer API, 1. Configure, ValkeyCacheServiceProviderTest, JdbcDatabaseServiceProvider, EventServiceProvider, MailServiceProvider, DbPoolStats (+6 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 113 - "ScheduledTask"
Cohesion: 0.18
Nodes (3): DemoScheduleJob, ScheduledTask, Schedule

### Community 114 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.10
Nodes (10): CorePerformanceRegressionTest, DeepService, FactoryService, InstanceService, LeafService, MiddleService, SingletonService, HttpThroughputRegressionTest (+2 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (27): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+19 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 124 - "Provider Loader Module"
Cohesion: 0.17
Nodes (7): Configuration, Diagnostics, Distribution, Manifest, Provider Loader Module, Service provider, ProviderRegistryServiceProvider

### Community 125 - "SqlTimer"
Cohesion: 0.16
Nodes (4): QueryTimingConfig, SqlTimer, SqlTimerTest, RecordingLogger

### Community 128 - ".headers"
Cohesion: 0.10
Nodes (9): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, HttpKernelTest, ResponseTest, StaticAssetResolverTest (+1 more)

### Community 129 - "Tracer"
Cohesion: 0.16
Nodes (3): Observability, OpenTelemetryTracer, Tracer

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
Cohesion: 0.19
Nodes (4): Html, SupportUtilitiesTest, Person, Profile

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
Cohesion: 0.09
Nodes (18): Queue contracts, Errors, Events Module, Queued listeners, Service provider, Configuration, Contracts, Developer API (+10 more)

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

### Community 147 - "PebbleViewRenderer"
Cohesion: 0.17
Nodes (9): Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider, Shared view data, View Pebble Module, PebbleViewRenderer (+1 more)

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 149 - "ViewRenderer"
Cohesion: 0.21
Nodes (5): View, ViewRenderer, View, ViewRenderer, ViewTest

### Community 150 - "HealthRegistry"
Cohesion: 0.22
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 154 - "Scheduler"
Cohesion: 0.17
Nodes (7): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 156 - "CapturingQueue"
Cohesion: 0.23
Nodes (3): QueueFacadeTest, CapturingQueue, SendEmailJob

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
Cohesion: 0.23
Nodes (4): ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.12
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (6): HttpAdapterConfig, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, HttpTimeoutConfig, HttpTimeoutConfigTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".resolve"
Cohesion: 0.16
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 179 - "ValkeyCache"
Cohesion: 0.27
Nodes (3): InMemoryCache, Cache, ValkeyCache

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.19
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 186 - ".handle"
Cohesion: 0.13
Nodes (6): ConfigurableExceptionHandler, ErrorPageResolver, FileErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 188 - "QueryBuilder"
Cohesion: 0.12
Nodes (7): ModelTest, CastedArticle, EditableUser, SampleHydratedUser, Status, DRAFT, PUBLISHED

### Community 189 - "Queue Adapters"
Cohesion: 0.13
Nodes (13): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`), 1. Configure the queue (+5 more)

### Community 190 - "DefaultValidator"
Cohesion: 0.18
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 195 - "Override"
Cohesion: 0.17
Nodes (3): MailTest, CapturingQueue, TestConfig

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 197 - "HTTP JDK Module"
Cohesion: 0.40
Nodes (5): HTTP JDK Module, JdkHttpServer, Notes, Static file serving, Trusted proxy resolution

### Community 200 - "Security"
Cohesion: 0.17
Nodes (7): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, Security

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 204 - "Core Module"
Cohesion: 0.07
Nodes (28): AppServiceProvider, Phase 2: Boot, Startup Time, Why startup is fast, Application, Bearer authentication and authorization, Config, Container (+20 more)

### Community 205 - ".queue"
Cohesion: 0.22
Nodes (6): Address validation, Configuration, Developer API, Mail Module, Queued delivery and failures, Test transport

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

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 221 - "Distributing providers"
Cohesion: 0.29
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 222 - "Request"
Cohesion: 0.05
Nodes (14): HomeController, UserController, Key Design Decisions, File Uploads, Request, UploadedFile, ExceptionHandler, HttpKernel (+6 more)

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.16
Nodes (6): Backward compatibility, Database Migration Module, Dialects, DatabaseManager, JdbcDatabaseServiceProviderTest, MigrationDialect

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 231 - "Application Flow"
Cohesion: 0.11
Nodes (18): Application Flow, Boot Sequence, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development) (+10 more)

### Community 233 - "Javelin.java"
Cohesion: 0.07
Nodes (25): Main, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, ProviderLoader, ServiceProvider, Default Service Providers (+17 more)

### Community 235 - "GraalvmConfigGenerator"
Cohesion: 0.07
Nodes (16): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Production validation (+8 more)

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.07
Nodes (11): AutomationExampleController, BackendController, QueueExampleController, SecurityExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob (+3 more)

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

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "GenerateCommandSupport"
Cohesion: 0.05
Nodes (12): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand (+4 more)

### Community 257 - "templates"
Cohesion: 0.67
Nodes (3): templates, needs, runs-on

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 259 - "on"
Cohesion: 0.67
Nodes (3): on, push, tags

### Community 260 - "path"
Cohesion: 0.04
Nodes (19): CliException, BenchCommand, DeployNativeConfigCommand, DeployServiceCommand, DeployValidateCommand, DockerCommand, DoctorCommand, LogsCommand (+11 more)

### Community 261 - ".handle"
Cohesion: 0.10
Nodes (7): RequestAttributesTest, CsrfMiddleware, SessionAuthMiddleware, SessionPrincipalResolver, CorsAndCsrfTest, SessionAuthMiddlewareTest, StubSession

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

### Community 271 - "Observability Module"
Cohesion: 0.33
Nodes (5): Endpoints, Health checks, Metrics, Observability Module, Tracing

### Community 272 - "tutorials/README.md"
Cohesion: 0.10
Nodes (17): 1. Disks and cache are configured explicitly, 2. Write and read files, 4. S3 or MinIO, 5. Caching, Files and caching, Notes, 1. Compose and send, 2. Plain text, attachments and inline images (+9 more)

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 278 - "MailMessage"
Cohesion: 0.21
Nodes (3): MailMessage, SmtpConfig, SmtpTransport

### Community 281 - "Build a secure web app and API"
Cohesion: 0.20
Nodes (10): 1. Enable the providers, 2. Build and start the demo, 3. Browser login with CSRF, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, 7. Secrets, Build a secure web app and API (+2 more)

### Community 286 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 287 - "Scheduler Module"
Cohesion: 0.25
Nodes (7): Worker, Configuration, Developer API, Dispatching to queues, Reliability, Scheduler Module, Schedules

### Community 291 - "RecordingLogger"
Cohesion: 0.15
Nodes (3): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger

### Community 297 - "HTTP Common Module"
Cohesion: 0.22
Nodes (7): HTTP Common Module, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, TrustedProxyResolver, Trusted proxy configuration, EtagStats

### Community 298 - "HTTP Netty Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 299 - "HTTP Undertow Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 301 - "Queue NATS Module"
Cohesion: 0.50
Nodes (4): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module

### Community 302 - "Cache Module"
Cohesion: 0.50
Nodes (4): Cache, Cache Module, CacheServiceProvider, Notes

## Knowledge Gaps
- **17 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+12 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1263 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **125 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `ServiceProvider`, `.instance`, `io.javelin.core.ServiceProvider`, `path`, `CommandContext`, `Override`, `Scheduler Module`, `ApplicationTest`, `Javelin.java`, `io.javelin.core.Application`, `list`, `Container`, `map`, `Config`, `HttpServerAdapter`, `.output`, `.register`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _17 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.0784313725490196 - nodes in this community are weakly interconnected._
- **Why does `Collection` connect `Collection` to `Input`, `map`, `SupportUtilitiesTest`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.13675213675213677 - nodes in this community are weakly interconnected._
- **Why does `Response` connect `Response` to `.headers`, `NettyHttpServerIntegrationTest.java`, `RecordingLogger`, `path`, `NettyHttpServer`, `.text`, `Session`, `Json.java`, `.header`, `list`, `Middleware`, `map`, `NettyHttpServer.java`, `io.javelin.core.Request`, `JdkHttpServer`, `Security Module`, `Middleware`, `Request`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `CommandContext` be split into smaller, more focused modules?**
  _Cohesion score 0.05573770491803279 - nodes in this community are weakly interconnected._