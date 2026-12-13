# Graph Report - javelin-framework  (2026-12-13)

## Corpus Check
- 577 files · ~154,280 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5970 nodes · 15086 edges · 328 communities (199 shown, 129 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2156 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `30d2f205`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- Disk
- Override
- McpServerTest
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- .bodyStream
- StaticAssetResolver
- .from
- path
- Request
- Override
- Model
- .send
- CLI Reference
- Date
- MemoryApiTokenStore
- .generate
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- GenerateCommandSupport
- Validation
- JdkHttpServer.java
- Security Module
- MigrationRunner
- McpServer
- JdkHttpServerIntegrationTest
- Core Module
- Support Module
- DefaultValidator
- java.net.URI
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
- Response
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
- HtmlResponse
- Quick Start
- build-docs-site.py
- Json
- .stringify
- YamlConfig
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
- PebbleViewExtensions
- .output
- CaffeineCache
- Override
- OpenTelemetryTracerTest.java
- Installation Guide
- .metricsResponse
- db
- SupportUtilitiesTest
- dev.mjs
- TestConfig
- depends_on
- healthcheck
- RetryPolicy
- Tracer
- JdbcDatabase
- services
- Javelin CLI
- app
- nats
- valkey
- Architecture
- .lookup
- ScheduleSpec
- Docker Tutorial
- .sustainsLoopbackThroughputThroughTheJdkAdapter
- AppProfile
- PebbleViewRenderer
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
- io.javelin.core.QueryBuilder
- server
- ProjectLauncher
- MapConfig
- CliException.java
- DatabaseApiTokenStore
- private
- org.junit.jupiter.api.Test
- DefaultValidator
- queue
- SecurityExampleController.java
- .manager
- Deployment Module
- ValkeyCache
- CircuitBreaker
- primary
- log
- Logger
- ContainerTest
- .handle
- .handle
- GraalvmConfigGenerator
- tutorials/README.md
- web.java
- Cache
- database
- Obj
- Override
- session
- Arr
- NettyHttpServerIntegrationTest
- .ignoresKotlinDefaultArgumentMarkerOverloads
- security
- Production Performance Tuning
- SqlTimer
- .handle
- io.pebbletemplates.pebble.extension.Filter
- security
- objects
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
- io.javelin.core.queue.Job
- InMemoryFileRecorder
- SystemdUnit
- ProviderInstallCommand
- DatabaseManager
- Database CRUD, step by step
- otel-collector
- StubSession
- Mail Module
- ModuleCatalog
- Session
- com.fasterxml.jackson.databind.ObjectMapper
- .instance
- Application
- inputs
- MigrateCommand
- AdultAgeRule
- ProviderRegistryTest
- .tryLock
- AI integration: agents, chat and MCP tools
- Config
- VersionCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Mail Module
- mail
- mail
- JavelinViewExtension
- Storage Module
- AI Commands
- with
- .database
- observability
- MailComposer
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
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- Distributing providers
- WorkspaceAgeRule
- .load
- server
- Database
- ModuleManager
- need_command
- io.javelin.core.ServiceProvider
- InMemorySchedulerLock
- ProductionValidator
- steps
- Agent Guide
- .resolve
- Exception Module
- JSON Jackson Module
- include_dependencies
- io.javelin.core.StructuredLogger
- RabbitMqQueue.java
- StubSession
- DbIdentifiers
- HTTP Common Module
- migrate — Run pending migrations
- modules
- publish
- View Pebble Module
- MemoryRateLimitStore
- Using Kotlin in your app
- TestConfig
- TestConfig
- Config
- HttpServerAdapter
- InMemoryCache
- io.javelin.core.Response
- Docker Compose
- NoopLogger
- Operator
- FileErrorPageResolver
- JavelinVersion
- HTTP Netty Module
- ValidationRuleRegistry
- HTTP Undertow Module
- Config Module
- Javelin Docs
- .read
- Testing your app
- Scheduler Module

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 63 edges
5. `Router` - 56 edges
6. `CommandContext` - 54 edges
7. `Database` - 52 edges
8. `ServiceProvider` - 52 edges
9. `Config` - 44 edges
10. `CLI Reference` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Architecture Intent` --references--> `ServiceProvider`  [INFERRED]
  agents.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java
- `ConsoleServiceProvider` --references--> `ConsoleServiceProvider`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/console/ConsoleServiceProvider.java
- `Trusted proxy configuration` --references--> `JdkHttpServiceProvider`  [INFERRED]
  docs/deployment.md → modules/javelin-http-jdk/src/main/java/io/javelin/http/jdk/JdkHttpServiceProvider.java
- `LoggingConfig` --references--> `Slf4jLogServiceProvider`  [INFERRED]
  docs/modules/log-slf4j.md → modules/javelin-log-slf4j/src/main/java/io/javelin/log/slf4j/Slf4jLogServiceProvider.java

## Import Cycles
- None detected.

## Communities (328 total, 129 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.09
Nodes (15): Application, ConfigServiceProvider, ProviderSorter, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder (+7 more)

### Community 2 - "Disk"
Cohesion: 0.12
Nodes (4): Disk, StorageManager, StoredFile, Storage

### Community 4 - "Override"
Cohesion: 0.13
Nodes (5): MigrationCommandTest, Config, Env, RecordingDatabase, RecordingQueryBuilder

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.16
Nodes (36): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+28 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 13 - ".bodyStream"
Cohesion: 0.18
Nodes (6): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, ResponseTest, StaticAssetResolverTest

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.20
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.03
Nodes (24): CliException, BenchCommand, ConfigCacheCommand, DeployNativeConfigCommand, DeployServiceCommand, DeployValidateCommand, DevCommand, DockerCommand (+16 more)

### Community 21 - "Request"
Cohesion: 0.05
Nodes (12): HomeController, UserController, Key Design Decisions, Next, Request, RequiresAuthenticationMiddleware, RequiresPermissionMiddleware, SecurityResponses (+4 more)

### Community 22 - "Override"
Cohesion: 0.12
Nodes (5): DatabaseRateLimitStore, DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.08
Nodes (8): Model overridable methods, Model, ModelTest, SampleHydratedUser, SampleUser, Status, DRAFT, PUBLISHED

### Community 25 - ".send"
Cohesion: 0.13
Nodes (4): 3. Browser login with CSRF, What happens on a bad CSRF token, Message, Reply

### Community 26 - "CLI Reference"
Cohesion: 0.05
Nodes (42): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, Config, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata (+34 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - ".generate"
Cohesion: 0.09
Nodes (4): MakeJobCommand, MakeMiddlewareCommand, MakeModuleCommand, MakeProviderCommand

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - "GenerateCommandSupport"
Cohesion: 0.10
Nodes (6): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeMigrationCommand, MakeModelCommand, MakeServiceCommand

### Community 34 - "JdkHttpServer.java"
Cohesion: 0.12
Nodes (3): JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 35 - "Security Module"
Cohesion: 0.10
Nodes (14): TrustedProxyResolver, Bearer authentication, CORS, CSRF, HSTS and CSP, PasswordHasher, RequestSizeLimitMiddleware, Security Module (+6 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.07
Nodes (12): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationRunner, MigrationFile, MigrationRecord (+4 more)

### Community 37 - "McpServer"
Cohesion: 0.20
Nodes (6): Client setup, MCP Module, McpServer, McpServiceProvider, Notes, McpServer

### Community 39 - "Core Module"
Cohesion: 0.12
Nodes (16): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel, HttpMethod (+8 more)

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.14
Nodes (6): Notes, 7. Secrets, CompositeSecretProvider, FileSecretProvider, SecretProvider, SecretProviderTest

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.26
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.16
Nodes (3): Container, Binding, InstanceService

### Community 49 - "Console Module"
Cohesion: 0.10
Nodes (17): AbstractCommand, CLI Commands, CliException, Command, CommandContext, CommandRegistry, Console Module, ConsoleKernel (cli package) (+9 more)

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
Cohesion: 0.11
Nodes (8): CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ExceptionConfig, HttpAdapterConfig, JacksonJsonConfig

### Community 55 - "Application Flow"
Cohesion: 0.25
Nodes (8): Application Flow, Command dispatch, Design guarantees, HTTP request, Middleware, Read next, Routing, Shutdown

### Community 56 - ".text"
Cohesion: 0.08
Nodes (10): DefaultExceptionHandlerTest, HttpKernelTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService, MiddleService, SingletonService (+2 more)

### Community 57 - "Route"
Cohesion: 0.06
Nodes (23): make:middleware — Generate middleware, Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE (+15 more)

### Community 58 - "Override"
Cohesion: 0.14
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.07
Nodes (22): AppServiceProvider, Main, System property overrides, Adding to the hardcoded provider list, Integrating with Starter, Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, Provider registration order (+14 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (10): IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry, Stored (+2 more)

### Community 61 - "HealthRegistry"
Cohesion: 0.09
Nodes (8): Health, HealthIndicator, HealthRegistry, MetricsRegistry, Observability, ObservabilityConfig, ObservabilityTest, TestConfig

### Community 62 - "JobQueue"
Cohesion: 0.07
Nodes (11): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`) (+3 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.22
Nodes (8): Agent Notes, Architecture Intent, Commands, Docs and Generators, Next Useful Work, Releases, Stack, Tests

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 71 - "Response"
Cohesion: 0.06
Nodes (8): DefaultExceptionHandler, HtmlResponse, JsonResponse, RedirectResponse, Response, LimitedInputStream, ValidationErrors, ValidationErrorsTest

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
Cohesion: 0.16
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 78 - "DatabaseQueue"
Cohesion: 0.12
Nodes (3): DatabaseQueue, DatabaseQueueTest, DatabaseExecutionHistory

### Community 81 - "Module Authoring"
Cohesion: 0.04
Nodes (44): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+36 more)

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
Cohesion: 0.09
Nodes (5): QueryBuilder, CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder

