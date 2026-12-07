# Graph Report - javelin-framework  (2026-12-07)

## Corpus Check
- 573 files · ~156,269 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5925 nodes · 15037 edges · 332 communities (200 shown, 132 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2151 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c870e0ee`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- Disk
- Override
- McpServer
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- org.junit.jupiter.api.Test
- StaticAssetResolver
- .from
- path
- Override
- Override
- Model
- .router
- CLI Reference
- Date
- MemoryApiTokenStore
- GenerateCommandSupport
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- Security Module
- Validation
- NettyHttpServer
- io.javelin.core.ServiceProvider
- MigrationRunner
- JdkHttpServerIntegrationTest
- CapturingQueue
- Support Module
- DefaultValidator
- .handle
- Input
- app.yaml
- StorageServiceProvider
- Container
- Console Module
- PasswordHashStrategy
- docker-app.yaml
- with
- Javelin Framework
- Config
- .handle
- .text
- Route
- Override
- Javelin.java
- MemoryIdempotencyStore
- HealthRegistry
- .of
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
- Override
- DatabaseQueue
- Logger
- FileQueue
- Module Authoring
- nginx
- .pruneDeletesOnlyOldPublishedRows
- otel-collector-config.yml
- Str
- .send
- environment
- QueryBuilder
- HtmlResponse
- Quick Start
- build-docs-site.py
- com.fasterxml.jackson.databind.ObjectMapper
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
- .output
- CaffeineCache
- EventDispatcher
- Tracer
- Installation Guide
- Application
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
- Javelin CLI
- app
- nats
- valkey
- Architecture
- .lookup
- ScheduleSpec
- CorePerformanceRegressionTest
- .metricsResponse
- MailComposer
- TestConfig
- TaskDefinition
- Handle
- .Handle
- RabbitMqQueue
- .header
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
- Middleware
- queue
- .resolve
- .manager
- Deployment Module
- ValkeyCache
- CircuitBreaker
- primary
- log
- Logger
- XFileDisk
- .handle
- RecordingLogger
- GraalvmConfigGenerator
- tutorials/README.md
- Queue
- AppProfile
- database
- Obj
- InMemoryFileRecorder
- Override
- session
- path
- Arr
- NettyHttpServerIntegrationTest
- File
- security
- Core Module
- SqlTimer
- TestMailTransport
- Mail Module
- security
- list
- cache
- aggregate-performance.py
- cors
- cache
- Cache Valkey Module
- Security
- scheduler
- Cookie
- scheduler
- CronExpression
- Config
- CapturingQueue
- DefaultExceptionHandler
- SystemdUnit
- MetricsRegistry
- JdbcDatabaseServiceProvider
- Database CRUD, step by step
- otel-collector
- PebbleViewExtensions
- MailManager
- ProviderInstallCommand
- Session
- DatabaseExecutionHistory
- .instance
- Override
- WorkspaceAgeRule
- MigrateCommand
- AdultAgeRule
- native
- steps
- .validate
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Sending mail
- mail
- mail
- JavelinViewExtension
- AI Commands
- env
- .database
- observability
- MailMessage
- templates
- session
- on
- CommandContext
- PebbleViewRenderer
- provider
- ConfigCacheCommand
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- Files and caching
- ProviderRegistryTest
- Distributing providers
- ProviderVersion
- DockerCommand
- server
- Database JDBC Module
- ModuleManager
- need_command
- JacksonJsonServiceProvider.java
- HttpServerAdapter
- InMemorySchedulerLock
- JdkHttpServer
- ProductionValidator
- ViewRenderer
- Agent Guide
- io.pebbletemplates.pebble.extension.Filter
- Exception Module
- Application Flow
- ProviderListCommand
- Production deployment
- JdkHttpServer.java
- Queue Adapters
- DbIdentifiers
- HTTP Common Module
- migrate — Run pending migrations
- Operator
- JavelinVersion
- DefaultExceptionHandler
- MemoryRateLimitStore
- .relayOnce
- TestConfig
- TestConfig
- Config
- Javelin Docs
- InMemoryCache
- RowMapper
- Cache Module
- DevCommand
- LogsCommand
- Config
- HTTP JDK Module
- Reliable background jobs
- AdultAgeRule
- Scheduling and events
- MutableClock
- Routing
- HTTP Netty Module
- HTTP Undertow Module
- SchedulerLock
- Testing your app
- .read
- CLI
- serve — Production server
- make:migration — Generate a migration
- new — Create a workspace

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 63 edges
5. `CommandContext` - 54 edges
6. `Router` - 54 edges
7. `ServiceProvider` - 54 edges
8. `Database` - 51 edges
9. `JobQueue` - 44 edges
10. `Config` - 44 edges

## Surprising Connections (you probably didn't know these)
- `5. Register a domain tool` --references--> `McpServiceProvider`  [INFERRED]
  docs/tutorials/ai-integration.md → modules/javelin-mcp/src/main/java/io/javelin/mcp/McpServiceProvider.java
- `Architecture at a glance` --references--> `ServiceProvider`  [INFERRED]
  README.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java
- `Boot Flow` --references--> `Container`  [INFERRED]
  README.md → modules/javelin-core/src/main/java/io/javelin/core/Container.java
- `Notes` --references--> `ValkeyCacheServiceProvider`  [INFERRED]
  docs/modules/cache.md → modules/javelin-cache-valkey/src/main/java/io/javelin/cache/valkey/ValkeyCacheServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java

## Import Cycles
- None detected.

## Communities (332 total, 132 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.10
Nodes (13): ProviderSorter, ServiceProvider, ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder, ProviderSorterTest, CycleA (+5 more)

### Community 2 - "Disk"
Cohesion: 0.11
Nodes (5): Disk, DownloadPolicy, StorageManager, StoredFile, Storage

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

### Community 13 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (8): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest, IdempotencyMiddlewareTest

### Community 15 - "StaticAssetResolver"
Cohesion: 0.17
Nodes (5): HttpAdapterConfig, StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.22
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.05
Nodes (14): CliException, BenchCommand, DeployValidateCommand, DoctorCommand, MakeViewCommand, ModuleAddCommand, ModuleListCommand, ModuleRemoveCommand (+6 more)

### Community 22 - "Override"
Cohesion: 0.12
Nodes (5): DatabaseRateLimitStore, DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.06
Nodes (22): Database, QueryBuilder, TransactionCallback, Connection configuration, JdbcDatabaseServiceProvider, Named connections and timing, Behavior, Configuration (+14 more)

### Community 25 - ".router"
Cohesion: 0.10
Nodes (6): web, Session authentication, McpServiceProvider, McpServiceProviderTest, ObservabilityServiceProvider, SessionAuthServiceProvider

### Community 26 - "CLI Reference"
Cohesion: 0.06
Nodes (36): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata, deploy:service — Generate a systemd unit (+28 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - "GenerateCommandSupport"
Cohesion: 0.07
Nodes (9): GenerateCommandSupport, MakeJobCommand, MakeMiddlewareCommand, MakeMigrationCommand, MakeModuleCommand, MakeProviderCommand, FileGenerator, Names (+1 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 32 - "Security Module"
Cohesion: 0.12
Nodes (10): Bearer authentication and authorization, Middleware, Bearer authentication, JWT adapter, Revocable API tokens, Authenticated, BearerAuthMiddleware, BearerTokenResolver (+2 more)

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.05
Nodes (32): Service provider, Secret providers, Application, Container, Container, Worker, CORS, CSRF (+24 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.07
Nodes (13): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationDialects, MigrationRunner, MigrationFile (+5 more)

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.07
Nodes (21): Notes, Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, 1. Enable the providers, 2. Build and start the demo (+13 more)

### Community 42 - ".handle"
Cohesion: 0.09
Nodes (8): SecurityExampleController, RequiresAuthenticationMiddleware, RequestAttributesTest, AuthorizationMiddlewareTest, SessionAuthMiddleware, SessionPrincipalResolver, SessionAuthMiddlewareTest, StubSession

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.09
Nodes (14): Why startup is fast, Container, Binding, ContainerTest, Alpha, Ambiguous, CircularA, CircularB (+6 more)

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
Cohesion: 0.08
Nodes (24): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, Create a workspace, Database, Documentation (+16 more)

### Community 54 - "Config"
Cohesion: 0.19
Nodes (5): Config, DatabaseConfig, Connection, DatabaseConfigTest, ExceptionConfig

### Community 55 - ".handle"
Cohesion: 0.14
Nodes (8): Content Negotiation on 404, Error Handling, HTTP Request Lifecycle, HttpKernel Dispatch (Step 4 detailed), Middleware Pipeline Walkthrough, ExceptionHandler, HttpKernel, HttpKernelTest

### Community 56 - ".text"
Cohesion: 0.16
Nodes (3): Router, ResolvedRoute, RouterTest

### Community 57 - "Route"
Cohesion: 0.10
Nodes (14): Route, HttpMethod, DELETE, GET, HEAD, OPTIONS, PATCH, POST (+6 more)

### Community 58 - "Override"
Cohesion: 0.12
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.05
Nodes (35): Main, System property overrides, Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, Registration order matters, The ServiceProvider Contract, ServiceProvider, TrustedProxyResolver (+27 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (11): IdempotencyMiddleware, IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry (+3 more)

### Community 61 - "HealthRegistry"
Cohesion: 0.13
Nodes (6): Health, HealthIndicator, HealthRegistry, ObservabilityConfig, ObservabilityTest, TestConfig

### Community 62 - ".of"
Cohesion: 0.08
Nodes (13): make:job — Generate a queued job, Developer API, Errors, Events Module, Queued listeners, Service provider, QueuedEvent, JobHandlerRegistry (+5 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.11
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 71 - "Response"
Cohesion: 0.07
Nodes (5): Next, RedirectResponse, Response, LimitedInputStream, SecurityResponses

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

### Community 77 - "Override"
Cohesion: 0.15
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 78 - "DatabaseQueue"
Cohesion: 0.13
Nodes (3): DatabaseQueue, DatabaseQueueTest, DatabaseSchedulerLock

### Community 79 - "Logger"
Cohesion: 0.13
Nodes (9): Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger, Log, NoopLogger (+1 more)

### Community 81 - "Module Authoring"
Cohesion: 0.05
Nodes (42): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+34 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - ".pruneDeletesOnlyOldPublishedRows"
Cohesion: 0.35
Nodes (3): Outbox, OutboxTest, OrderPlaced

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 86 - ".send"
Cohesion: 0.13
Nodes (4): 3. Browser login with CSRF, What happens on a bad CSRF token, Message, Reply

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.09
Nodes (3): QueryBuilder, EditableUser, RecordingQueryBuilder

### Community 89 - "HtmlResponse"
Cohesion: 0.17
Nodes (4): HtmlResponse, View, ViewTest, PebbleViewRendererTest

### Community 90 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 91 - "build-docs-site.py"
Cohesion: 0.18
Nodes (12): blurb_of(), collect_pages(), convert_links(), convert_page(), crumb(), main(), order_key(), render_page() (+4 more)

### Community 92 - "com.fasterxml.jackson.databind.ObjectMapper"
Cohesion: 0.11
Nodes (10): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, DefaultJsonMapper, JsonMapper (+2 more)

### Community 94 - "YamlConfig"
Cohesion: 0.07
Nodes (19): AppServiceProvider, Phase 2: Boot, Startup Time, Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution (+11 more)

### Community 96 - "MultipartData"
Cohesion: 0.06
Nodes (9): HomeController, UserController, Key Design Decisions, Request, MultipartData, PartDisposition, UploadedFile, RequestMultipartTest (+1 more)

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.26
Nodes (4): DefaultEventDispatcher, EventListener, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.16
Nodes (6): ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.20
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 105 - "Config"
Cohesion: 0.25
Nodes (3): HttpTimeoutConfig, HttpTimeoutConfigTest, Config

### Community 106 - "JsonLogEncoder"
Cohesion: 0.07
Nodes (23): Caddy alternative, Deployment, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Graceful Shutdown (+15 more)

### Community 107 - ".handle"
Cohesion: 0.20
Nodes (5): RateLimitMiddleware, RateLimitStore, RateLimitMiddleware, RateLimitStore, RateLimitMiddlewareTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (13): BackendController, Transactional outbox, Developer API, 1. Configure, ValkeyCacheServiceProviderTest, OutboxServiceProvider, EventServiceProvider, JacksonJsonConfig (+5 more)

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

### Community 124 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 129 - "Tracer"
Cohesion: 0.09
Nodes (9): Endpoints, Health checks, Metrics, Observability Module, Tracing, NoopTracer, Observability, OpenTelemetryTracer (+1 more)

### Community 130 - "Installation Guide"
Cohesion: 0.17
Nodes (12): 1. Requirements, 2. Install the `javelin` CLI, 3. Framework dependencies, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+4 more)

### Community 131 - "Application"
Cohesion: 0.06
Nodes (13): JavelinConsole, JavelinConsole, RouteListCommand, ServeCommand, Application, ApplicationTest, BaseProvider, DependentProvider (+5 more)

### Community 132 - "db"
Cohesion: 0.25
Nodes (8): environment, image, restart, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER, db

### Community 133 - "SupportUtilitiesTest"
Cohesion: 0.19
Nodes (4): Html, SupportUtilitiesTest, Person, Profile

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
Cohesion: 0.10
Nodes (15): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), NatsQueue, NatsQueueServiceProvider, Notes (+7 more)

### Community 139 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "Javelin CLI"
Cohesion: 0.33
Nodes (5): AI Commands, Architecture, Build, Core Commands, Javelin CLI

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
Cohesion: 0.18
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 150 - "CorePerformanceRegressionTest"
Cohesion: 0.11
Nodes (9): CorePerformanceRegressionTest, DeepService, FactoryService, LeafService, MiddleService, SingletonService, HttpThroughputRegressionTest, PerformanceReport (+1 more)

### Community 151 - ".metricsResponse"
Cohesion: 0.16
Nodes (3): ObservabilityMiddleware, RuntimeSnapshot, StartupProfile

### Community 152 - "MailComposer"
Cohesion: 0.12
Nodes (3): Attachment, MailComposer, MailTest

### Community 154 - "TaskDefinition"
Cohesion: 0.17
Nodes (4): DemoScheduleJob, Interval, TaskDefinition, SchedulerTest

### Community 155 - "Handle"
Cohesion: 0.17
Nodes (3): Http, Handle, Response

### Community 156 - ".Handle"
Cohesion: 0.16
Nodes (3): HttpResilienceTest, Fixture, Handler

### Community 157 - "RabbitMqQueue"
Cohesion: 0.18
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 158 - ".header"
Cohesion: 0.09
Nodes (5): CorsConfig, CorsMiddleware, CsrfMiddleware, CorsAndCsrfTest, StubSession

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
Cohesion: 0.10
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 171 - "DatabaseApiTokenStore"
Cohesion: 0.17
Nodes (3): DatabaseApiTokenStore, Parsed, DatabaseApiTokenStoreTest

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (5): CliOutputTest, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, RequestInputTest

### Community 174 - "Middleware"
Cohesion: 0.11
Nodes (12): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, make:middleware — Generate middleware, Core interfaces you can implement (+4 more)

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".resolve"
Cohesion: 0.16
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 178 - "Deployment Module"
Cohesion: 0.17
Nodes (11): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+3 more)

### Community 179 - "ValkeyCache"
Cohesion: 0.10
Nodes (5): Cache, Cache, ValkeyCache, ValkeyCacheTest, Cache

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
Cohesion: 0.15
Nodes (4): Log, Logger, StructuredLogger, RequestLoggingMiddleware

### Community 186 - ".handle"
Cohesion: 0.16
Nodes (4): ConfigurableExceptionHandler, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 190 - "Queue"
Cohesion: 0.24
Nodes (3): Queue, QueueFacadeTest, SendEmailJob

### Community 191 - "AppProfile"
Cohesion: 0.11
Nodes (16): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+8 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "Core Module"
Cohesion: 0.15
Nodes (13): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel, HttpMethod (+5 more)

### Community 203 - "SqlTimer"
Cohesion: 0.24
Nodes (3): QueryTimingConfig, SqlTimer, LoggingTracer

### Community 205 - "Mail Module"
Cohesion: 0.29
Nodes (7): Address validation, Configuration, Developer API, Logging, Mail Module, Queued delivery and failures, Test transport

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

### Community 215 - "Security"
Cohesion: 0.17
Nodes (7): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, Security

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - "Cookie"
Cohesion: 0.14
Nodes (4): Cookie-backed sessions, Cookie, CookieAndSessionContractTest, StubSession

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 219 - "CronExpression"
Cohesion: 0.19
Nodes (7): Configuration, Developer API, Dispatching to queues, Reliability, Scheduler Module, Schedules, CronExpression

### Community 222 - "DefaultExceptionHandler"
Cohesion: 0.17
Nodes (3): JsonResponse, ValidationErrors, ValidationErrorsTest

### Community 225 - "JdbcDatabaseServiceProvider"
Cohesion: 0.16
Nodes (4): DatabaseManager, JdbcDatabaseServiceProvider, NoopLogger, JdbcDatabaseServiceProviderTest

### Community 226 - "Database CRUD, step by step"
Cohesion: 0.14
Nodes (14): Model, Model instance methods, Model overridable methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller (+6 more)

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "MailManager"
Cohesion: 0.15
Nodes (5): MailManager, MailMessage, MailSubmissionLogger, MailTransport, Mail

### Community 231 - "Session"
Cohesion: 0.08
Nodes (8): Cookies and sessions, Session, SessionStore, InMemorySessionStore, MemorySession, SessionConfig, SessionMiddleware, SessionMiddlewareTest

### Community 233 - ".instance"
Cohesion: 0.10
Nodes (8): ValidationRuleLoader, JavelinStarterServiceProviderTest, TestConfig, TestEnv, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 243 - "UpdateCommand"
Cohesion: 0.12
Nodes (5): DeployNativeConfigCommand, ScheduleRunCommand, UpdateCommand, VersionCommand, Provider

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.06
Nodes (10): AutomationExampleController, QueueExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob, Json, ErrorPageResolver (+2 more)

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

### Community 252 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "MailMessage"
Cohesion: 0.12
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 257 - "templates"
Cohesion: 0.67
Nodes (3): templates, needs, runs-on

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 259 - "on"
Cohesion: 0.67
Nodes (3): on, push, tags

### Community 260 - "CommandContext"
Cohesion: 0.04
Nodes (23): CommandRegistry, Native Image, AbstractCommand, CommandContext, CommandRegistry, AiChatCommand, AiExplainCommand, AiGenerateModuleCommand (+15 more)

### Community 261 - "PebbleViewRenderer"
Cohesion: 0.31
Nodes (3): Options and caching, PebbleViewRenderer, Options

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

### Community 270 - "Files and caching"
Cohesion: 0.20
Nodes (8): 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching, Notes, AuthenticatedDownloadPolicy

### Community 272 - "Distributing providers"
Cohesion: 0.25
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database JDBC Module"
Cohesion: 0.22
Nodes (7): Database JDBC Module, Database operations, JdbcDatabase, Migration YAML format, MigrationRunner, Notes, QueryBuilder

### Community 278 - "ModuleManager"
Cohesion: 0.13
Nodes (3): ModuleCatalog, ModuleInfo, ModuleManager

### Community 281 - "HttpServerAdapter"
Cohesion: 0.08
Nodes (15): Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, HttpServerAdapter, JdkHttpServiceProvider, Configuration, Configuration, HTTP driver selection (+7 more)

### Community 285 - "ProductionValidator"
Cohesion: 0.25
Nodes (3): deploy:validate — Check production configuration, Production validation, ProductionValidator

### Community 286 - "ViewRenderer"
Cohesion: 0.22
Nodes (8): View, ViewRenderer, Automatic escaping, Layouts, includes and components, Service provider, Shared view data, View Pebble Module, ViewRenderer

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 290 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "Application Flow"
Cohesion: 0.15
Nodes (13): Application Flow, Boot Sequence, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Dev Command (Development), Generator Commands (+5 more)

### Community 293 - "Production deployment"
Cohesion: 0.29
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 296 - "Queue Adapters"
Cohesion: 0.25
Nodes (8): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`)

