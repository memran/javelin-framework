# Graph Report - javelin-framework  (2026-12-13)

## Corpus Check
- 581 files · ~159,331 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 6085 nodes · 15403 edges · 344 communities (208 shown, 136 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2193 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `468790f8`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- StorageManager
- Override
- McpServer
- AdultAgeRule
- io.github.memran:javelin-starter
- Collection
- Response
- JdbcDatabase.java
- StaticAssetResolver
- .from
- io.javelin.cli.CommandContext
- .ok
- Override
- Model
- RetryPolicy
- CLI Reference
- MemoryApiTokenStore
- MigrationRunner
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- objects
- Validation
- .handle
- Schedule.java
- JdkHttpServer.java
- MailComposer
- JdkHttpServerIntegrationTest
- .send
- Support Module
- DefaultValidator
- .Collection
- Input
- app.yaml
- StorageServiceProvider
- Container
- Console Module
- PasswordHashStrategy
- docker-app.yaml
- with
- Javelin Framework
- io.javelin.core.Config
- Application Flow
- .text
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
- XFileDisk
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
- Override
- CommandContext
- Quick Start
- build-docs-site.py
- ServiceProvider
- .stringify
- Session
- Env
- CapturingQueue
- linkedhashmap
- NettyHttpServer
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- JdbcQueryBuilder
- Config
- JsonLogEncoder
- ApplicationTest
- io.javelin.core.Application
- install.sh script
- install.ps1
- ScheduledTask
- Authenticated
- Slf4jLogger
- steps
- Config
- with
- NatsQueue.java
- Database CRUD, step by step
- JdkHttpServer.java
- .output
- CaffeineCache
- Num
- OpenTelemetryTracerTest.java
- Installation Guide
- .metricsResponse
- db
- SupportUtilitiesTest
- dev.mjs
- InMemoryFileRecorder
- depends_on
- healthcheck
- .of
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
- io.javelin.core.queue.Job
- TestConfig
- TaskDefinition
- Handle
- .Handle
- RabbitMqQueue
- .handle
- primary
- worker
- build.sh script
- log
- database
- DatabaseApiTokenStore
- server
- ProjectLauncher
- MapConfig
- CliException.java
- io.javelin.core.QueryBuilder
- private
- org.junit.jupiter.api.Test
- DefaultValidator
- queue
- .queue
- .manager
- MailManager
- Full Worked Example
- CircuitBreaker
- primary
- log
- Logger
- ContainerTest
- Date
- .handle
- DeployServiceCommand.java
- tutorials/README.md
- .increment
- Retry
- database
- Obj
- io.javelin.core.TransactionCallback
- Override
- session
- Arr
- NettyHttpServerIntegrationTest
- .ignoresKotlinDefaultArgumentMarkerOverloads
- security
- Production Performance Tuning
- SqlTimer
- Using Kotlin in your app
- io.javelin.core.Request
- security
- Disk
- cache
- aggregate-performance.py
- cors
- cache
- Cache Valkey Module
- YamlConfig
- scheduler
- MetricsRegistry
- scheduler
- CronExpression
- Docker Compose
- BackendController
- .tryLock
- .register
- JdbcDatabaseServiceProvider
- MakeJobCommand.java
- otel-collector
- .handle
- MailSubmissionLogger
- RecordingLogger
- MakeMiddlewareCommand.java
- MailMessage
- MakeMigrationCommand.java
- .load
- inputs
- MigrateCommand
- AdultAgeRule
- TestConfig
- Binding Strategies
- com.fasterxml.jackson.databind.ObjectMapper
- Config
- ModuleManager
- .lookup
- errors
- PrometheusText
- Mail Module
- mail
- mail
- PebbleViewExtensions
- Storage Module
- AI Commands
- with
- Collection
- observability
- SmtpTransport.java
- maven-release.yml
- session
- DockerCommand
- NoopLogger
- Deployment
- provider
- Build a secure web app and API
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- env
- Operator
- Distributing providers
- TestMailTransport
- .load
- server
- Database JDBC Module
- LimitedInputStream
- need_command
- Database Queue Module
- io.javelin.core.ServiceProvider
- InMemorySchedulerLock
- Application
- Config
- steps
- Queue NATS Module
- .resolve
- Exception Module
- io.javelin.core.Env
- include_dependencies
- Validation Module
- duration
- .body
- DbIdentifiers
- Database
- migrate — Run pending migrations
- modules
- publish
- JdbcDatabaseServiceProvider
- .handle
- Testing your app
- HTTP Netty Module
- HTTP Undertow Module
- Config
- HttpServerAdapter
- InMemoryCache
- .handle
- Status
- QueryBuilder
- .composerViewAndQueueDispatch
- .bindsNatsQueueOnlyWhenSelected
- serve — Production server
- DatabaseExecutionHistory
- .select
- make:controller — Generate a controller
- Config Module
- Security
- Reliable background jobs
- make:migration — Generate a migration
- UpdateCommand
- Production deployment
- new — Create a workspace
- Core Module
- HTTP Common Module
- Input
- NoopTracer
- .shutdown
- Agent Guide
- .read
- Javelin Docs
- Ai

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 69 edges
5. `Router` - 56 edges
6. `CommandContext` - 54 edges
7. `Database` - 52 edges
8. `ServiceProvider` - 52 edges
9. `Input` - 47 edges
10. `Handle` - 46 edges

## Surprising Connections (you probably didn't know these)
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java
- `ConsoleServiceProvider` --references--> `ConsoleServiceProvider`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/console/ConsoleServiceProvider.java
- `Trusted proxy configuration` --references--> `JdkHttpServiceProvider`  [INFERRED]
  docs/deployment.md → modules/javelin-http-jdk/src/main/java/io/javelin/http/jdk/JdkHttpServiceProvider.java
- `LoggingConfig` --references--> `Slf4jLogServiceProvider`  [INFERRED]
  docs/modules/log-slf4j.md → modules/javelin-log-slf4j/src/main/java/io/javelin/log/slf4j/Slf4jLogServiceProvider.java
- `5. Register a domain tool` --references--> `McpServiceProvider`  [INFERRED]
  docs/tutorials/ai-integration.md → modules/javelin-mcp/src/main/java/io/javelin/mcp/McpServiceProvider.java

## Import Cycles
- None detected.

## Communities (344 total, 136 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.15
Nodes (8): ProviderSorter, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider, ThirdProvider

### Community 2 - "StorageManager"
Cohesion: 0.16
Nodes (3): DownloadPolicy, StorageManager, Storage

### Community 4 - "Override"
Cohesion: 0.15
Nodes (4): Config, Env, RecordingDatabase, RecordingQueryBuilder

### Community 5 - "McpServer"
Cohesion: 0.10
Nodes (15): Client setup, MCP Module, McpServer, McpServiceProvider, Notes, 1. Let an agent work in your app, 2. Use the CLI AI helpers, 3. Call a model from Java (+7 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.16
Nodes (36): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+28 more)

### Community 12 - "Response"
Cohesion: 0.04
Nodes (26): HomeController, UserController, Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph (+18 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.21
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.18
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "io.javelin.cli.CommandContext"
Cohesion: 0.04
Nodes (14): BenchCommand, ConfigCacheCommand, DeployNativeConfigCommand, DeployValidateCommand, DevCommand, DoctorCommand, LogsCommand, MakeViewCommand (+6 more)

### Community 21 - ".ok"
Cohesion: 0.10
Nodes (5): HtmlResponse, JsonResponse, ValidationErrors, ValidationErrorsTest, ViewTest

### Community 22 - "Override"
Cohesion: 0.15
Nodes (4): DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.08
Nodes (9): Model overridable methods, IdempotencyMiddleware, IdempotencyStore, Database, Model, ModelTest, RecordingDatabase, SampleHydratedUser (+1 more)

### Community 25 - "RetryPolicy"
Cohesion: 0.12
Nodes (11): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), Queue Module, Reliability, Job (+3 more)

### Community 26 - "CLI Reference"
Cohesion: 0.06
Nodes (34): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata, deploy:service — Generate a systemd unit (+26 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - "MigrationRunner"
Cohesion: 0.10
Nodes (10): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, TransactionCallback, MigrationDialect, MigrationRunner, MigrationFile (+2 more)

### Community 30 - "ProviderRegistry"
Cohesion: 0.05
Nodes (16): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, ProviderInstallCommand, JavelinVersion (+8 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.08
Nodes (9): Example, Javelin Support, Public API, Csv, File, Image, Dimensions, Handle (+1 more)

### Community 34 - ".handle"
Cohesion: 0.15
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 40 - "Support Module"
Cohesion: 0.09
Nodes (23): Ad-hoc rules, Arr, Csv, Date, File, Fluent Image.Handle, Getting errors without exception, Html (+15 more)

### Community 42 - ".Collection"
Cohesion: 0.11
Nodes (3): Page, Group, Keyed

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.19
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
Cohesion: 0.08
Nodes (8): Config, Env, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, HttpAdapterConfig, JacksonJsonConfig

### Community 55 - "Application Flow"
Cohesion: 0.22
Nodes (9): Application Flow, Command dispatch, Design guarantees, HTTP request, Middleware, Read next, Routing, Shutdown (+1 more)

### Community 56 - ".text"
Cohesion: 0.09
Nodes (13): Router, ResolvedRoute, HttpKernelTest, RouterTest, BearerAuthMiddlewareTest, CorePerformanceRegressionTest, DeepService, FactoryService (+5 more)

### Community 57 - "Route"
Cohesion: 0.08
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.19
Nodes (3): MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.07
Nodes (26): Main, System property overrides, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, Default Service Providers, HTTP driver selection (+18 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.19
Nodes (5): MemoryIdempotencyStore, Entry, Stored, MemoryIdempotencyStoreTest, MutableClock

### Community 61 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 62 - "JobQueue"
Cohesion: 0.07
Nodes (12): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`) (+4 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.22
Nodes (8): Agent Notes, Architecture Intent, Commands, Docs and Generators, Next Useful Work, Releases, Stack, Tests

### Community 66 - ".write"
Cohesion: 0.11
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 67 - "ValidationRule"
Cohesion: 0.20
Nodes (3): ValidationRuleRegistry, ValidationRule, ValidationRuleRegistry

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 72 - "ValidationRule"
Cohesion: 0.15
Nodes (3): AbstractWorkspaceRule, WorkspaceAgeRule, ValidationRule

### Community 73 - "MultipartData"
Cohesion: 0.08
Nodes (5): Key Design Decisions, MultipartData, PartDisposition, UploadedFile, RequestMultipartTest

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
Cohesion: 0.15
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 81 - "Module Authoring"
Cohesion: 0.07
Nodes (30): Adding Tests, Adding the module to the parent POM, Checklist for new modules, Config-Driven Modules, Config-List Provider Loading, Creating a New Interface, Creating your own facade, Example: Request timing middleware (+22 more)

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

### Community 88 - "Override"
Cohesion: 0.17
Nodes (3): CastedArticle, EditableUser, RecordingQueryBuilder

### Community 89 - "CommandContext"
Cohesion: 0.05
Nodes (20): AbstractCommand, CliException, CommandContext, AiChatCommand, AiExplainCommand, AiGenerateModuleCommand, AiInstallCommand, BuildCommand (+12 more)

### Community 90 - "Quick Start"
Cohesion: 0.33
Nodes (6): 1. Install the CLI, 2. Create and run an app, 3. Add a route, 4. Choose a template, Next steps, Quick Start

### Community 91 - "build-docs-site.py"
Cohesion: 0.09
Nodes (18): blurb_of(), build_site(), collect_pages(), convert_links(), convert_page(), crumb(), finalize(), main() (+10 more)

### Community 92 - "ServiceProvider"
Cohesion: 0.17
Nodes (5): ServiceProvider, ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder

### Community 94 - "Session"
Cohesion: 0.06
Nodes (10): Cookie, Session, SessionStore, CookieAndSessionContractTest, StubSession, InMemorySessionStore, MemorySession, SessionConfig (+2 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.07
Nodes (21): UserRegisteredEvent, Developer API, Errors, Events Module, Queued listeners, Service provider, Transactional outbox, 1. Configure (+13 more)

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.21
Nodes (3): DemoScheduleJob, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.20
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 107 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (12): web, Developer API, OutboxServiceProvider, JacksonJsonServiceProvider, MailServiceProvider, McpServiceProvider, McpServiceProviderTest, DbPoolStats (+4 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - "Authenticated"
Cohesion: 0.19
Nodes (6): JWT adapter, Revocable API tokens, Authenticated, BearerAuthMiddleware, BearerTokenResolver, AuthorizationMiddlewareTest

### Community 118 - "steps"
Cohesion: 0.07
Nodes (29): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+21 more)

### Community 122 - "with"
Cohesion: 0.05
Nodes (49): GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, jobs, native, release, templates (+41 more)

### Community 124 - "Database CRUD, step by step"
Cohesion: 0.15
Nodes (13): Model, Model instance methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller, 5. Register the routes (+5 more)

### Community 125 - "JdkHttpServer.java"
Cohesion: 0.16
Nodes (3): ExceptionConfig, NettyHttpServer, UndertowHttpServer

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
Cohesion: 0.12
Nodes (5): Html, Page, SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - ".of"
Cohesion: 0.19
Nodes (5): make:job — Generate a queued job, JobHandlerRegistry, Registration, QueueWorkerTest, InMemoryQueue

### Community 139 - "Tracer"
Cohesion: 0.11
Nodes (8): Endpoints, Health checks, Metrics, Observability Module, Tracing, Observability, OpenTelemetryTracer, Tracer

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "ConsoleKernel"
Cohesion: 0.12
Nodes (10): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry (+2 more)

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

### Community 147 - "GraalvmConfigGenerator"
Cohesion: 0.12
Nodes (6): deploy:validate — Check production configuration, Production validation, GraalvmConfigGenerator, ProductionValidator, DeploymentTest, TestConfig

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (6): Cron, Daily, Interval, Monthly, Weekly, ScheduleSpec

### Community 149 - "Docker Tutorial"
Cohesion: 0.13
Nodes (15): 1. Create the application, 2. Start the stack, 3. Configure local values, 4. Rebuild and inspect, 5. Add a reverse proxy, 6. Run without Docker, App exits while services are starting, Database password changed after the first run (+7 more)

### Community 150 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.08
Nodes (15): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+7 more)

### Community 151 - "AppProfile"
Cohesion: 0.22
Nodes (7): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD

### Community 152 - "io.javelin.core.queue.Job"
Cohesion: 0.17
Nodes (4): Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 154 - "TaskDefinition"
Cohesion: 0.13
Nodes (7): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest, SchedulerLock

### Community 156 - ".Handle"
Cohesion: 0.15
Nodes (4): Http, HttpResilienceTest, Fixture, Handler

### Community 157 - "RabbitMqQueue"
Cohesion: 0.16
Nodes (3): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest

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

### Community 164 - "DatabaseApiTokenStore"
Cohesion: 0.19
Nodes (3): DatabaseApiTokenStore, Parsed, DatabaseApiTokenStoreTest

### Community 166 - "server"
Cohesion: 0.22
Nodes (9): server, host, idle_timeout_seconds, port, request_timeout_seconds, static_after_routes, static_cache_immutable, static_cache_seconds (+1 more)

### Community 167 - "ProjectLauncher"
Cohesion: 0.23
Nodes (4): ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.10
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 171 - "io.javelin.core.QueryBuilder"
Cohesion: 0.17
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (9): CliOutputTest, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, RequestInputTest, JdbcQueryBuilderTest, HttpTimeoutConfig, HttpTimeoutConfigTest (+1 more)

### Community 174 - "DefaultValidator"
Cohesion: 0.29
Nodes (4): Relationship to `javelin-support`, DefaultValidator, Validator, DefaultValidatorTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".queue"
Cohesion: 0.29
Nodes (6): Address validation, Configuration, Developer API, Mail Module, Queued delivery and failures, Test transport

### Community 178 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 179 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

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
Cohesion: 0.20
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "ContainerTest"
Cohesion: 0.20
Nodes (8): ContainerTest, Alpha, Ambiguous, CircularA, CircularB, Failing, Service, Zeta

### Community 187 - ".handle"
Cohesion: 0.10
Nodes (5): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger, CorsConfig, CorsMiddleware

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 194 - "io.javelin.core.TransactionCallback"
Cohesion: 0.15
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 200 - ".ignoresKotlinDefaultArgumentMarkerOverloads"
Cohesion: 0.33
Nodes (5): Gotchas (verified, do not re-learn the hard way), 5. Container auto-wiring and default arguments, DefaultConstructorMarker, Dependency, KotlinLike

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 203 - "SqlTimer"
Cohesion: 0.24
Nodes (3): QueryTimingConfig, SqlTimer, LoggingTracer

### Community 204 - "Using Kotlin in your app"
Cohesion: 0.25
Nodes (8): 1. Requirements, 2. Add Kotlin to a generated app, 3. Routes and middleware are just lambdas, 4. Providers are plain classes, 6. Nullability, 7. Test it, Not yet supported, Using Kotlin in your app

### Community 205 - "io.javelin.core.Request"
Cohesion: 0.04
Nodes (10): QueueExampleController, SecurityExampleController, StorageExampleController, InvoiceJob, SendEmailJob, FileErrorPageResolver, JwtTokenIssuer, SecureHeadersMiddleware (+2 more)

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
Cohesion: 0.50
Nodes (4): Cache Valkey Module, Notes, ValkeyCache, ValkeyCacheServiceProvider

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 220 - "Docker Compose"
Cohesion: 0.08
Nodes (18): AppServiceProvider, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration (+10 more)

### Community 222 - "BackendController"
Cohesion: 0.29
Nodes (4): BackendController, Service provider, CaffeineCacheConfig, CaffeineCacheServiceProvider

### Community 225 - "JdbcDatabaseServiceProvider"
Cohesion: 0.16
Nodes (4): DatabaseManager, JdbcDatabaseServiceProvider, NoopLogger, JdbcDatabaseServiceProviderTest

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 228 - ".handle"
Cohesion: 0.08
Nodes (8): Cookies and sessions, 3. Browser login with CSRF, What happens on a bad CSRF token, RequestAttributesTest, CsrfMiddleware, StubSession, SessionAuthMiddlewareTest, StubSession

### Community 233 - "MakeMigrationCommand.java"
Cohesion: 0.09
Nodes (7): GenerateCommandSupport, MakeMigrationCommand, MakeModuleCommand, MakeProviderCommand, FileGenerator, Names, TemplateEngine

### Community 234 - ".load"
Cohesion: 0.15
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 235 - "inputs"
Cohesion: 0.20
Nodes (10): description, required, type, confirm, version, workflow_dispatch, description, required (+2 more)

### Community 239 - "Binding Strategies"
Cohesion: 0.40
Nodes (5): `bind(A, B)` — reusable factory, Binding Strategies, `factory(T, supplier)` — fresh instance from a supplier, `instance(T, object)` — pre-built singleton, `singleton(T, supplier)` — lazy singleton

### Community 241 - "com.fasterxml.jackson.databind.ObjectMapper"
Cohesion: 0.05
Nodes (15): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, ValkeyCache, ValkeyCacheTest (+7 more)

### Community 243 - "ModuleManager"
Cohesion: 0.08
Nodes (7): ModuleAddCommand, ModuleListCommand, ModuleRemoveCommand, ModuleUpdateCommand, ModuleCatalog, ModuleInfo, ModuleManager

### Community 244 - ".lookup"
Cohesion: 0.12
Nodes (8): DatabaseIdempotencyStore, IdempotencyMiddleware, IdempotencyStore, Lookup, Hit, InProgress, Miss, DatabaseIdempotencyStoreTest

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
Nodes (20): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, View, ViewRenderer, Automatic escaping, Layouts, includes and components, Options and caching (+12 more)

### Community 251 - "Storage Module"
Cohesion: 0.13
Nodes (14): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, 1. Disks and cache are configured explicitly, 2. Write and read files (+6 more)

### Community 252 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 253 - "with"
Cohesion: 0.22
Nodes (9): with, cache, distribution, gpg-passphrase, gpg-private-key, java-version, server-id, server-password (+1 more)

### Community 254 - "Collection"
Cohesion: 0.17
Nodes (12): Collection, Conditional chaining and debugging, Converting to Map, Creating collections, Flatten, Partition, Plucking and grouping, Querying (+4 more)

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "SmtpTransport.java"
Cohesion: 0.11
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 257 - "maven-release.yml"
Cohesion: 0.25
Nodes (7): concurrency, cancel-in-progress, group, name, on, permissions, contents

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 261 - "Deployment"
Cohesion: 0.22
Nodes (9): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Migration Strategy, Performance Benchmarks, Reverse Proxy, Trusted proxy configuration (+1 more)

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 264 - "Build a secure web app and API"
Cohesion: 0.17
Nodes (10): Notes, 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 6. CORS preflight, 7. Secrets, Build a secure web app and API, Where to go next (+2 more)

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

### Community 271 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 272 - "Distributing providers"
Cohesion: 0.33
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 275 - ".load"
Cohesion: 0.22
Nodes (4): DotenvEnv, Entry, DotenvEnvTest, YamlConfigTest

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database JDBC Module"
Cohesion: 0.22
Nodes (7): Database JDBC Module, Database operations, JdbcDatabase, Migration YAML format, MigrationRunner, Notes, QueryBuilder

### Community 280 - "Database Queue Module"
Cohesion: 0.50
Nodes (3): Behavior, Database Queue Module, Programmatic use

### Community 281 - "io.javelin.core.ServiceProvider"
Cohesion: 0.05
Nodes (38): Logging And Error Handling, TrustedProxyResolver, Service provider, Configuration, Bearer authentication, Cookie-backed sessions, CORS, CSRF (+30 more)

### Community 284 - "Application"
Cohesion: 0.04
Nodes (11): JavelinConsole, ServeCommand, JavelinConsole, RouteListCommand, ServeCommand, Application, JavelinStarterServiceProviderTest, TestConfig (+3 more)

### Community 286 - "steps"
Cohesion: 0.33
Nodes (6): steps, if, name, run, shell, uses

### Community 287 - "Queue NATS Module"
Cohesion: 0.50
Nodes (4): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module

### Community 290 - "Exception Module"
Cohesion: 0.33
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "io.javelin.core.Env"
Cohesion: 0.23
Nodes (3): EnvSecretProvider, TypeReference<>, TypeReference<>

### Community 292 - "include_dependencies"
Cohesion: 0.40
Nodes (5): default, description, required, type, include_dependencies

### Community 293 - "Validation Module"
Cohesion: 0.50
Nodes (3): Supported rules, Validation Module, Validator

### Community 296 - ".body"
Cohesion: 0.12
Nodes (8): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest, PebbleViewRendererTest

### Community 298 - "Database"
Cohesion: 0.67
Nodes (3): Database, QueryBuilder, TransactionCallback

### Community 299 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 300 - "modules"
Cohesion: 0.50
Nodes (4): modules, description, required, type

### Community 301 - "publish"
Cohesion: 0.50
Nodes (4): jobs, publish, environment, runs-on

### Community 302 - "JdbcDatabaseServiceProvider"
Cohesion: 0.67
Nodes (3): Connection configuration, JdbcDatabaseServiceProvider, Named connections and timing

### Community 303 - ".handle"
Cohesion: 0.11
Nodes (8): RateLimitMiddleware, RateLimitStore, MemoryRateLimitStore, Bucket, RateLimitMiddleware, RateLimitStore, MemoryRateLimitStoreTest, MutableClock

### Community 305 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 306 - "HTTP Netty Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 308 - "HTTP Undertow Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 310 - "HttpServerAdapter"
Cohesion: 0.11
Nodes (13): HttpServerAdapter, HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Configuration (+5 more)

### Community 312 - ".handle"
Cohesion: 0.21
Nodes (3): ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest

### Community 313 - "Status"
Cohesion: 0.67
Nodes (3): Status, DRAFT, PUBLISHED

### Community 315 - ".composerViewAndQueueDispatch"
Cohesion: 0.17
Nodes (3): AutomationExampleController, Attachment, MailTest

### Community 321 - "Config Module"
Cohesion: 0.15
Nodes (10): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, Secret providers, YamlConfig (+2 more)

### Community 323 - "Reliable background jobs"
Cohesion: 0.33
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 325 - "UpdateCommand"
Cohesion: 0.17
Nodes (3): UpdateCommand, VersionCommand, Provider

### Community 326 - "Production deployment"
Cohesion: 0.25
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 328 - "Core Module"
Cohesion: 0.14
Nodes (14): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel, HttpMethod (+6 more)

### Community 333 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 334 - "Input"
Cohesion: 0.40
Nodes (5): Creating input, Input, Reading values, Transformation, Validation

### Community 337 - ".shutdown"
Cohesion: 0.18
Nodes (9): Application, Container, Container, Worker, Configuration, Dispatching to queues, Reliability, Scheduler Module (+1 more)

### Community 342 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 344 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 347 - "Ai"
Cohesion: 0.40
Nodes (5): Ai, Conditional configuration, Non-streaming chat, Streaming chat, Unit tests

## Knowledge Gaps
- **24 isolated node(s):** `EQUAL`, `IN`, `IS_NOT_NULL`, `IS_NULL`, `API` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1374 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **136 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Database` connect `Model` to `Override`, `Response`, `JdbcDatabase.java`, `JdbcDatabase`, `Database JDBC Module`, `Override`, `Database Queue Module`, `MigrationRunner`, `objects`, `DatabaseApiTokenStore`, `duration`, `Database`, `map`, `JdbcDatabaseServiceProvider`, `.handle`, `Override`, `Javelin.java`, `.increment`, `.select`, `io.javelin.core.TransactionCallback`, `.ignoresKotlinDefaultArgumentMarkerOverloads`, `DatabaseQueue`, `.shutdown`, `DefaultEventDispatcher`, `Authenticated`, `Database CRUD, step by step`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **What connects `EQUAL`, `IN`, `IS_NOT_NULL` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.14532019704433496 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `Application` to `ServiceProvider`, `ConsoleKernel`, `AppProfile`, `io.javelin.core.ServiceProvider`, `map`, `Container`, `HttpServerAdapter`, `io.javelin.core.Config`, `Javelin.java`, `Config Module`, `path`, `io.javelin.core.Request`, `.shutdown`, `CommandContext`, `ServiceProvider`, `.register`, `.load`, `ApplicationTest`, `io.javelin.core.Application`, `.output`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `McpServer` be split into smaller, more focused modules?**
  _Cohesion score 0.09797979797979799 - nodes in this community are weakly interconnected._
- **Why does `Collection` connect `Collection` to `objects`, `.iterator`, `SupportUtilitiesTest`, `.compareOrThrow`, `.Collection`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `Collection` be split into smaller, more focused modules?**
  _Cohesion score 0.06923076923076923 - nodes in this community are weakly interconnected._