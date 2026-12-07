# Graph Report - javelin-framework  (2026-12-07)

## Corpus Check
- 536 files · ~140,752 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5472 nodes · 13585 edges · 339 communities (194 shown, 145 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1900 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1828f069`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- Disk
- Override
- MakeMigrationCommand.java
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- .status
- StaticAssetResolver
- .from
- locale
- AppProfile
- Middleware
- Model
- CLI Reference
- Date
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- Authenticated
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- ModuleManager
- Validation
- duration
- io.javelin.core.ServiceProvider
- MigrationRunner
- ApplicationTest
- JdkHttpServerIntegrationTest
- io.javelin.core.queue.Job
- Support Module
- .text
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
- InMemoryFileRecorder
- Route
- Override
- Javelin.java
- XFileDisk
- .middlewareServesHealthReadyAndMetrics
- InMemoryQueue
- pebble
- Agent Notes
- .write
- ValidationRule
- UndertowHttpServerIntegrationTest
- Validator
- .resolve
- Response
- ValidationRule
- jobs
- caddy
- package.json
- with
- Session
- DatabaseQueue
- Logger
- FileQueue
- Module Authoring
- nginx
- JsonResponse
- otel-collector-config.yml
- Str
- DefaultValidator
- environment
- QueryBuilder
- HealthRegistry
- Database JDBC Module
- build-docs-site.py
- JsonMapper
- .stringify
- YamlConfig
- Env
- MultipartData
- OpenTelemetryTracerTest.java
- NettyHttpServer
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- JdbcQueryBuilder
- Config
- JsonLogEncoder
- .handle
- io.javelin.core.Application
- install.sh script
- install.ps1
- ScheduledTask
- Handle
- Slf4jLogger
- steps
- Config
- with
- NatsQueue.java
- Provider Loader Module
- Override
- .output
- CaffeineCache
- QueryBuilder
- Tracer
- Installation Guide
- Cache Valkey Module
- db
- SupportUtilitiesTest
- dev.mjs
- .measure
- depends_on
- healthcheck
- .of
- TestConfig
- JdbcDatabase
- services
- ConsoleKernel
- app
- nats
- valkey
- Architecture
- PebbleViewExtensions
- ScheduleSpec
- CorePerformanceRegressionTest
- .handle
- MailComposer
- TestConfig
- Scheduler
- com.fasterxml.jackson.databind.ObjectMapper
- Cache
- RabbitMqQueue
- .handle
- primary
- worker
- build.sh script
- log
- database
- File
- server
- ProjectLauncher
- MapConfig
- CliException.java
- Cache
- private
- .run
- HtmlResponse
- queue
- .resolve
- .manager
- GraalvmConfigGenerator
- ValkeyCache
- RecordingLogger
- primary
- log
- Logger
- SmtpTransport.java
- .handle
- TestConfig
- UserRegisteredEvent.java
- Queue Adapters
- .of
- AppProfile
- database
- Obj
- CapturingQueue
- Override
- session
- Json.java
- Arr
- NettyHttpServerIntegrationTest
- Handle
- security
- WorkspaceAgeRule
- .header
- NoopLogger
- Mail Module
- security
- list
- cache
- aggregate-performance.py
- cors
- cache
- Cache Module
- DeveloperWorkflowTest
- scheduler
- .withAttribute
- scheduler
- CronExpression
- Config
- MetricsRegistry
- Storage Module
- SystemdUnit
- Security Module
- io.javelin.core.Database
- Database CRUD, step by step
- otel-collector
- ValidationRuleRegistry
- MailManager
- ProviderInstallCommand
- Cookie
- Docker Compose
- Application
- TestConfig
- MigrateCommand
- AdultAgeRule
- native
- steps
- tutorials/README.md
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Sending mail
- mail
- mail
- JavelinViewExtension
- JacksonJsonServiceProvider.java
- DbIdentifiers
- env
- .database
- observability
- MailMessage
- templates
- session
- on
- io.javelin.cli.CommandContext
- DockerCommand
- provider
- TestMailTransport
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- Http
- ProviderRegistryTest
- Distributing providers
- ProviderVersion
- Override
- server
- Database Queue Module
- CliOutputTest
- need_command
- StorageManager
- HttpServerAdapter
- InMemorySchedulerLock
- Files and caching
- DemoScheduleJob
- NoopLogger
- Agent Guide
- Request
- Application Flow
- ProviderListCommand
- Exception Module
- path
- .select
- SchedulerLock
- Javelin Docs
- PebbleViewRenderer
- Operator
- JavelinVersion
- StubSession
- .handle
- io.pebbletemplates.pebble.extension.Filter
- ProviderLoaderTest
- Status
- TracingProvider.java
- HttpServerAdapter
- ProxyAddressMatcher
- DatabaseExecutionHistory
- HTTP Common Module
- Config
- Javelin CLI
- .render
- AdultAgeRule
- Scheduling and events
- Core Module
- TestConfig
- HTTP Request Lifecycle
- Binding Strategies
- Testing your app
- ConfigCacheCommand
- DevCommand
- LogsCommand
- StoredFile
- Html
- Pattern Reference
- ServeCommand
- DefaultJsonMapper
- .composerViewAndQueueDispatch
- Database
- JdbcDatabaseServiceProvider
- JdbcDatabase

## God Nodes (most connected - your core abstractions)
1. `Response` - 84 edges
2. `Application` - 84 edges
3. `Request` - 83 edges
4. `Collection` - 63 edges
5. `CommandContext` - 54 edges
6. `Router` - 54 edges
7. `ServiceProvider` - 54 edges
8. `QueryBuilder` - 46 edges
9. `JobQueue` - 45 edges
10. `Config` - 44 edges

## Surprising Connections (you probably didn't know these)
- `4. Write the controller` --references--> `Database`  [INFERRED]
  docs/tutorials/database-crud.md → modules/javelin-core/src/main/java/io/javelin/core/Database.java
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

## Communities (339 total, 145 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.12
Nodes (9): ProviderSorter, ServiceProvider, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider (+1 more)

### Community 4 - "Override"
Cohesion: 0.14
Nodes (5): MigrationCommandTest, Config, Env, RecordingDatabase, RecordingQueryBuilder

### Community 5 - "MakeMigrationCommand.java"
Cohesion: 0.07
Nodes (10): GenerateCommandSupport, MakeJobCommand, MakeMiddlewareCommand, MakeMigrationCommand, MakeModuleCommand, MakeProviderCommand, MakeServiceCommand, FileGenerator (+2 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+26 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 13 - ".status"
Cohesion: 0.13
Nodes (7): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest

### Community 15 - "StaticAssetResolver"
Cohesion: 0.19
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.18
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "locale"
Cohesion: 0.07
Nodes (4): deploy:validate — Check production configuration, DeployValidateCommand, DoctorCommand, ProductionValidator

### Community 21 - "AppProfile"
Cohesion: 0.11
Nodes (9): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD, ProfileWiringTest (+1 more)

### Community 22 - "Middleware"
Cohesion: 0.11
Nodes (11): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Module Dependency Graph, make:middleware — Generate middleware, Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache) (+3 more)

### Community 24 - "Model"
Cohesion: 0.09
Nodes (6): Model overridable methods, Database, Model, ModelTest, SampleHydratedUser, SampleUser

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (49): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files (+41 more)

### Community 29 - "Authenticated"
Cohesion: 0.20
Nodes (5): JWT adapter, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - "ModuleManager"
Cohesion: 0.11
Nodes (4): ModuleUpdateCommand, ModuleCatalog, ModuleInfo, ModuleManager

### Community 34 - "duration"
Cohesion: 0.06
Nodes (4): HttpTimeoutConfig, JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.07
Nodes (22): Secret providers, CORS, CSRF, CaffeineCacheServiceProvider, ValkeyCacheServiceProvider, SecretsServiceProvider, DevProfileMiddleware, ExceptionHandlerServiceProvider (+14 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.16
Nodes (5): MigrationRunner, MigrationRunner, MigrationFile, MigrationRecord, TypeReference<>

### Community 37 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 39 - "io.javelin.core.queue.Job"
Cohesion: 0.15
Nodes (4): Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - ".text"
Cohesion: 0.15
Nodes (4): Router, ResolvedRoute, HttpKernelTest, RouterTest

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 45 - "list"
Cohesion: 0.06
Nodes (4): NativeImageConfigTest, RequestInputTest, HttpTimeoutConfigTest, PrometheusTextTest

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.08
Nodes (18): Why startup is fast, Application, Container, Container, Worker, Reliability, Container, Binding (+10 more)

### Community 49 - "Console Module"
Cohesion: 0.10
Nodes (17): AbstractCommand, CLI Commands, CliException, Command, CommandContext, CommandRegistry, Console Module, ConsoleKernel (cli package) (+9 more)

### Community 50 - "PasswordHashStrategy"
Cohesion: 0.07
Nodes (7): Password hashing, BcryptStrategy, PasswordHasher, PasswordHashStrategy, Pbdkdf2Strategy, PasswordHashStrategyTest, Security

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
Cohesion: 0.07
Nodes (11): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, ExceptionConfig (+3 more)

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 57 - "Route"
Cohesion: 0.09
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.20
Nodes (3): MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.05
Nodes (34): Main, Layer 4 — Aggregator, System property overrides, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, Behavior (+26 more)

### Community 61 - ".middlewareServesHealthReadyAndMetrics"
Cohesion: 0.29
Nodes (3): ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest

### Community 62 - "InMemoryQueue"
Cohesion: 0.07
Nodes (15): make:job — Generate a queued job, Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`) (+7 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 71 - "Response"
Cohesion: 0.06
Nodes (7): HomeController, Next, RedirectResponse, Response, LimitedInputStream, SecurityResponses, RequestSizeLimitMiddleware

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
Cohesion: 0.09
Nodes (7): Session, SessionStore, InMemorySessionStore, MemorySession, SessionConfig, SessionMiddleware, SessionMiddlewareTest

### Community 81 - "Module Authoring"
Cohesion: 0.05
Nodes (36): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+28 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - "JsonResponse"
Cohesion: 0.12
Nodes (4): DefaultExceptionHandler, JsonResponse, ValidationErrors, ValidationErrorsTest

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.11
Nodes (18): verbosity, exporters, debug, endpoint, endpoint, protocols, traces, processors (+10 more)

### Community 86 - "DefaultValidator"
Cohesion: 0.06
Nodes (23): Notes, Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, 1. Enable the providers, 2. Build and start the demo (+15 more)

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.16
Nodes (4): CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder

### Community 89 - "HealthRegistry"
Cohesion: 0.21
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 90 - "Database JDBC Module"
Cohesion: 0.50
Nodes (4): Database JDBC Module, Migration YAML format, MigrationRunner, Notes

### Community 91 - "build-docs-site.py"
Cohesion: 0.18
Nodes (12): blurb_of(), collect_pages(), convert_links(), convert_page(), crumb(), main(), order_key(), render_page() (+4 more)

### Community 92 - "JsonMapper"
Cohesion: 0.22
Nodes (7): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, JsonMapper

### Community 94 - "YamlConfig"
Cohesion: 0.05
Nodes (29): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, YamlConfig, 10. Full stack with Docker (optional) (+21 more)

### Community 96 - "MultipartData"
Cohesion: 0.17
Nodes (3): Key Design Decisions, MultipartData, PartDisposition

### Community 98 - "NettyHttpServer"
Cohesion: 0.28
Nodes (3): NettyHttpServer, RequestHandler, ChannelInitializer<SocketChannel>

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.10
Nodes (12): Developer API, Errors, Events Module, Queued listeners, Service provider, DefaultEventDispatcher, EventDispatcher, EventListener (+4 more)

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.27
Nodes (3): ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.17
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 107 - ".handle"
Cohesion: 0.18
Nodes (3): CsrfMiddleware, CorsAndCsrfTest, StubSession

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (11): Developer API, 1. Configure, ValkeyCacheServiceProviderTest, EventServiceProvider, MailServiceProvider, DbPoolStats, ObservabilityServiceProvider, PoolStats (+3 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 118 - "steps"
Cohesion: 0.07
Nodes (27): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+19 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 123 - "NatsQueue.java"
Cohesion: 0.10
Nodes (5): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module, NatsQueue

### Community 124 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

### Community 125 - "Override"
Cohesion: 0.13
Nodes (4): TransactionCallback, MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 126 - ".output"
Cohesion: 0.07
Nodes (3): CliException, JavelinCli, ConsoleOutput

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 129 - "Tracer"
Cohesion: 0.09
Nodes (9): Endpoints, Health checks, Metrics, Observability Module, Tracing, NoopTracer, Observability, OpenTelemetryTracer (+1 more)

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
Cohesion: 0.20
Nodes (3): SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 135 - ".measure"
Cohesion: 0.26
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - ".of"
Cohesion: 0.12
Nodes (11): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), Queue Module, Reliability, Job (+3 more)

### Community 139 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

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
Cohesion: 0.25
Nodes (7): Automatic escaping, Layouts, includes and components, Rendering, Service provider, Shared view data, View Pebble Module, PebbleViewExtensions

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 150 - "CorePerformanceRegressionTest"
Cohesion: 0.10
Nodes (10): CorePerformanceRegressionTest, DeepService, FactoryService, InstanceService, LeafService, MiddleService, SingletonService, HttpThroughputRegressionTest (+2 more)

### Community 152 - "MailComposer"
Cohesion: 0.13
Nodes (3): AutomationExampleController, Attachment, MailComposer

### Community 154 - "Scheduler"
Cohesion: 0.20
Nodes (6): Scheduler, SchedulerConfig, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 157 - "RabbitMqQueue"
Cohesion: 0.17
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 158 - ".handle"
Cohesion: 0.16
Nodes (3): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger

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
Cohesion: 0.11
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 174 - "HtmlResponse"
Cohesion: 0.24
Nodes (4): HtmlResponse, View, ViewRenderer, ViewTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".resolve"
Cohesion: 0.16
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 178 - "GraalvmConfigGenerator"
Cohesion: 0.09
Nodes (15): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Production validation (+7 more)

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.20
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "SmtpTransport.java"
Cohesion: 0.12
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 186 - ".handle"
Cohesion: 0.16
Nodes (4): ConfigurableExceptionHandler, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "TestConfig"
Cohesion: 0.33
Nodes (3): JavelinStarterServiceProviderTest, TestConfig, TestEnv

### Community 189 - "Queue Adapters"
Cohesion: 0.33
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 191 - "AppProfile"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 205 - "Mail Module"
Cohesion: 0.17
Nodes (7): Address validation, Configuration, Logging, Mail Module, Queued delivery and failures, Test transport, MailSubmissionLogger

### Community 206 - "security"
Cohesion: 0.15
Nodes (13): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+5 more)