### Community 298 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 299 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 300 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 303 - "MemoryRateLimitStore"
Cohesion: 0.18
Nodes (4): MemoryRateLimitStore, Bucket, MemoryRateLimitStoreTest, MutableClock

### Community 310 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 313 - "Cache Module"
Cohesion: 0.33
Nodes (5): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes

### Community 317 - "HTTP JDK Module"
Cohesion: 0.40
Nodes (5): HTTP JDK Module, JdkHttpServer, Notes, Static file serving, Trusted proxy resolution

### Community 318 - "Reliable background jobs"
Cohesion: 0.40
Nodes (5): 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 320 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 322 - "Routing"
Cohesion: 0.50
Nodes (4): RouteHandler, Router, Routes, Routing

### Community 323 - "HTTP Netty Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 324 - "HTTP Undertow Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 328 - "CLI"
Cohesion: 0.67
Nodes (3): CLI, First Run, Project Selection

## Knowledge Gaps
- **24 isolated node(s):** `io.github.memran:javelin-bom`, `io.github.memran:javelin-parent`, `API`, `MINIMAL`, `SAAS` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1335 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **132 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `ServiceProvider`, `io.javelin.core.ServiceProvider`, `CommandContext`, `optional`, `path`, `HttpServerAdapter`, `.instance`, `io.javelin.core.Application`, `list`, `Container`, `.validate`, `.router`, `YamlConfig`, `Javelin.java`, `.output`, `AppProfile`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **What connects `io.github.memran:javelin-bom`, `io.github.memran:javelin-parent`, `API` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.10077519379844961 - nodes in this community are weakly interconnected._
- **Why does `ServiceProvider` connect `ServiceProvider` to `Agent Notes`, `io.javelin.core.ServiceProvider`, `Application`, `Core Module`, `Middleware`, `Distributing providers`, `Module Authoring`, `Javelin Framework`, `HttpServerAdapter`, `Javelin.java`, `Provider Loader Module`, `YamlConfig`, `Agent Guide`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.10634920634920635 - nodes in this community are weakly interconnected._
- **Why does `Database` connect `Model` to `Override`, `JdbcDatabase`, `.lookup`, `Database JDBC Module`, `Override`, `Security Module`, `MigrationRunner`, `optional`, `DatabaseApiTokenStore`, `assertequals`, `Middleware`, `RowMapper`, `Override`, `Javelin.java`, `Scheduling and events`, `DatabaseQueue`, `list`, `QueryBuilder`, `CronExpression`, `Database CRUD, step by step`, `.handle`, `io.javelin.core.Application`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `McpServer` be split into smaller, more focused modules?**
  _Cohesion score 0.09797979797979799 - nodes in this community are weakly interconnected._