# Graph Report - javelin-framework  (2026-12-05)

## Corpus Check
- 527 files · ~130,283 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 76 file(s) not represented in the graph (top: .stub 55, (none) 10, .xml 3)

## Summary
- 5338 nodes · 13228 edges · 308 communities (180 shown, 128 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1853 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8af77242`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- ModuleManager
- Override
- CommandContext
- io.github.memran:javelin-starter
- Collection
- objects
- .text
- StaticAssetResolver
- .from
- path
- Application
- Response
- DatabaseQueue
- Model
- CLI Reference
- Date
- Core Module
- Request
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- TestConfig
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
- XFileDisk
- Container
- Console Module
- PasswordHashStrategy
- docker-app.yaml
- with
- Javelin Framework
- Config
- Deployment
- Storage Module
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
- Files and caching
- .stringify
- Generator Helpers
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
- app
- nats
- valkey
- Architecture
- PebbleViewRenderer
- ScheduleSpec
- HtmlResponse
- HealthRegistry
- Schedule.java
- MailComposer
- TestConfig
- Scheduler
- com.fasterxml.jackson.databind.ObjectMapper
- JobQueue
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
- io.javelin.core.Response
- queue
- .resolve
- .manager
- .handle
- ValkeyCache
- SmtpTransport.java
- primary
- log
- Logger
- Provider Loader Module
- .handle
- Production Performance Tuning
- QueryBuilder
- Queue Adapters
- DefaultValidator
- database
- Obj
- CapturingQueue
- Override
- session
- HTTP Common Module
- RecordingLogger
- NettyHttpServerIntegrationTest
- Security.java
- security
- WorkspaceAgeRule
- MetricsRegistry
- Scheduler Module
- ConsoleKernel
- security
- cache
- aggregate-performance.py
- cors
- cache
- .handle
- StubSession
- scheduler
- scheduler
- CronExpression
- Config
- ValidationRuleRegistry
- Request
- Cache
- java.util.regex.Pattern
- io.javelin.core.Database
- ContainerTest
- otel-collector
- Mail Module
- MailManager
- io.javelin.core.Env
- Application Flow
- NoopLogger
- Javelin.java
- SecurityExampleController.java
- DefaultExceptionHandler
- MigrateCommand
- CapturingQueue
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
- StubSession
- provider
- Javelin Docs
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- JavelinViewExtension
- JsonMapper
- tutorials/README.md
- .rollbackCommandReplaysYamlDownStatements
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- server
- Override
- MailMessage
- need_command
- DatabaseQueueTest.java
- Build a secure web app and API
- InMemorySchedulerLock
- PebbleViewExtensions
- DeployServiceCommand.java
- web.java
- io.pebbletemplates.pebble.extension.Filter
- CircularA
- .load
- RecordingLogger
- Build a secure web app and API
- LimitedInputStream
- DatabaseExecutionHistory
- Config Module
- Distributing providers
- TestConfig
- SchedulerLock
- Attachment
- Cache Module
- NoopLogger
- FileErrorPageResolver
- JdbcDatabase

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
- `Production validation` --references--> `ProductionValidator`  [INFERRED]
  docs/modules/deployment.md → modules/javelin-deployment/src/main/java/io/javelin/deployment/ProductionValidator.java
- `Notes` --references--> `ValkeyCacheServiceProvider`  [INFERRED]
  docs/modules/cache.md → modules/javelin-cache-valkey/src/main/java/io/javelin/cache/valkey/ValkeyCacheServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java
- `ConsoleServiceProvider` --references--> `ConsoleServiceProvider`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/console/ConsoleServiceProvider.java
- `Trusted proxy configuration` --references--> `JdkHttpServiceProvider`  [INFERRED]
  docs/deployment.md → modules/javelin-http-jdk/src/main/java/io/javelin/http/jdk/JdkHttpServiceProvider.java

## Import Cycles
- None detected.

## Communities (308 total, 128 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.08
Nodes (17): Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, The ServiceProvider Contract, ConfigServiceProvider, ProviderSorter, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider (+9 more)

### Community 2 - "ModuleManager"
Cohesion: 0.13
Nodes (3): ModuleCatalog, ModuleInfo, ModuleManager

### Community 5 - "CommandContext"
Cohesion: 0.05
Nodes (18): AbstractCommand, CliException, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand (+10 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+26 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 12 - "objects"
Cohesion: 0.09
Nodes (3): Json, RetryPolicy, NatsQueueIntegrationTest

### Community 13 - ".text"
Cohesion: 0.10
Nodes (11): Router, ResolvedRoute, HttpKernelTest, RouterTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService (+3 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.17
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 21 - "Application"
Cohesion: 0.06
Nodes (10): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application, ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig (+2 more)

### Community 22 - "Response"
Cohesion: 0.07
Nodes (7): HomeController, HtmlResponse, JsonResponse, RedirectResponse, Response, SecurityResponses, ValidationErrors

### Community 24 - "DatabaseQueue"
Cohesion: 0.15
Nodes (5): Connection configuration, JdbcDatabaseServiceProvider, Named connections and timing, DatabaseQueue, DatabaseQueueTest

### Community 25 - "Model"
Cohesion: 0.09
Nodes (6): Model overridable methods, Database, Model, ModelTest, SampleHydratedUser, SampleUser

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (48): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, build — Package the application, cache:clear — Clear application cache, CLI Reference (+40 more)

### Community 28 - "Core Module"
Cohesion: 0.17
Nodes (12): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, HttpKernel, HttpMethod, Notes (+4 more)

### Community 29 - "Request"
Cohesion: 0.04
Nodes (25): UserController, Layer 1 — Contracts, Bearer authentication and authorization, File Uploads, Middleware, Request, UploadedFile, Bearer authentication (+17 more)

### Community 30 - "ProviderRegistry"
Cohesion: 0.05
Nodes (11): ProviderInstallCommand, ProviderListCommand, JavelinVersion, ProviderConflict, ProviderManifest, ProviderRegistry, ProviderVersion, ProviderRegistryTest (+3 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - "TestConfig"
Cohesion: 0.33
Nodes (3): JavelinStarterServiceProviderTest, TestConfig, TestEnv

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.04
Nodes (38): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider, Service provider, CORS, CSRF (+30 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.16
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
Nodes (5): InMemoryFileRecorder, StorageConfig, DiskConfig, StorageServiceProvider, XFileDisk

### Community 48 - "Container"
Cohesion: 0.17
Nodes (3): Container, Binding, InstanceService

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
Cohesion: 0.09
Nodes (9): CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ExceptionConfig, HttpAdapterConfig, JacksonJsonConfig (+1 more)

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 56 - "Storage Module"
Cohesion: 0.29
Nodes (5): Configuration, Developer API, File recorder, Service provider, Storage Module

### Community 57 - "Route"
Cohesion: 0.07
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.15
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Database Queue Module"
Cohesion: 0.50
Nodes (3): Behavior, Configuration, Database Queue Module

### Community 60 - "HttpServerAdapter"
Cohesion: 0.08
Nodes (20): Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache), Implementing a Core Interface, HttpServerAdapter, JdkHttpServiceProvider, Behavior, Configuration, HTTP Netty Module (+12 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.11
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 68 - "Disk"
Cohesion: 0.10
Nodes (5): Disk, StorageManager, StoredFile, Storage, StorageTest

### Community 70 - ".resolve"
Cohesion: 0.26
Nodes (3): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver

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
Cohesion: 0.08
Nodes (5): Session, SessionStore, StubSession, InMemorySessionStore, MemorySession

### Community 78 - "CaffeineCache"
Cohesion: 0.15
Nodes (8): Cache Caffeine Module, Configuration, Developer API, Service provider, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 81 - "Module Authoring"
Cohesion: 0.05
Nodes (41): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+33 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.11
Nodes (18): verbosity, exporters, debug, endpoint, endpoint, protocols, traces, processors (+10 more)

### Community 86 - "Override"
Cohesion: 0.19
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "Docker Compose"
Cohesion: 0.15
Nodes (11): Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration, Running (+3 more)

### Community 89 - "JobQueue"
Cohesion: 0.08
Nodes (11): make:job — Generate a queued job, Developer API, Errors, Events Module, Queued listeners, Service provider, QueuedEvent, JobHandlerRegistry (+3 more)

### Community 90 - "Database JDBC Module"
Cohesion: 0.50
Nodes (4): Database JDBC Module, Migration YAML format, MigrationRunner, Notes

### Community 91 - "NettyHttpServer"
Cohesion: 0.12
Nodes (3): JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 92 - "Files and caching"
Cohesion: 0.29
Nodes (7): 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching, Notes

### Community 94 - "Generator Helpers"
Cohesion: 0.50
Nodes (4): FileGenerator, Generator Helpers, Names, TemplateEngine

### Community 98 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.13
Nodes (6): DefaultEventDispatcher, EventDispatcher, EventListener, Events, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.18
Nodes (4): DemoScheduleJob, ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "AppProfile"
Cohesion: 0.16
Nodes (8): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD, ChannelInitializer<SocketChannel>

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (13): AppServiceProvider, TracingProvider, 1. Configure, CaffeineCacheServiceProvider, ValkeyCacheServiceProviderTest, EventServiceProvider, MailServiceProvider, DbPoolStats (+5 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.06
Nodes (18): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Production validation (+10 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (27): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+19 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 125 - "SqlTimer"
Cohesion: 0.25
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 127 - ".validate"
Cohesion: 0.14
Nodes (4): DeployValidateCommand, DoctorCommand, ProductionValidator, ValidationIssue

### Community 128 - ".headers"
Cohesion: 0.11
Nodes (9): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, ResponseTest, ValidationErrorsTest, StaticAssetResolverTest, ProfileWiringTest (+1 more)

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
Cohesion: 0.10
Nodes (15): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), NatsQueue, NatsQueueServiceProvider, Notes (+7 more)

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
Cohesion: 0.12
Nodes (17): Architecture, Container (DI), Core Abstractions, Core owns contracts; adapters implement them, Guiding Principles, Key Design Decisions, Layer 0 — Foundation, Layer 2 — Adapters (+9 more)

### Community 147 - "PebbleViewRenderer"
Cohesion: 0.19
Nodes (8): Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Shared view data, View Pebble Module, PebbleViewRenderer, Options

### Community 148 - "ScheduleSpec"
Cohesion: 0.18
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 149 - "HtmlResponse"
Cohesion: 0.23
Nodes (4): Service provider, View, ViewRenderer, ViewTest

### Community 150 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 154 - "Scheduler"
Cohesion: 0.16
Nodes (6): Scheduler, SchedulerConfig, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 155 - "com.fasterxml.jackson.databind.ObjectMapper"
Cohesion: 0.21
Nodes (3): DefaultJsonMapper, JacksonJsonMapper, JacksonJsonMapperTest

### Community 156 - "JobQueue"
Cohesion: 0.18
Nodes (4): JobQueue, Queue, QueueFacadeTest, SendEmailJob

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
Cohesion: 0.10
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (5): CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, RequestInputTest, TrustedProxyResolverTest

### Community 174 - "io.javelin.core.Response"
Cohesion: 0.14
Nodes (5): CorsMiddleware, CsrfMiddleware, SecureHeadersMiddleware, SessionAuthMiddleware, SessionPrincipalResolver

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 180 - "SmtpTransport.java"
Cohesion: 0.12
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.19
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "Provider Loader Module"
Cohesion: 0.33
Nodes (5): Configuration, Diagnostics, Distribution, Manifest, Provider Loader Module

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

### Community 195 - "Override"
Cohesion: 0.18
Nodes (3): MailTest, CapturingQueue, TestConfig

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 197 - "HTTP Common Module"
Cohesion: 0.12
Nodes (13): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, TrustedProxyResolver, HTTP JDK Module, JdkHttpServer (+5 more)

### Community 200 - "Security.java"
Cohesion: 0.09
Nodes (4): Safety, AuthenticatedDownloadPolicy, DownloadPolicy, Security

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 204 - "Scheduler Module"
Cohesion: 0.18
Nodes (10): Application, Container, Container, Worker, Configuration, Developer API, Dispatching to queues, Reliability (+2 more)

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

### Community 214 - ".handle"
Cohesion: 0.12
Nodes (7): Cookies and sessions, Cookie-backed sessions, Cookie, CookieAndSessionContractTest, SessionConfig, SessionMiddleware, SessionMiddlewareTest

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 222 - "Request"
Cohesion: 0.07
Nodes (5): MultipartData, PartDisposition, UploadedFile, RequestMultipartTest, File

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.11
Nodes (7): Backward compatibility, Database Migration Module, Dialects, DatabaseManager, JdbcDatabaseServiceProviderTest, MigrationDialect, DatabaseSchedulerLock

### Community 226 - "ContainerTest"
Cohesion: 0.19
Nodes (8): ContainerTest, Alpha, Ambiguous, CloseableResource, Dependency, Failing, Service, Zeta

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 228 - "Mail Module"
Cohesion: 0.29
Nodes (7): Address validation, Configuration, Developer API, Logging, Mail Module, Queued delivery and failures, Test transport

### Community 229 - "MailManager"
Cohesion: 0.26
Nodes (3): MailManager, MailTransport, Mail

### Community 230 - "io.javelin.core.Env"
Cohesion: 0.19
Nodes (4): EnvSecretProvider, TypeReference<>, TypeReference<>, YamlConfigTest

### Community 231 - "Application Flow"
Cohesion: 0.12
Nodes (17): Application Flow, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development), Error Handling (+9 more)

### Community 233 - "Javelin.java"
Cohesion: 0.05
Nodes (29): Main, Boot Sequence, Phase 1: Entry Point, Phase 2: Boot, Phase 3: Dispatch, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order (+21 more)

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
Cohesion: 0.13
Nodes (7): AutomationExampleController, BackendController, QueueExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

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
Cohesion: 0.04
Nodes (14): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeMigrationCommand, MakeModelCommand, MakeModuleCommand (+6 more)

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
Cohesion: 0.05
Nodes (13): BenchCommand, DeployNativeConfigCommand, DockerCommand, LogsCommand, ModuleAddCommand, ModuleListCommand, ModuleRemoveCommand, ModuleUpdateCommand (+5 more)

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

### Community 270 - "JavelinViewExtension"
Cohesion: 0.30
Nodes (3): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction

### Community 271 - "JsonMapper"
Cohesion: 0.23
Nodes (7): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, JsonMapper

### Community 272 - "tutorials/README.md"
Cohesion: 0.12
Nodes (11): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail, Tutorials, 2. Schedule tasks, 3. Dispatch events (+3 more)

### Community 273 - ".rollbackCommandReplaysYamlDownStatements"
Cohesion: 0.27
Nodes (3): MigrationCommandTest, Env, RecordingDatabase

### Community 275 - ".typedCacheAccessConvertsJsonBackToTheRequestedType"
Cohesion: 0.22
Nodes (6): Model, Model instance methods, Model static methods, ValkeyCacheTest, Cache, User

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 281 - "Build a secure web app and API"
Cohesion: 0.15
Nodes (5): Notes, CompositeSecretProvider, FileSecretProvider, SecretProvider, SecretProviderTest

### Community 290 - ".load"
Cohesion: 0.31
Nodes (3): DotenvEnv, Entry, DotenvEnvTest

### Community 292 - "Build a secure web app and API"
Cohesion: 0.25
Nodes (8): 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, 7. Secrets, Build a secure web app and API, Where to go next

### Community 296 - "Config Module"
Cohesion: 0.25
Nodes (8): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, Secret providers, YamlConfig

### Community 297 - "Distributing providers"
Cohesion: 0.29
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 302 - "Cache Module"
Cohesion: 0.40
Nodes (5): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes

### Community 307 - "JdbcDatabase"
Cohesion: 0.67
Nodes (3): Database operations, JdbcDatabase, QueryBuilder

## Knowledge Gaps
- **17 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+12 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1262 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **128 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `ServiceProvider`, `.headers`, `io.javelin.core.ServiceProvider`, `io.javelin.cli.CommandContext`, `CommandContext`, `ApplicationTest`, `AppProfile`, `Javelin.java`, `io.javelin.core.Application`, `Scheduler Module`, `list`, `Container`, `.rollbackCommandReplaysYamlDownStatements`, `path`, `Config`, `HttpServerAdapter`, `.output`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _17 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.08081632653061224 - nodes in this community are weakly interconnected._
- **Why does `Config` connect `Config` to `TestConfig`, `io.javelin.core.ServiceProvider`, `YamlConfig`, `MapConfig`, `MapConfig`, `.application`, `list`, `arraylist`, `.rollbackCommandReplaysYamlDownStatements`, `path`, `map`, `.from`, `Application`, `HttpServerAdapter`, `SqlTimer`, `Env`?**
  _High betweenness centrality (0.018) - this node is a cross-community bridge._
- **Should `ModuleManager` be split into smaller, more focused modules?**
  _Cohesion score 0.13086770981507823 - nodes in this community are weakly interconnected._
- **Why does `Database` connect `Model` to `io.javelin.core.Database`, `MigrationRunner`, `Database Queue Module`, `Javelin.java`, `Scheduler Module`, `tutorials/README.md`, `.rollbackCommandReplaysYamlDownStatements`, `Architecture`, `JdbcDatabase`, `path`, `QueryBuilder`, `DatabaseQueue`, `Override`, `Database`, `HttpServerAdapter`?**
  _High betweenness centrality (0.016) - this node is a cross-community bridge._
- **Should `CommandContext` be split into smaller, more focused modules?**
  _Cohesion score 0.05052125100240577 - nodes in this community are weakly interconnected._