### Community 207 - "list"
Cohesion: 0.05
Nodes (3): Env, RetryPolicy, EmailAddress

### Community 208 - "cache"
Cohesion: 0.33
Nodes (6): cache, caffeine, driver, url, default_ttl_seconds, maximum_size

### Community 210 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 213 - "cache"
Cohesion: 0.40
Nodes (5): cache, caffeine, driver, default_ttl_seconds, maximum_size

### Community 214 - "Cache Module"
Cohesion: 0.40
Nodes (5): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - ".withAttribute"
Cohesion: 0.09
Nodes (7): Cookies and sessions, RequestAttributesTest, AuthorizationMiddlewareTest, SessionAuthMiddleware, SessionPrincipalResolver, SessionAuthMiddlewareTest, StubSession

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 219 - "CronExpression"
Cohesion: 0.19
Nodes (6): Configuration, Developer API, Dispatching to queues, Scheduler Module, Schedules, CronExpression

### Community 222 - "Storage Module"
Cohesion: 0.40
Nodes (5): Configuration, File recorder, Service provider, Startup logging, Storage Module

### Community 224 - "Security Module"
Cohesion: 0.15
Nodes (11): web, Bearer authentication, HSTS and CSP, PasswordHasher, RateLimitMiddleware, RequestSizeLimitMiddleware, SecureHeadersMiddleware, Security Module (+3 more)

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.12
Nodes (7): Backward compatibility, Database Migration Module, Dialects, DatabaseManager, JdbcDatabaseServiceProviderTest, MigrationDialect, DatabaseSchedulerLock