### Community 89 - "HtmlResponse"
Cohesion: 0.23
Nodes (4): Service provider, View, ViewRenderer, ViewTest

### Community 90 - "Quick Start"
Cohesion: 0.33
Nodes (6): 1. Install the CLI, 2. Create and run an app, 3. Add a route, 4. Choose a template, Next steps, Quick Start

### Community 91 - "build-docs-site.py"
Cohesion: 0.10
Nodes (17): blurb_of(), build_site(), collect_pages(), convert_links(), convert_page(), crumb(), finalize(), main() (+9 more)

### Community 92 - "Json"
Cohesion: 0.22
Nodes (4): Json, Json, DefaultJsonMapper, JsonMapper

### Community 96 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

### Community 97 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 98 - "NettyHttpServer"
Cohesion: 0.28
Nodes (3): NettyHttpServer, RequestHandler, ChannelInitializer<SocketChannel>

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.12
Nodes (8): Developer API, DefaultEventDispatcher, EventDispatcher, EventListener, Events, QueuedEvent, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.21
Nodes (3): DemoScheduleJob, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.16
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.04
Nodes (19): Transactional outbox, Developer API, 1. Configure, ValkeyCacheServiceProviderTest, JdbcDatabaseServiceProvider, OutboxServiceProvider, EventServiceProvider, JacksonJsonServiceProvider (+11 more)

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
Cohesion: 0.19
Nodes (4): Html, SupportUtilitiesTest, Person, Profile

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

