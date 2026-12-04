# Graph Report - javelin-framework  (2026-12-04)

## Corpus Check
- 524 files · ~126,772 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 72 file(s) not represented in the graph (top: .stub 55, (none) 10, .xml 2)

## Summary
- 5277 nodes · 13150 edges · 309 communities (178 shown, 131 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1855 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `72276fc9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- ModuleManager
- Override
- io.github.memran.javelin:javelin-starter
- CommandContext
- Collection
- web.java
- .text
- StaticAssetResolver
- .from
- Javelin.java
- Response
- DatabaseQueue
- Model
- CLI Reference
- Date
- Core Module
- duration
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- .instance
- Validation
- JdkHttpServer.java
- io.javelin.core.ServiceProvider
- MigrationRunner
- JdkHttpServerIntegrationTest
- ApplicationTest
- Support Module
- NettyHttpServer
- Handle
- Input
- app.yaml
- list
- XFileDisk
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
- RecordingLogger
- HttpServerAdapter
- Json
- Override
- pebble
- Agent Notes
- .write
- ValidationRule
- Session
- Validator
- JdbcDatabase
- JdbcQueryBuilder
- ValidationRule
- jobs
- caddy
- package.json
- .instance
- SessionStore
- CaffeineCache
- Logger
- FileQueue
- Module Authoring
- nginx
- otel-collector-config.yml
- Str
- ServiceProvider
- environment
- Docker Compose
- JobQueue
- Database JDBC Module
- NettyHttpServer
- Files and caching
- .stringify
- .generate
- Env
- .of
- AdultAgeRule
- Quick Start
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- .resolve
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
- io.javelin.core.Response
- NettyHttpServerIntegrationTest
- JacksonJsonServiceProvider.java
- .headers
- Tracer
- Installation Guide
- Cache Valkey Module
- db
- SupportUtilitiesTest
- dev.mjs
- .handle
- depends_on
- healthcheck
- .of
- io.javelin.core.Middleware
- AppProfile
- services
- ConsoleKernel
- app
- nats
- valkey
- Architecture
- PebbleViewExtensions
- ScheduleSpec
- HtmlResponse
- Authenticated
- Schedule.java
- MailComposer
- TestConfig
- Scheduler
- OpenTelemetryTracerTest.java
- CapturingQueue
- RabbitMqQueue
- DeveloperWorkflowTest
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
- .run
- java.util.regex.Pattern
- queue
- .resolve
- .manager
- ContainerTest
- ValkeyCache
- SmtpTransport.java
- primary
- log
- aggregate-performance.py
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
- Full Worked Example
- ConsoleOutput
- .handle
- TestConfig
- security
- HealthRegistry
- .text
- .shutdown
- ConsoleKernel
- security
- map
- cache
- Request
- cors
- cache
- Arr
- StubSession
- scheduler
- StructuredLogger
- scheduler
- CronExpression
- Config
- RecordingLogger
- UploadedFile
- Cache
- TestConfig
- io.javelin.core.Database
- Provider Loader Module
- otel-collector
- Mail Module
- MailManager
- io.javelin.core.Env
- Application Flow
- MetricsRegistry
- .boot
- JdkHttpServer
- Exception Module
- MigrateCommand
- Cache Module
- native
- steps
- Distributing providers
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Observability Module
- mail
- mail
- HTTP Common Module
- StubSession
- Attachment
- env
- Scheduling and events
- observability
- AdultAgeRule
- templates
- session
- on
- GenerateCommandSupport
- StubSession
- provider
- HTTP Netty Module
- Javelin Docs
- .execute
- ProfileConfig
- cors
- errors
- observability
- ProviderRegistryTest
- NoopTracer
- tutorials/README.md
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- NoopLogger
- server
- ProviderVersion
- HTTP Undertow Module
- need_command
- .login
- Build a secure web app and API
- LimitedInputStream
- ProviderInstallCommand
- com.fasterxml.jackson.databind.ObjectMapper
- ModuleCatalog
- DatabaseExecutionHistory
- CircularA
- .load
- ProviderListCommand
- ObservabilityMiddleware
- FileSecretProvider
- DefaultJsonMapper
- Config Module
- JavelinVersion
- .composerViewAndQueueDispatch
- ProviderConflict
- SchedulerLock
- DemoScheduleJob
- Status
- NoopLogger
- Database
- io.github.memran.javelin:javelin-bom
- io.github.memran.javelin:javelin-parent

## God Nodes (most connected - your core abstractions)
1. `Application` - 85 edges
2. `Response` - 84 edges
3. `Request` - 83 edges
4. `Collection` - 63 edges
5. `CommandContext` - 60 edges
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
- `make:middleware — Generate middleware` --references--> `Middleware`  [INFERRED]
  docs/cli-reference.md → modules/javelin-core/src/main/java/io/javelin/core/Middleware.java
- `Config-List Provider Loading` --references--> `ProviderLoader`  [INFERRED]
  docs/module-authoring.md → modules/javelin-core/src/main/java/io/javelin/core/ProviderLoader.java
- `Checklist for new modules` --references--> `ServiceProvider`  [INFERRED]
  docs/module-authoring.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java

## Import Cycles
- None detected.

## Communities (309 total, 131 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.15
Nodes (8): ProviderSorter, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider, ThirdProvider

### Community 5 - "io.github.memran.javelin:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran.javelin:javelin-cache, io.github.memran.javelin:javelin-cache-caffeine, io.github.memran.javelin:javelin-cache-valkey, io.github.memran.javelin:javelin-config, io.github.memran.javelin:javelin-console, io.github.memran.javelin:javelin-core, io.github.memran.javelin:javelin-db-jdbc, io.github.memran.javelin:javelin-db-migration (+26 more)

### Community 9 - "CommandContext"
Cohesion: 0.03
Nodes (35): AbstractCommand, CliException, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand (+27 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 13 - ".text"
Cohesion: 0.12
Nodes (9): Router, ResolvedRoute, RouterTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService, MiddleService (+1 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.20
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 21 - "Javelin.java"
Cohesion: 0.06
Nodes (24): Main, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, SecureHeadersMiddleware, SecurityServiceProvider, Default Service Providers (+16 more)

### Community 22 - "Response"
Cohesion: 0.05
Nodes (11): DefaultExceptionHandler, JsonResponse, Middleware, Next, RedirectResponse, Response, RequiresPermissionMiddleware, SecurityResponses (+3 more)

### Community 25 - "Model"
Cohesion: 0.09
Nodes (6): Model overridable methods, Database, Model, ModelTest, SampleHydratedUser, SampleUser

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (48): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, build — Package the application, cache:clear — Clear application cache, CLI Reference (+40 more)

### Community 28 - "Core Module"
Cohesion: 0.14
Nodes (14): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, HttpKernel, HttpMethod, HttpServerAdapter (+6 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - ".instance"
Cohesion: 0.07
Nodes (11): JavelinConsole, Application profile, ServeCommand, JavelinConsole, RouteListCommand, ServeCommand, Application, DevProfileMiddleware (+3 more)

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.06
Nodes (31): TrustedProxyResolver, Bearer authentication, Cookie-backed sessions, CORS, CSRF, HSTS and CSP, PasswordHasher, RateLimitMiddleware (+23 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.15
Nodes (5): MigrationRunner, MigrationRunner, MigrationFile, MigrationRecord, TypeReference<>

### Community 39 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 42 - "Handle"
Cohesion: 0.06
Nodes (9): 3. Browser login with CSRF, What happens on a bad CSRF token, Ai, Handle, Message, Reply, Http, Handle (+1 more)

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "XFileDisk"
Cohesion: 0.08
Nodes (9): Configuration, File recorder, Service provider, Storage Module, InMemoryFileRecorder, StorageConfig, DiskConfig, StorageServiceProvider (+1 more)

### Community 48 - "Container"
Cohesion: 0.17
Nodes (3): Container, Binding, InstanceService

### Community 49 - "Console Module"
Cohesion: 0.11
Nodes (16): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+8 more)

### Community 50 - "PasswordHashStrategy"
Cohesion: 0.09
Nodes (6): Password hashing, BcryptStrategy, PasswordHasher, PasswordHashStrategy, Pbdkdf2Strategy, PasswordHashStrategyTest

### Community 51 - "docker-app.yaml"
Cohesion: 0.11
Nodes (18): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+10 more)

### Community 52 - "with"
Cohesion: 0.08
Nodes (29): runs-on, steps, strategy, jobs, cli-e2e, verify, os, name (+21 more)

### Community 53 - "Javelin Framework"
Cohesion: 0.08
Nodes (26): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, CLI, Database, Documentation (+18 more)

### Community 54 - "Config"
Cohesion: 0.08
Nodes (10): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, ExceptionConfig (+2 more)

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 56 - "Disk"
Cohesion: 0.10
Nodes (6): Disk, DownloadPolicy, StorageManager, StoredFile, Storage, StorageTest

### Community 57 - "Route"
Cohesion: 0.08
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.13
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "RecordingLogger"
Cohesion: 0.24
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 60 - "HttpServerAdapter"
Cohesion: 0.11
Nodes (14): HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Configuration, Configuration (+6 more)

### Community 61 - "Json"
Cohesion: 0.20
Nodes (7): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, JsonMapper

### Community 62 - "Override"
Cohesion: 0.20
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 68 - "Session"
Cohesion: 0.11
Nodes (6): Cookie, Session, CookieAndSessionContractTest, SessionConfig, SessionMiddleware, SessionMiddlewareTest

### Community 72 - "ValidationRule"
Cohesion: 0.15
Nodes (3): AbstractWorkspaceRule, WorkspaceAgeRule, ValidationRule

### Community 73 - "jobs"
Cohesion: 0.15
Nodes (14): jobs, publish-maven, release, verify, name, permissions, contents, needs (+6 more)

### Community 74 - "caddy"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, caddy

### Community 75 - "package.json"
Cohesion: 0.11
Nodes (19): devDependencies, alpinejs@^3.13.0, esbuild@^0.24.0, tailwindcss@^4.0.0, @tailwindcss/cli@^4.0.0, name, private, scripts (+11 more)

### Community 76 - ".instance"
Cohesion: 0.11
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 77 - "SessionStore"
Cohesion: 0.14
Nodes (3): SessionStore, InMemorySessionStore, MemorySession

### Community 78 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 79 - "Logger"
Cohesion: 0.16
Nodes (8): Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger, Log, Logger

### Community 81 - "Module Authoring"
Cohesion: 0.07
Nodes (29): Adding Tests, `bind(A, B)` — reusable factory, Binding Strategies, Checklist for new modules, Config-Driven Modules, Config-List Provider Loading, Creating a New Interface, Creating your own facade (+21 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.11
Nodes (18): verbosity, exporters, debug, endpoint, endpoint, protocols, traces, processors (+10 more)

### Community 86 - "ServiceProvider"
Cohesion: 0.13
Nodes (10): Adding the module to the parent POM, Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, pom.xml Setup, The ServiceProvider Contract, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider (+2 more)

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "Docker Compose"
Cohesion: 0.22
Nodes (9): Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration, Running (+1 more)

### Community 89 - "JobQueue"
Cohesion: 0.09
Nodes (4): JobQueue, QueueWorker, QueueWorkerConfig, Queue

### Community 90 - "Database JDBC Module"
Cohesion: 0.20
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 92 - "Files and caching"
Cohesion: 0.18
Nodes (8): 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching, Notes, AuthenticatedDownloadPolicy

### Community 94 - ".generate"
Cohesion: 0.12
Nodes (3): MakeMigrationCommand, FileGenerator, TemplateEngine

### Community 96 - ".of"
Cohesion: 0.14
Nodes (11): make:job — Generate a queued job, Errors, Events Module, Queued listeners, Service provider, Contracts, RetryPolicy, JobHandlerRegistry (+3 more)

### Community 98 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.12
Nodes (8): Developer API, DefaultEventDispatcher, EventDispatcher, EventListener, Events, QueuedEvent, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.16
Nodes (9): Configuration, Developer API, Dispatching to queues, Reliability, Scheduler Module, Schedules, ExecutionHistory, ExecutionRecord (+1 more)

### Community 104 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (13): Developer API, 1. Configure, CaffeineCacheServiceProvider, ValkeyCacheServiceProviderTest, JdbcDatabaseServiceProvider, EventServiceProvider, MailServiceProvider, DbPoolStats (+5 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.05
Nodes (19): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Production validation (+11 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (26): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+18 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 124 - "io.javelin.core.Response"
Cohesion: 0.17
Nodes (3): FileErrorPageResolver, CorsConfig, CorsMiddleware

### Community 128 - ".headers"
Cohesion: 0.09
Nodes (12): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, HttpKernelTest, ResponseTest, ValidationErrorsTest (+4 more)

### Community 129 - "Tracer"
Cohesion: 0.16
Nodes (3): Observability, OpenTelemetryTracer, Tracer

### Community 130 - "Installation Guide"
Cohesion: 0.20
Nodes (10): 1. Requirements, 2. Install the `javelin` CLI, 3. Make the framework artifacts available, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+2 more)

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

### Community 135 - ".handle"
Cohesion: 0.12
Nodes (5): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, ObservabilityConfig, ObservabilityTest, TestConfig

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - ".of"
Cohesion: 0.09
Nodes (14): Queue contracts, Configuration, Developer API, Contracts (javelin-core), NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module (+6 more)

### Community 139 - "io.javelin.core.Middleware"
Cohesion: 0.21
Nodes (4): CsrfMiddleware, SecureHeadersMiddleware, SessionAuthMiddleware, SessionPrincipalResolver

### Community 140 - "AppProfile"
Cohesion: 0.22
Nodes (7): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "ConsoleKernel"
Cohesion: 0.36
Nodes (3): MigrationCommandTest, Env, RecordingDatabase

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
Cohesion: 0.17
Nodes (12): Architecture, Container (DI), Core Abstractions, Core owns contracts; adapters implement them, Guiding Principles, Key Design Decisions, Middleware pipeline, Module Boundaries (+4 more)

### Community 147 - "PebbleViewExtensions"
Cohesion: 0.06
Nodes (16): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider (+8 more)

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (6): Cron, Daily, Interval, Monthly, Weekly, ScheduleSpec

### Community 149 - "HtmlResponse"
Cohesion: 0.10
Nodes (14): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache) (+6 more)

### Community 150 - "Authenticated"
Cohesion: 0.16
Nodes (7): Bearer authentication and authorization, Middleware, JWT adapter, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest

### Community 154 - "Scheduler"
Cohesion: 0.15
Nodes (7): InMemorySchedulerLock, Entry, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest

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
Cohesion: 0.19
Nodes (5): JavelinCli, ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.11
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".resolve"
Cohesion: 0.16
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 178 - "ContainerTest"
Cohesion: 0.19
Nodes (8): ContainerTest, Alpha, Ambiguous, CloseableResource, Dependency, Failing, Service, Zeta

### Community 179 - "ValkeyCache"
Cohesion: 0.27
Nodes (3): InMemoryCache, Cache, ValkeyCache

### Community 180 - "SmtpTransport.java"
Cohesion: 0.12
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 186 - ".handle"
Cohesion: 0.14
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 188 - "QueryBuilder"
Cohesion: 0.13
Nodes (5): QueryBuilder, CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder

### Community 189 - "Queue Adapters"
Cohesion: 0.13
Nodes (13): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`), 1. Configure the queue (+5 more)