### Community 226 - "Database CRUD, step by step"
Cohesion: 0.15
Nodes (13): Model, Model instance methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller, 5. Register the routes (+5 more)

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 231 - "Cookie"
Cohesion: 0.26
Nodes (3): Cookie-backed sessions, Cookie, CookieAndSessionContractTest

### Community 232 - "Docker Compose"
Cohesion: 0.09
Nodes (17): AppServiceProvider, Boot Sequence, Phase 1: Entry Point, Phase 2: Boot, Phase 3: Dispatch, Startup Time, Docker Compose, Dockerfile (+9 more)

### Community 233 - "Application"
Cohesion: 0.06
Nodes (10): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application, ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig (+2 more)

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 241 - "tutorials/README.md"
Cohesion: 0.11
Nodes (8): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment, Tutorials

### Community 243 - "UpdateCommand"
Cohesion: 0.12
Nodes (5): DeployNativeConfigCommand, ScheduleRunCommand, UpdateCommand, VersionCommand, Provider

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.07
Nodes (9): BackendController, QueueExampleController, SecurityExampleController, StorageExampleController, InvoiceJob, SendEmailJob, ErrorPageResolver, FileErrorPageResolver (+1 more)

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Sending mail"
Cohesion: 0.33
Nodes (5): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 250 - "JavelinViewExtension"
Cohesion: 0.30
Nodes (3): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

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

