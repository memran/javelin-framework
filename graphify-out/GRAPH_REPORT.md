# Graph Report - javelin-framework  (2026-12-13)

## Corpus Check
- 579 files · ~155,829 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 6012 nodes · 15201 edges · 332 communities (198 shown, 134 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2177 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0718ef4f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- Disk
- Override
- McpServer
- AdultAgeRule
- io.github.memran:javelin-starter
- Collection
- .text
- StaticAssetResolver
- .from
- io.javelin.cli.CommandContext
- Response
- Override
- Model
- RetryPolicy
- CLI Reference
- Date
- MemoryApiTokenStore
- GenerateCommandSupport
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- objects
- Validation
- JdkHttpServer.java
- MigrationRunner
- MailComposer
- JdkHttpServerIntegrationTest
- .send
- Support Module
- DefaultValidator
- Javelin
- Input
- app.yaml
- map
- StorageServiceProvider
- Container
- Console Module
- PasswordHashStrategy
- docker-app.yaml
- with
- Javelin Framework
- io.javelin.core.Config
- Application Flow
- .status
- Route
- Override
- Javelin.java
- MemoryIdempotencyStore
- HealthRegistry
- JobQueue
- pebble
- Agent Notes
- .write
- ValidationRule
- UndertowHttpServerIntegrationTest
- Validator
- .resolve
- Deployment Module
- ValidationRule
- MultipartData
- caddy
- package.json
- with
- Override
- DatabaseQueue
- Log
- FileQueue
- Module Authoring
- nginx
- .pruneDeletesOnlyOldPublishedRows
- otel-collector-config.yml
- Str
- Handle
- environment
- QueryBuilder
- .run
- Quick Start
- build-docs-site.py
- com.fasterxml.jackson.databind.ObjectMapper
- .stringify
- .keys
- Env
- Provider Loader Module
- ApplicationTest
- NettyHttpServer
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- JdbcQueryBuilder
- Config
- JsonLogEncoder
- XFileDisk
- io.javelin.core.Application
- install.sh script
- install.ps1
- ScheduledTask
- .handle
- Slf4jLogger
- steps
- Config
- with
- NatsQueue.java
- Database CRUD, step by step
- DatabaseApiTokenStore.java
- .output
- CaffeineCache
- Num
- OpenTelemetryTracerTest.java
- Installation Guide
- .metricsResponse
- db
- SupportUtilitiesTest
- dev.mjs
- TestConfig
- depends_on
- healthcheck
- InMemoryQueue
- Tracer
- JdbcDatabase
- services
- ConsoleKernel
- app
- nats
- valkey
- Architecture
- GraalvmConfigGenerator
- ScheduleSpec
- Docker Tutorial
- .sustainsLoopbackThroughputThroughTheJdkAdapter
- AppProfile
- CapturingQueue
- TestConfig
- TaskDefinition
- Handle
- .Handle
- RabbitMqQueue
- .application
- primary
- worker
- build.sh script
- log
- database
- .register
- server
- ProjectLauncher
- MapConfig
- CliException.java
- DatabaseApiTokenStore
- private
- org.junit.jupiter.api.Test
- DefaultValidator
- queue
- Request
- .manager
- MailManager
- ValkeyCache
- CircuitBreaker
- primary
- log
- Logger
- .selectsTheSameConstructorWhenSeveralHaveTheSameArity
- .handle
- .handle
- StubSession
- tutorials/README.md
- RecordingLogger
- ProductionValidator
- database
- Obj
- io.javelin.core.TransactionCallback
- Override
- session
- optional
- Arr
- NettyHttpServerIntegrationTest
- .ignoresKotlinDefaultArgumentMarkerOverloads
- security
- Production Performance Tuning
- SqlTimer
- Using Kotlin in your app
- Storage Module
- security
- cache
- aggregate-performance.py
- cors
- cache
- Cache Valkey Module
- io.javelin.core.Env
- scheduler
- ProviderVersion
- scheduler
- CronExpression
- Config
- CapturingQueue
- InMemoryFileRecorder
- SystemdUnit
- ProviderInstallCommand
- JdbcDatabaseServiceProvider
- MetricsRegistry
- otel-collector
- StubSession
- Mail Module
- RecordingLogger
- Session
- DatabaseExecutionHistory
- .instance
- Application
- inputs
- MigrateCommand
- AdultAgeRule
- ProviderRegistryTest
- .composerViewAndQueueDispatch
- Json.java
- Config
- VersionCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Mail Module
- mail
- mail
- PebbleViewExtensions
- DownloadPolicy
- AI Commands
- with
- LimitedInputStream
- observability
- SmtpTransport.java
- maven-release.yml
- session
- ProviderListCommand
- CommandContext
- Deployment
- provider
- Build a secure web app and API
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- env
- HTTP Common Module
- Distributing providers
- WorkspaceAgeRule
- .load
- server
- Database JDBC Module
- ModuleCatalog
- need_command
- .database
- io.javelin.core.ServiceProvider
- InMemorySchedulerLock
- Config
- steps
- Agent Guide
- .resolve
- Exception Module
- TestConfig
- include_dependencies
- Next
- DbIdentifiers
- Scheduling and events
- migrate — Run pending migrations
- modules
- publish
- TestConfig
- .handle
- Testing your app
- NoopLogger
- Operator
- Config
- Core Module
- InMemoryCache
- .handle
- Docker Compose
- NoopLogger
- TestMailTransport
- Html
- JavelinVersion
- CircularA
- ValidationRuleRegistry
- Config Module
- CloseableResource
- JdbcQueryBuilder.java
- NoopTracer
- Production deployment
- SchedulerLock
- Scheduler Module
- DemoScheduleJob

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 64 edges
5. `Router` - 56 edges
6. `CommandContext` - 54 edges
7. `Database` - 52 edges
8. `ServiceProvider` - 52 edges
9. `Config` - 44 edges
10. `CLI Reference` - 44 edges

## Surprising Connections (you probably didn't know these)
- `6. Nullability` --references--> `Container`  [INFERRED]
  docs/kotlin.md → modules/javelin-core/src/main/java/io/javelin/core/Container.java
- `Router` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `Routes` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `ProviderLoader` --references--> `ProviderLoader`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/ProviderLoader.java
- `Notes` --references--> `ServiceProvider`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java

## Import Cycles
- None detected.

## Communities (332 total, 134 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.09
Nodes (16): Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, The ServiceProvider Contract, ProviderSorter, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider (+8 more)

### Community 2 - "Disk"
Cohesion: 0.12
Nodes (4): Disk, StorageManager, StoredFile, Storage

### Community 4 - "Override"
Cohesion: 0.15
Nodes (4): Config, Env, RecordingDatabase, RecordingQueryBuilder

### Community 5 - "McpServer"
Cohesion: 0.10
Nodes (15): Client setup, MCP Module, McpServer, McpServiceProvider, Notes, 1. Let an agent work in your app, 2. Use the CLI AI helpers, 3. Call a model from Java (+7 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.16
Nodes (36): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+28 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 12 - ".text"
Cohesion: 0.12
Nodes (8): Router, RouterTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService, MiddleService, SingletonService

### Community 15 - "StaticAssetResolver"
Cohesion: 0.21
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.19
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "io.javelin.cli.CommandContext"
Cohesion: 0.04
Nodes (17): BenchCommand, ConfigCacheCommand, DeployNativeConfigCommand, DeployValidateCommand, DevCommand, DockerCommand, DoctorCommand, LogsCommand (+9 more)

### Community 21 - "Response"
Cohesion: 0.06
Nodes (7): HomeController, DefaultExceptionHandler, JsonResponse, RedirectResponse, Response, ValidationErrors, ValidationErrorsTest

### Community 22 - "Override"
Cohesion: 0.11
Nodes (5): DatabaseRateLimitStore, DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.08
Nodes (10): Behavior, Configuration, Database Queue Module, Programmatic use, IdempotencyMiddleware, IdempotencyStore, Database, Model (+2 more)

### Community 25 - "RetryPolicy"
Cohesion: 0.11
Nodes (12): Queue contracts, Contracts, Developer API, Contracts (javelin-core), NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module (+4 more)

### Community 26 - "CLI Reference"
Cohesion: 0.05
Nodes (42): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, Config, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata (+34 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - "GenerateCommandSupport"
Cohesion: 0.07
Nodes (8): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeServiceCommand

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 34 - "JdkHttpServer.java"
Cohesion: 0.15
Nodes (3): JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 36 - "MigrationRunner"
Cohesion: 0.08
Nodes (11): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, RowMapper, MigrationDialect, MigrationDialects, MigrationRunner (+3 more)

### Community 37 - "MailComposer"
Cohesion: 0.13
Nodes (3): AutomationExampleController, Attachment, MailComposer

### Community 39 - ".send"
Cohesion: 0.15
Nodes (4): 3. Browser login with CSRF, What happens on a bad CSRF token, Message, Reply

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (41): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+33 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.14
Nodes (6): Notes, 7. Secrets, CompositeSecretProvider, FileSecretProvider, SecretProvider, SecretProviderTest

### Community 42 - "Javelin"
Cohesion: 0.15
Nodes (9): Main, Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, System property overrides (+1 more)

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.20
Nodes (3): Container, Binding, InstanceService

### Community 49 - "Console Module"
Cohesion: 0.11
Nodes (16): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+8 more)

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
Cohesion: 0.22
Nodes (9): Build and test, Documentation, Javelin Framework, License, Maven coordinates, Quick start, Releasing, Requirements (+1 more)

### Community 54 - "io.javelin.core.Config"
Cohesion: 0.07
Nodes (10): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, ExceptionConfig (+2 more)

### Community 55 - "Application Flow"
Cohesion: 0.22
Nodes (9): Application Flow, Command dispatch, Design guarantees, HTTP request, Middleware, Read next, Routing, Shutdown (+1 more)

### Community 56 - ".status"
Cohesion: 0.10
Nodes (8): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest, IdempotencyMiddlewareTest

### Community 57 - "Route"
Cohesion: 0.06
Nodes (22): make:middleware — Generate middleware, Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE (+14 more)

### Community 58 - "Override"
Cohesion: 0.09
Nodes (4): QueryBuilder, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.07
Nodes (30): Adding to the hardcoded provider list, Config-List Provider Loading, Integrating with Starter, Provider registration order, Registration order matters, Cache, Cache Module, CacheServiceProvider (+22 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (11): IdempotencyMiddleware, IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry (+3 more)

### Community 61 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 62 - "JobQueue"
Cohesion: 0.05
Nodes (21): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`) (+13 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.22
Nodes (8): Agent Notes, Architecture Intent, Commands, Docs and Generators, Next Useful Work, Releases, Stack, Tests

### Community 66 - ".write"
Cohesion: 0.11
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 71 - "Deployment Module"
Cohesion: 0.15
Nodes (12): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+4 more)

### Community 73 - "MultipartData"
Cohesion: 0.07
Nodes (6): MultipartData, PartDisposition, UploadedFile, RequestMultipartTest, File, Security

### Community 74 - "caddy"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, caddy

### Community 75 - "package.json"
Cohesion: 0.11
Nodes (19): devDependencies, alpinejs@^3.13.0, esbuild@^0.24.0, tailwindcss@^4.0.0, @tailwindcss/cli@^4.0.0, name, private, scripts (+11 more)

### Community 76 - "with"
Cohesion: 0.05
Nodes (44): GH_REPO, GH_TOKEN, GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, version, jobs (+36 more)

### Community 77 - "Override"
Cohesion: 0.10
Nodes (5): DatabaseIdempotencyStore, DatabaseIdempotencyStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 78 - "DatabaseQueue"
Cohesion: 0.12
Nodes (6): Database, QueryBuilder, TransactionCallback, DatabaseQueue, DatabaseQueueTest, DatabaseSchedulerLock

### Community 81 - "Module Authoring"
Cohesion: 0.05
Nodes (41): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+33 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - ".pruneDeletesOnlyOldPublishedRows"
Cohesion: 0.10
Nodes (7): Outbox, OutboxRelay, OutboxTest, FakeDatabase, FakeQueryBuilder, MutableClock, OrderPlaced

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.12
Nodes (8): ModelTest, CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder, Status, DRAFT, PUBLISHED

### Community 89 - ".run"
Cohesion: 0.18
Nodes (3): MakeMigrationCommand, FileGenerator, TemplateEngine

### Community 90 - "Quick Start"
Cohesion: 0.33
Nodes (6): 1. Install the CLI, 2. Create and run an app, 3. Add a route, 4. Choose a template, Next steps, Quick Start

### Community 91 - "build-docs-site.py"
Cohesion: 0.10
Nodes (17): blurb_of(), build_site(), collect_pages(), convert_links(), convert_page(), crumb(), finalize(), main() (+9 more)

### Community 92 - "com.fasterxml.jackson.databind.ObjectMapper"
Cohesion: 0.09
Nodes (11): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, DefaultJsonMapper, JsonMapper (+3 more)

### Community 94 - ".keys"
Cohesion: 0.40
Nodes (3): Config interface methods, Environment expression resolution, YamlConfig

### Community 96 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

### Community 97 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.12
Nodes (7): UserRegisteredEvent, DefaultEventDispatcher, EventDispatcher, EventListener, Events, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.24
Nodes (3): ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.17
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (18): BackendController, web, Transactional outbox, 1. Configure, CaffeineCacheServiceProvider, ValkeyCacheServiceProviderTest, JdbcDatabaseServiceProvider, OutboxServiceProvider (+10 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - ".handle"
Cohesion: 0.13
Nodes (9): Bearer authentication and authorization, Middleware, JWT adapter, Revocable API tokens, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest (+1 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (29): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+21 more)

### Community 122 - "with"
Cohesion: 0.05
Nodes (49): GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, jobs, native, release, templates (+41 more)

### Community 124 - "Database CRUD, step by step"
Cohesion: 0.14
Nodes (14): Model, Model instance methods, Model overridable methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller (+6 more)

### Community 126 - ".output"
Cohesion: 0.06
Nodes (3): JavelinCli, ModuleManager, ConsoleOutput

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 130 - "Installation Guide"
Cohesion: 0.17
Nodes (12): 1. Requirements, 2. Install the `javelin` CLI, 3. Framework dependencies, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+4 more)

### Community 132 - "db"
Cohesion: 0.25
Nodes (8): environment, image, restart, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER, db

### Community 133 - "SupportUtilitiesTest"
Cohesion: 0.18
Nodes (4): Page, SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 135 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - "InMemoryQueue"
Cohesion: 0.12
Nodes (12): make:job — Generate a queued job, Developer API, Errors, Events Module, Queued listeners, Service provider, RetryPolicy, QueuedEvent (+4 more)

### Community 139 - "Tracer"
Cohesion: 0.11
Nodes (8): Endpoints, Health checks, Metrics, Observability Module, Tracing, Observability, OpenTelemetryTracer, Tracer

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "ConsoleKernel"
Cohesion: 0.08
Nodes (13): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry (+5 more)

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

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (6): Schedules, Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 149 - "Docker Tutorial"
Cohesion: 0.13
Nodes (15): 1. Create the application, 2. Start the stack, 3. Configure local values, 4. Rebuild and inspect, 5. Add a reverse proxy, 6. Run without Docker, App exits while services are starting, Database password changed after the first run (+7 more)

### Community 150 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.17
Nodes (3): HttpThroughputRegressionTest, PerformanceReport, Measurement

### Community 151 - "AppProfile"
Cohesion: 0.16
Nodes (8): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD, ChannelInitializer<SocketChannel>

### Community 152 - "CapturingQueue"
Cohesion: 0.23
Nodes (3): QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 154 - "TaskDefinition"
Cohesion: 0.20
Nodes (6): Scheduler, SchedulerConfig, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 156 - ".Handle"
Cohesion: 0.15
Nodes (4): Http, HttpResilienceTest, Fixture, Handler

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
Cohesion: 0.08
Nodes (8): MakeViewCommand, NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 171 - "DatabaseApiTokenStore"
Cohesion: 0.09
Nodes (6): DatabaseApiTokenStore, Parsed, DatabaseApiTokenStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (9): HttpAdapterConfig, CliOutputTest, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, HttpTimeoutConfig, HttpTimeoutConfigTest, RateLimitMiddlewareTest (+1 more)

### Community 174 - "DefaultValidator"
Cohesion: 0.20
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - "Request"
Cohesion: 0.09
Nodes (10): UserController, Key Design Decisions, File Uploads, Request, UploadedFile, ExceptionHandler, HttpKernel, Request (+2 more)

### Community 178 - "MailManager"
Cohesion: 0.26
Nodes (3): MailManager, MailTransport, Mail

### Community 179 - "ValkeyCache"
Cohesion: 0.10
Nodes (5): Cache, Cache, ValkeyCache, ValkeyCacheTest, Cache

### Community 180 - "CircuitBreaker"
Cohesion: 0.13
Nodes (7): CircuitBreaker, State, CLOSED, HALF_OPEN, OPEN, CircuitBreakerTest, MutableClock

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.18
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - ".selectsTheSameConstructorWhenSeveralHaveTheSameArity"
Cohesion: 0.40
Nodes (3): Alpha, Ambiguous, Zeta

### Community 186 - ".handle"
Cohesion: 0.15
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - ".handle"
Cohesion: 0.12
Nodes (4): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, CorsConfig, CorsMiddleware

### Community 191 - "ProductionValidator"
Cohesion: 0.25
Nodes (3): deploy:validate — Check production configuration, Production validation, ProductionValidator

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 194 - "io.javelin.core.TransactionCallback"
Cohesion: 0.12
Nodes (4): TransactionCallback, MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 200 - ".ignoresKotlinDefaultArgumentMarkerOverloads"
Cohesion: 0.24
Nodes (8): Gotchas (verified, do not re-learn the hard way), 5. Container auto-wiring and default arguments, ContainerTest, DefaultConstructorMarker, Dependency, Failing, KotlinLike, Service

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 203 - "SqlTimer"
Cohesion: 0.26
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 204 - "Using Kotlin in your app"
Cohesion: 0.25
Nodes (8): 1. Requirements, 2. Add Kotlin to a generated app, 3. Routes and middleware are just lambdas, 4. Providers are plain classes, 6. Nullability, 7. Test it, Not yet supported, Using Kotlin in your app

### Community 205 - "Storage Module"
Cohesion: 0.22
Nodes (6): Configuration, Developer API, File recorder, Service provider, Startup logging, Storage Module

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

### Community 214 - "Cache Valkey Module"
Cohesion: 0.24
Nodes (7): Cache Valkey Module, Notes, ValkeyCache, ValkeyCacheServiceProvider, Javelin Docs, Module Index, Reading Order

### Community 215 - "io.javelin.core.Env"
Cohesion: 0.20
Nodes (4): EnvSecretProvider, YamlConfig, TypeReference<>, TypeReference<>

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 225 - "JdbcDatabaseServiceProvider"
Cohesion: 0.17
Nodes (4): DatabaseManager, JdbcDatabaseServiceProviderTest, DbPoolStats, PoolStats

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "Mail Module"
Cohesion: 0.15
Nodes (8): Address validation, Configuration, Developer API, Logging, Mail Module, Queued delivery and failures, Test transport, MailSubmissionLogger

### Community 231 - "Session"
Cohesion: 0.05
Nodes (12): Cookies and sessions, Cookie-backed sessions, Cookie, Session, SessionStore, CookieAndSessionContractTest, StubSession, InMemorySessionStore (+4 more)

### Community 233 - ".instance"
Cohesion: 0.15
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 234 - "Application"
Cohesion: 0.05
Nodes (9): JavelinConsole, ServeCommand, JavelinConsole, RouteListCommand, ServeCommand, Application, JavelinStarterServiceProviderTest, TestConfig (+1 more)

### Community 235 - "inputs"
Cohesion: 0.20
Nodes (10): description, required, type, confirm, version, workflow_dispatch, description, required (+2 more)

### Community 243 - "VersionCommand"
Cohesion: 0.17
Nodes (3): UpdateCommand, VersionCommand, Provider

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.07
Nodes (6): QueueExampleController, StorageExampleController, InvoiceJob, SendEmailJob, FileErrorPageResolver, SecureHeadersMiddleware

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Mail Module"
Cohesion: 0.29
Nodes (5): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 250 - "PebbleViewExtensions"
Cohesion: 0.05
Nodes (22): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, View, ViewRenderer, Automatic escaping, Layouts, includes and components, Options and caching (+14 more)

### Community 251 - "DownloadPolicy"
Cohesion: 0.14
Nodes (10): Safety, 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching, Notes (+2 more)

### Community 252 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 253 - "with"
Cohesion: 0.22
Nodes (9): with, cache, distribution, gpg-passphrase, gpg-private-key, java-version, server-id, server-password (+1 more)

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "SmtpTransport.java"
Cohesion: 0.11
Nodes (4): MailMessage, SmtpConfig, SmtpTransport, Authenticator

### Community 257 - "maven-release.yml"
Cohesion: 0.25
Nodes (7): concurrency, cancel-in-progress, group, name, on, permissions, contents

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 260 - "CommandContext"
Cohesion: 0.06
Nodes (15): AbstractCommand, CliException, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand (+7 more)

### Community 261 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 264 - "Build a secure web app and API"
Cohesion: 0.29
Nodes (7): 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, Build a secure web app and API, Where to go next

### Community 267 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 268 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 269 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 270 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, INPUT_CONFIRM, INPUT_MODULES, INPUT_VERSION, MAVEN_GPG_PASSPHRASE, env

### Community 271 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, TrustedProxyResolver, EtagStats

### Community 272 - "Distributing providers"
Cohesion: 0.25
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 275 - ".load"
Cohesion: 0.22
Nodes (4): DotenvEnv, Entry, DotenvEnvTest, YamlConfigTest

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database JDBC Module"
Cohesion: 0.17
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 281 - "io.javelin.core.ServiceProvider"
Cohesion: 0.06
Nodes (30): Bearer authentication, CORS, CSRF, HSTS and CSP, PasswordHasher, RequestSizeLimitMiddleware, SecureHeadersMiddleware, Security Module (+22 more)

### Community 286 - "steps"
Cohesion: 0.33
Nodes (6): steps, if, name, run, shell, uses

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 289 - ".resolve"
Cohesion: 0.13
Nodes (4): SecurityExampleController, JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 290 - "Exception Module"
Cohesion: 0.33
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 292 - "include_dependencies"
Cohesion: 0.40
Nodes (5): default, description, required, type, include_dependencies

### Community 296 - "Next"
Cohesion: 0.07
Nodes (9): Next, RequiresAuthenticationMiddleware, RequiresPermissionMiddleware, SecurityResponses, RequestAttributesTest, AuthorizationMiddlewareTest, CsrfMiddleware, CorsAndCsrfTest (+1 more)

### Community 298 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 299 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 300 - "modules"
Cohesion: 0.50
Nodes (4): modules, description, required, type

### Community 301 - "publish"
Cohesion: 0.50
Nodes (4): jobs, publish, environment, runs-on

### Community 303 - ".handle"
Cohesion: 0.11
Nodes (8): RateLimitMiddleware, RateLimitStore, MemoryRateLimitStore, Bucket, RateLimitMiddleware, RateLimitStore, MemoryRateLimitStoreTest, MutableClock

### Community 305 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 308 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 310 - "Core Module"
Cohesion: 0.05
Nodes (33): Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache), Implementing a Core Interface, Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler (+25 more)

### Community 312 - ".handle"
Cohesion: 0.21
Nodes (3): ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest

### Community 313 - "Docker Compose"
Cohesion: 0.17
Nodes (10): AppServiceProvider, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration (+2 more)

### Community 321 - "Config Module"
Cohesion: 0.22
Nodes (6): Config Module, ConfigServiceProvider, DotenvEnv, Notes, Secret providers, ConfigServiceProvider

### Community 326 - "Production deployment"
Cohesion: 0.29
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 328 - "Scheduler Module"
Cohesion: 0.17
Nodes (9): Application, Container, Container, Worker, Configuration, Dispatching to queues, Reliability, Scheduler Module (+1 more)

## Knowledge Gaps
- **24 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1359 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **134 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Database` connect `Model` to `Override`, `JdbcDatabase`, `linkedhashmap`, `Database JDBC Module`, `Override`, `MigrationRunner`, `Javelin`, `Scheduling and events`, `DatabaseApiTokenStore`, `map`, `.handle`, `Core Module`, `Override`, `Javelin.java`, `io.javelin.core.TransactionCallback`, `optional`, `.ignoresKotlinDefaultArgumentMarkerOverloads`, `Scheduler Module`, `DatabaseQueue`, `list`, `QueryBuilder`, `io.javelin.core.Application`, `.handle`, `Database CRUD, step by step`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.08788159111933395 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `Application` to `ServiceProvider`, `CommandContext`, `ConsoleKernel`, `AppProfile`, `io.javelin.core.ServiceProvider`, `.application`, `.register`, `Container`, `Core Module`, `io.javelin.core.Config`, `Javelin.java`, `Config Module`, `optional`, `Scheduler Module`, `list`, `ApplicationTest`, `.instance`, `io.javelin.core.Application`, `Json.java`, `.output`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.12096774193548387 - nodes in this community are weakly interconnected._
- **Why does `Response` connect `Response` to `.text`, `StaticAssetResolver`, `JdkHttpServer.java`, `UndertowHttpServer.java`, `NettyHttpServerIntegrationTest.java`, `Next`, `map`, `NettyHttpServer.java`, `Request`, `.status`, `Route`, `.handle`, `optional`, `list`, `NettyHttpServer`, `Session`, `Json.java`, `.handle`, `io.javelin.core.Request`, `PebbleViewExtensions`, `LimitedInputStream`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `McpServer` be split into smaller, more focused modules?**
  _Cohesion score 0.09797979797979799 - nodes in this community are weakly interconnected._