### Community 190 - "DefaultValidator"
Cohesion: 0.20
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 197 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 204 - ".shutdown"
Cohesion: 0.40
Nodes (4): Application, Container, Container, Worker

### Community 205 - "ConsoleKernel"
Cohesion: 0.12
Nodes (9): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry (+1 more)

### Community 206 - "security"
Cohesion: 0.15
Nodes (13): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+5 more)

### Community 208 - "cache"
Cohesion: 0.33
Nodes (6): cache, caffeine, driver, url, default_ttl_seconds, maximum_size

### Community 209 - "Request"
Cohesion: 0.06
Nodes (14): HomeController, UserController, Cookies and sessions, File Uploads, Request, UploadedFile, ExceptionHandler, HttpKernel (+6 more)

### Community 210 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 213 - "cache"
Cohesion: 0.40
Nodes (5): cache, caffeine, driver, default_ttl_seconds, maximum_size

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - "StructuredLogger"
Cohesion: 0.20
Nodes (3): Log, Logger, StructuredLogger

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 222 - "UploadedFile"
Cohesion: 0.06
Nodes (7): Safety, MultipartData, PartDisposition, UploadedFile, RequestMultipartTest, File, Security

### Community 224 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.13
Nodes (7): Backward compatibility, Database Migration Module, Dialects, DatabaseManager, JdbcDatabaseServiceProviderTest, MigrationDialect, MigrationDialects