### Community 260 - "io.javelin.cli.CommandContext"
Cohesion: 0.05
Nodes (18): AbstractCommand, CommandContext, AiChatCommand, AiExplainCommand, AiGenerateModuleCommand, AiInstallCommand, BuildCommand, CacheClearCommand (+10 more)

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 267 - "cors"
Cohesion: 0.50
Nodes (4): cors, allow_credentials, allowed_origins, max_age_seconds

### Community 268 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 269 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 272 - "Distributing providers"
Cohesion: 0.33
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database Queue Module"
Cohesion: 0.40
Nodes (4): Behavior, Configuration, Database Queue Module, Programmatic use

### Community 280 - "StorageManager"
Cohesion: 0.15
Nodes (6): Safety, 3. Private downloads, AuthenticatedDownloadPolicy, DownloadPolicy, StorageManager, Storage

### Community 281 - "HttpServerAdapter"
Cohesion: 0.14
Nodes (13): HttpServerAdapter, HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Behavior (+5 more)

### Community 284 - "Files and caching"
Cohesion: 0.33
Nodes (6): 1. Disks and cache are configured explicitly, 2. Write and read files, 4. S3 or MinIO, 5. Caching, Files and caching, Notes

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 290 - "Request"
Cohesion: 0.09
Nodes (6): UserController, ExceptionHandler, HttpKernel, Request, UploadedFile, RequestMultipartTest