### Community 138 - "RetryPolicy"
Cohesion: 0.06
Nodes (25): make:job — Generate a queued job, Queue contracts, Errors, Events Module, Queued listeners, Service provider, Configuration, Contracts (+17 more)

### Community 139 - "Tracer"
Cohesion: 0.12
Nodes (8): Endpoints, Health checks, Metrics, Observability Module, Tracing, NoopTracer, OpenTelemetryTracer, Tracer

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "Javelin CLI"
Cohesion: 0.29
Nodes (6): AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image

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
Nodes (17): Architecture, Container (DI), Core Abstractions, Core owns contracts; adapters implement them, Guiding Principles, Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters (+9 more)

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (6): Cron, Daily, Interval, Monthly, Weekly, ScheduleSpec

### Community 149 - "Docker Tutorial"
Cohesion: 0.13
Nodes (15): 1. Create the application, 2. Start the stack, 3. Configure local values, 4. Rebuild and inspect, 5. Add a reverse proxy, 6. Run without Docker, App exits while services are starting, Database password changed after the first run (+7 more)

### Community 150 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.17
Nodes (3): HttpThroughputRegressionTest, PerformanceReport, Measurement

### Community 151 - "AppProfile"
Cohesion: 0.12
Nodes (8): TracingProvider, Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD

### Community 152 - "PebbleViewRenderer"
Cohesion: 0.31
Nodes (3): Options and caching, PebbleViewRenderer, Options

### Community 154 - "TaskDefinition"
Cohesion: 0.13
Nodes (7): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest, SchedulerLock

### Community 156 - ".Handle"
Cohesion: 0.21
Nodes (3): HttpResilienceTest, Fixture, Handler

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

### Community 164 - "io.javelin.core.QueryBuilder"
Cohesion: 0.17
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 166 - "server"
Cohesion: 0.22
Nodes (9): server, host, idle_timeout_seconds, port, request_timeout_seconds, static_after_routes, static_cache_immutable, static_cache_seconds (+1 more)