### Community 226 - "Provider Loader Module"
Cohesion: 0.29
Nodes (6): Configuration, Diagnostics, Distribution, Manifest, Provider Loader Module, Service provider

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 228 - "Mail Module"
Cohesion: 0.15
Nodes (9): Address validation, Configuration, Developer API, Logging, Mail Module, Queued delivery and failures, Test transport, MailMessage (+1 more)

### Community 229 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 230 - "io.javelin.core.Env"
Cohesion: 0.22
Nodes (4): EnvSecretProvider, YamlConfig, TypeReference<>, TypeReference<>

### Community 231 - "Application Flow"
Cohesion: 0.13
Nodes (15): Application Flow, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development), Error Handling (+7 more)

### Community 233 - ".boot"
Cohesion: 0.22
Nodes (7): AppServiceProvider, Boot Sequence, Phase 1: Entry Point, Phase 2: Boot, Phase 3: Dispatch, Startup Time, Why startup is fast

### Community 235 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 237 - "Cache Module"
Cohesion: 0.50
Nodes (4): Cache, Cache Module, CacheServiceProvider, Notes

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 241 - "Distributing providers"
Cohesion: 0.29
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.14
Nodes (7): AutomationExampleController, BackendController, QueueExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Observability Module"
Cohesion: 0.33
Nodes (5): Endpoints, Health checks, Metrics, Observability Module, Tracing

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 250 - "HTTP Common Module"
Cohesion: 0.17
Nodes (8): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, HttpTimeoutConfig, EtagStats, HttpTimeoutConfigTest

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