### Community 291 - "Application Flow"
Cohesion: 0.20
Nodes (10): Application Flow, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Dev Command (Development), Generator Commands, Lifecycle Diagram (Full) (+2 more)

### Community 293 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 294 - "path"
Cohesion: 0.05
Nodes (7): BenchCommand, MakeViewCommand, ModuleAddCommand, ModuleListCommand, ModuleRemoveCommand, QueueRetryCommand, QueueStatusCommand

### Community 298 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 299 - "PebbleViewRenderer"
Cohesion: 0.31
Nodes (3): Options and caching, PebbleViewRenderer, Options

### Community 300 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 303 - ".handle"
Cohesion: 0.31
Nodes (4): TrustedProxyResolver, Trusted proxy configuration, RateLimitMiddleware, Bucket

### Community 309 - "ProviderLoaderTest"
Cohesion: 0.28
Nodes (4): ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder

### Community 310 - "Status"
Cohesion: 0.67
Nodes (3): Status, DRAFT, PUBLISHED

### Community 312 - "HttpServerAdapter"
Cohesion: 0.18
Nodes (3): HttpServerDriverProviderTest, DriverConfig, DriverEnv

### Community 315 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 317 - "Javelin CLI"
Cohesion: 0.29
Nodes (6): AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image

### Community 320 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 321 - "Core Module"
Cohesion: 0.11
Nodes (18): Bearer authentication and authorization, Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel (+10 more)