### Community 167 - "ProjectLauncher"
Cohesion: 0.26
Nodes (4): ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.11
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 171 - "DatabaseApiTokenStore"
Cohesion: 0.18
Nodes (3): DatabaseApiTokenStore, Parsed, DatabaseApiTokenStoreTest

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (8): CliOutputTest, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, HttpTimeoutConfig, HttpTimeoutConfigTest, RateLimitMiddlewareTest, PebbleViewRendererTest

### Community 174 - "DefaultValidator"
Cohesion: 0.18
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 178 - "Deployment Module"
Cohesion: 0.15
Nodes (12): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+4 more)

### Community 180 - "CircuitBreaker"
Cohesion: 0.14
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

### Community 185 - "ContainerTest"
Cohesion: 0.16
Nodes (9): ContainerTest, Alpha, Ambiguous, CircularA, CircularB, CloseableResource, Failing, Service (+1 more)

### Community 186 - ".handle"
Cohesion: 0.14
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - ".handle"
Cohesion: 0.17
Nodes (3): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger

### Community 189 - "tutorials/README.md"
Cohesion: 0.09
Nodes (19): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs, 1. Observe the application, 2. Validate configuration (+11 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 195 - "Override"
Cohesion: 0.17
Nodes (3): MailTest, CapturingQueue, TestConfig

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
Cohesion: 0.17
Nodes (4): QueryTimingConfig, SqlTimer, SqlTimerTest, RecordingLogger

### Community 204 - ".handle"
Cohesion: 0.28
Nodes (4): RateLimitMiddleware, RateLimitStore, RateLimitMiddleware, RateLimitStore

### Community 206 - "security"
Cohesion: 0.15
Nodes (13): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+5 more)

### Community 207 - "objects"
Cohesion: 0.03
Nodes (3): UpdateCommand, MigrationDialects, EmailAddress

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

### Community 215 - "io.javelin.core.Env"
Cohesion: 0.20
Nodes (3): EnvSecretProvider, TypeReference<>, TypeReference<>

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 221 - "io.javelin.core.queue.Job"
Cohesion: 0.10
Nodes (5): CapturingQueue, Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 226 - "Database CRUD, step by step"
Cohesion: 0.15
Nodes (13): Model, Model instance methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller, 5. Register the routes (+5 more)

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
Cohesion: 0.06
Nodes (17): HTTP driver selection, Javelin, JavelinStarterServiceProvider, Starter Module, Switching drivers, ValidationRuleLoader, WorkspaceDefaults, JavelinStarterServiceProvider (+9 more)

### Community 234 - "Application"
Cohesion: 0.06
Nodes (7): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application, ProfileWiringTest, ProfileConfig

### Community 235 - "inputs"
Cohesion: 0.20
Nodes (10): description, required, type, confirm, version, workflow_dispatch, description, required (+2 more)

### Community 241 - "AI integration: agents, chat and MCP tools"
Cohesion: 0.29
Nodes (7): 1. Let an agent work in your app, 2. Use the CLI AI helpers, 3. Call a model from Java, 4. Expose your app as MCP tools, 5. Register a domain tool, 6. Test it, AI integration: agents, chat and MCP tools

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.12
Nodes (7): AutomationExampleController, BackendController, QueueExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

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

### Community 250 - "JavelinViewExtension"
Cohesion: 0.30
Nodes (3): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction

### Community 251 - "Storage Module"
Cohesion: 0.11
Nodes (15): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, 1. Disks and cache are configured explicitly, 2. Write and read files (+7 more)

### Community 252 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 253 - "with"
Cohesion: 0.22
Nodes (9): with, cache, distribution, gpg-passphrase, gpg-private-key, java-version, server-id, server-password (+1 more)

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "MailComposer"
Cohesion: 0.05
Nodes (10): Attachment, MailManager, MailMessage, MailTransport, SmtpConfig, SmtpTransport, Authenticator, TestMailTransport (+2 more)

### Community 257 - "maven-release.yml"
Cohesion: 0.25
Nodes (7): concurrency, cancel-in-progress, group, name, on, permissions, contents

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 260 - "CommandContext"
Cohesion: 0.05
Nodes (17): AbstractCommand, CommandContext, CommandRegistry, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand (+9 more)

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

### Community 272 - "Distributing providers"
Cohesion: 0.25
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 275 - ".load"
Cohesion: 0.22
Nodes (4): DotenvEnv, Entry, DotenvEnvTest, YamlConfigTest

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database"
Cohesion: 0.07
Nodes (21): Database, QueryBuilder, TransactionCallback, Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider (+13 more)