### Community 254 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 257 - "templates"
Cohesion: 0.67
Nodes (3): templates, needs, runs-on

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 259 - "on"
Cohesion: 0.67
Nodes (3): on, push, tags

### Community 260 - "GenerateCommandSupport"
Cohesion: 0.07
Nodes (8): GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand, MakeServiceCommand

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 263 - "HTTP Netty Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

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
Cohesion: 0.11
Nodes (13): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail, 1. Observe the application, 2. Validate configuration, 3. Package and run (+5 more)

### Community 273 - ".typedCacheAccessConvertsJsonBackToTheRequestedType"
Cohesion: 0.19
Nodes (6): Model, Model instance methods, Model static methods, ValkeyCacheTest, Cache, User

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 278 - "HTTP Undertow Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 281 - "Build a secure web app and API"
Cohesion: 0.29
Nodes (7): 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, Build a secure web app and API, Where to go next

### Community 290 - ".load"
Cohesion: 0.22
Nodes (4): DotenvEnv, Entry, DotenvEnvTest, YamlConfigTest

### Community 294 - "FileSecretProvider"
Cohesion: 0.14
Nodes (6): Notes, 7. Secrets, CompositeSecretProvider, FileSecretProvider, SecretProvider, SecretProviderTest

### Community 296 - "Config Module"
Cohesion: 0.17
Nodes (9): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, Secret providers, YamlConfig (+1 more)