### Community 324 - "HTTP Request Lifecycle"
Cohesion: 0.40
Nodes (5): Content Negotiation on 404, Error Handling, HTTP Request Lifecycle, HttpKernel Dispatch (Step 4 detailed), Middleware Pipeline Walkthrough

### Community 325 - "Binding Strategies"
Cohesion: 0.40
Nodes (5): `bind(A, B)` — reusable factory, Binding Strategies, `factory(T, supplier)` — fresh instance from a supplier, `instance(T, object)` — pre-built singleton, `singleton(T, supplier)` — lazy singleton

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 332 - "Pattern Reference"
Cohesion: 0.50
Nodes (4): Checklist for new modules, Module type matrix, Pattern Reference, Standard service provider template

### Community 336 - "Database"
Cohesion: 0.67
Nodes (3): Database, QueryBuilder, TransactionCallback

### Community 337 - "JdbcDatabaseServiceProvider"
Cohesion: 0.67
Nodes (3): Connection configuration, JdbcDatabaseServiceProvider, Named connections and timing

### Community 338 - "JdbcDatabase"
Cohesion: 0.67
Nodes (3): Database operations, JdbcDatabase, QueryBuilder

## Knowledge Gaps
- **21 isolated node(s):** `API`, `MINIMAL`, `SAAS`, `WEB`, `DEV` (+16 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1298 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **145 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `UploadedFile` connect `Request` to `MultipartData`, `path`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **What connects `API`, `MINIMAL`, `SAAS` to the rest of the system?**
  _21 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.11861861861861862 - nodes in this community are weakly interconnected._
- **Why does `QueryBuilder` connect `QueryBuilder` to `Override`, `JdbcQueryBuilder`, `JdbcDatabase`, `DatabaseQueue`, `list`, `map`, `Model`, `Override`, `QueryBuilder`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.13675213675213677 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `Application` to `ServiceProvider`, `io.javelin.core.ServiceProvider`, `io.javelin.cli.CommandContext`, `Override`, `ApplicationTest`, `path`, `io.javelin.core.Application`, `list`, `HtmlResponse`, `list`, `Container`, `map`, `AppProfile`, `ProviderLoaderTest`, `Config`, `YamlConfig`, `Javelin.java`, `.output`?**
  _High betweenness centrality (0.021) - this node is a cross-community bridge._
- **Should `MakeMigrationCommand.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06565656565656566 - nodes in this community are weakly interconnected._