### Community 281 - "io.javelin.core.ServiceProvider"
Cohesion: 0.06
Nodes (27): Startup, Core interfaces you can implement, Service provider, Secret providers, JdkHttpServiceProvider, Configuration, Configuration, Application profile (+19 more)

### Community 285 - "ProductionValidator"
Cohesion: 0.18
Nodes (4): deploy:validate — Check production configuration, Production validation, ProductionValidator, ValidationIssue

### Community 286 - "steps"
Cohesion: 0.33
Nodes (6): steps, if, name, run, shell, uses

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 290 - "Exception Module"
Cohesion: 0.33
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "JSON Jackson Module"
Cohesion: 0.33
Nodes (5): API, Backward compatibility, Configuration, JSON Jackson Module, Registration

### Community 292 - "include_dependencies"
Cohesion: 0.40
Nodes (5): default, description, required, type, include_dependencies

### Community 298 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 299 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 300 - "modules"
Cohesion: 0.50
Nodes (4): modules, description, required, type

### Community 301 - "publish"
Cohesion: 0.50
Nodes (4): jobs, publish, environment, runs-on

### Community 302 - "View Pebble Module"
Cohesion: 0.40
Nodes (4): Automatic escaping, Layouts, includes and components, Shared view data, View Pebble Module

### Community 303 - "MemoryRateLimitStore"
Cohesion: 0.18
Nodes (4): MemoryRateLimitStore, Bucket, MemoryRateLimitStoreTest, MutableClock

### Community 305 - "Using Kotlin in your app"
Cohesion: 0.25
Nodes (8): 1. Requirements, 2. Add Kotlin to a generated app, 3. Routes and middleware are just lambdas, 4. Providers are plain classes, 6. Nullability, 7. Test it, Not yet supported, Using Kotlin in your app

### Community 310 - "HttpServerAdapter"
Cohesion: 0.13
Nodes (9): HTTP JDK Module, JdkHttpServer, Notes, Static file serving, Trusted proxy resolution, HttpServerAdapter, HttpServerDriverProviderTest, DriverConfig (+1 more)

### Community 312 - "io.javelin.core.Response"
Cohesion: 0.12
Nodes (6): ObservabilityMiddleware, CsrfMiddleware, IdempotencyMiddleware, SecureHeadersMiddleware, SessionAuthMiddleware, SessionPrincipalResolver

### Community 313 - "Docker Compose"
Cohesion: 0.12
Nodes (15): Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration, Running (+7 more)

### Community 315 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 318 - "HTTP Netty Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 320 - "HTTP Undertow Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 321 - "Config Module"
Cohesion: 0.25
Nodes (7): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, YamlConfig

### Community 322 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 328 - "Scheduler Module"
Cohesion: 0.18
Nodes (8): Container, Container, Worker, Configuration, Dispatching to queues, Reliability, Scheduler Module, Schedules

## Knowledge Gaps
- **24 isolated node(s):** `EQUAL`, `IN`, `IS_NOT_NULL`, `IS_NULL`, `DEV` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1357 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **129 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Database` connect `Database` to `CommandContext`, `Override`, `JdbcDatabase`, `Architecture`, `Override`, `Model`, `io.javelin.core.ServiceProvider`, `MigrationRunner`, `DatabaseApiTokenStore`, `map`, `Override`, `Javelin.java`, `tutorials/README.md`, `io.javelin.core.TransactionCallback`, `.ignoresKotlinDefaultArgumentMarkerOverloads`, `Scheduler Module`, `.handle`, `DatabaseQueue`, `objects`, `QueryBuilder`, `Database CRUD, step by step`, `io.javelin.core.Application`, `.handle`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **What connects `EQUAL`, `IN`, `IS_NOT_NULL` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.09178743961352658 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `Application` to `ServiceProvider`, `ApplicationTest`, `CommandContext`, `Override`, `Scheduler Module`, `.instance`, `io.javelin.core.Application`, `map`, `Container`, `path`, `HttpServerAdapter`, `AppProfile`, `io.javelin.core.ServiceProvider`, `Javelin.java`, `.output`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.12096774193548387 - nodes in this community are weakly interconnected._
- **Why does `Session` connect `Session` to `SecurityExampleController.java`, `MailComposer`, `map`, `RabbitMqQueue.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.13227513227513227 - nodes in this community are weakly interconnected._