### Community 302 - "Status"
Cohesion: 0.67
Nodes (3): Status, DRAFT, PUBLISHED

### Community 305 - "Database"
Cohesion: 0.24
Nodes (6): Database, QueryBuilder, TransactionCallback, Behavior, Configuration, Database Queue Module

## Knowledge Gaps
- **17 isolated node(s):** `io.github.memran.javelin:javelin-bom`, `io.github.memran.javelin:javelin-parent`, `DEV`, `PROD`, `API` (+12 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1233 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **131 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Collection` connect `Collection` to `Collection.java`, `SupportUtilitiesTest`?**
  _High betweenness centrality (0.044) - this node is a cross-community bridge._
- **What connects `io.github.memran.javelin:javelin-bom`, `io.github.memran.javelin:javelin-parent`, `DEV` to the rest of the system?**
  _17 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.14532019704433496 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `.instance` to `ServiceProvider`, `.headers`, `CommandContext`, `AppProfile`, `ConsoleKernel`, `Javelin.java`, `io.javelin.core.ServiceProvider`, `ApplicationTest`, `Config Module`, `list`, `Container`, `HttpServerAdapter`, `.register`, `ConsoleOutput`, `.instance`, `.shutdown`, `map`, `ServiceProvider`, `io.javelin.core.Application`, `.output`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `CommandContext` be split into smaller, more focused modules?**
  _Cohesion score 0.02655844155844156 - nodes in this community are weakly interconnected._
- **Why does `CLI Reference` connect `CLI Reference` to `docs/README.md`, `.of`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Collection` be split into smaller, more focused modules?**
  _Cohesion score 0.05505952380952381 - nodes in this community are weakly interconnected._