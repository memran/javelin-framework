# Graph Report - javelin-framework  (2026-12-18)

## Corpus Check
- 586 files · ~163,283 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 78 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 6098 nodes · 15434 edges · 350 communities (208 shown, 142 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2214 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b39e374e`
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
- Middleware
- JdbcDatabase.java
- StaticAssetResolver
- .from
- path
- io.javelin.core.Request
- Override
- Model
- InMemoryQueue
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
- Input
- app.yaml
- map
- XFileDisk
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
- RetryPolicy
- Queue Adapters
- pebble
- Agent Notes
- .write
- ValidationRule
- UndertowHttpServerIntegrationTest
- Validator
- .resolve
- .Collection
- ValidationRule
- Request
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
- io.javelin.core.queue.Job
- Cache
- NettyHttpServer
- WorkspaceStarterRule
- DefaultEventDispatcher
- private
- ExecutionRecord
- MapConfig
- JdbcQueryBuilder
- .handle
- JsonLogEncoder
- ApplicationTest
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
- Docker Compose
- .of
- .output
- CaffeineCache
- Num
- OpenTelemetryTracerTest.java
- Installation Guide
- MultipartData
- db
- SupportUtilitiesTest
- dev.mjs
- UploadedFile
- depends_on
- healthcheck
- Deployment Module
- Override
- JdbcDatabase
- services
- CommandRegistry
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
- Override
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
- .run
- DefaultValidator
- queue
- Handle
- .manager
- MailManager
- DeveloperWorkflowTest
- CircuitBreaker
- primary
- log
- Logger
- ContainerTest
- Date
- .handle
- DeployServiceCommand.java
- tutorials/README.md
- AI chatbot with an OpenAI-compatible API
- Retry
- database
- Obj
- JSON Jackson Module
- Override
- session
- Arr
- NettyHttpServerIntegrationTest
- .ignoresKotlinDefaultArgumentMarkerOverloads
- security
- Production Performance Tuning
- SqlTimer
- Using Kotlin in your app
- io.javelin.core.Response
- security
- Provider Loader Module
- cache
- Attachment
- cors
- cache
- Cache Valkey Module
- YamlConfig
- scheduler
- Collection
- scheduler
- CronExpression
- Config
- Json
- File
- CliOutputTest
- .register
- JdbcDatabaseServiceProvider
- TestConfig
- otel-collector
- StubSession
- MailSubmissionLogger
- io.javelin.core.StructuredLogger
- StubSession
- MailMessage
- CliException
- .load
- inputs
- MigrateCommand
- Full Worked Example
- .increment
- .registersWorkspaceDefaultsAndLoadsValidationRulesOnBoot
- ValkeyCache
- Config
- Csv
- .lookup
- errors
- PrometheusText
- Mail Module
- mail
- mail
- PebbleViewExtensions
- Security
- AI Commands
- with
- EventServiceProvider
- observability
- SmtpTransport.java
- maven-release.yml
- session
- web.java
- RecordingLogger
- Deployment
- provider
- LimitedInputStream
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- env
- Operator
- Distributing providers
- ProviderVersion
- .run
- server
- Database JDBC Module
- Response
- need_command
- ProductionValidator
- io.javelin.core.ServiceProvider
- InMemorySchedulerLock
- Application
- Config
- steps
- ProviderInstallCommand
- .resolve
- Exception Module
- .handle
- include_dependencies
- org.junit.jupiter.api.Test
- DbIdentifiers
- ModuleCatalog
- migrate — Run pending migrations
- modules
- publish
- JacksonJsonMapper
- .handle
- Config
- ProviderRegistryTest
- Ai
- Config
- .adapterFor
- InMemoryCache
- MetricsRegistry
- ProviderListCommand
- QueryBuilder
- Input
- .database
- WorkspaceAgeRule
- DatabaseExecutionHistory
- Database Queue Module
- ConfigCacheCommand
- DevCommand
- DockerCommand
- Reliable background jobs
- java.net.URI
- UpdateCommand
- Production deployment
- TestConfig
- Core Module
- TestConfig
- Cache
- LogsCommand
- HTTP Common Module
- .select
- Queue NATS Module
- .shutdown
- Pattern Reference
- HTTP Netty Module
- HTTP Undertow Module
- Agent Guide
- DefaultJsonMapper
- Javelin Docs
- JavelinVersion
- Status

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 81 edges
3. `Request` - 79 edges
4. `Collection` - 69 edges
5. `Router` - 56 edges
6. `CommandContext` - 54 edges
7. `Database` - 52 edges
8. `ServiceProvider` - 52 edges
9. `Input` - 47 edges
10. `Handle` - 46 edges

## Surprising Connections (you probably didn't know these)
- `Router` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `Routes` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `HttpServerAdapter` --references--> `HttpServerAdapter`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/HttpServerAdapter.java
- `Notes` --references--> `ServiceProvider`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java
- `SecureHeadersMiddleware` --references--> `SecurityServiceProvider`  [INFERRED]
  docs/modules/security.md → modules/javelin-security/src/main/java/io/javelin/security/SecurityServiceProvider.java

## Import Cycles
- None detected.

## Communities (350 total, 142 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.15
Nodes (8): ProviderSorter, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider, ThirdProvider

### Community 2 - "Disk"
Cohesion: 0.09
Nodes (6): Disk, DownloadPolicy, StorageManager, StoredFile, Storage, StorageTest

### Community 4 - "Override"
Cohesion: 0.12
Nodes (6): MigrationCommandTest, Config, Env, RecordingDatabase, RecordingQueryBuilder, MigrationRunner

### Community 5 - "McpServer"
Cohesion: 0.10
Nodes (15): Client setup, MCP Module, McpServer, McpServiceProvider, Notes, 1. Let an agent work in your app, 2. Use the CLI AI helpers, 3. Call a model from Java (+7 more)

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.16
Nodes (36): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+28 more)

### Community 12 - "Middleware"
Cohesion: 0.06
Nodes (15): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, Bearer authentication and authorization, Middleware (+7 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.19
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.05
Nodes (15): AbstractCommand, BenchCommand, DeployValidateCommand, DoctorCommand, MakeViewCommand, ModuleAddCommand, ModuleListCommand, ModuleRemoveCommand (+7 more)

### Community 21 - "io.javelin.core.Request"
Cohesion: 0.10
Nodes (8): AutomationExampleController, BackendController, QueueExampleController, SecurityExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

### Community 22 - "Override"
Cohesion: 0.15
Nodes (4): DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.08
Nodes (11): Model overridable methods, IdempotencyMiddleware, IdempotencyStore, RateLimitMiddleware, RateLimitStore, Database, Model, ModelTest (+3 more)

### Community 25 - "InMemoryQueue"
Cohesion: 0.10
Nodes (7): make:job — Generate a queued job, JobHandlerRegistry, Registration, QueueWorker, QueueWorkerConfig, QueueWorkerTest, InMemoryQueue

### Community 26 - "CLI Reference"
Cohesion: 0.05
Nodes (43): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, Config, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata (+35 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - "MigrationRunner"
Cohesion: 0.11
Nodes (9): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationRunner, MigrationFile, MigrationRecord (+1 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.24
Nodes (3): Image, Dimensions, Info

### Community 34 - ".handle"
Cohesion: 0.22
Nodes (3): SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 36 - "JdkHttpServer.java"
Cohesion: 0.07
Nodes (3): JdkHttpServer, RequestRejected, UndertowHttpServer

### Community 40 - "Support Module"
Cohesion: 0.09
Nodes (23): Ad-hoc rules, Arr, Csv, Date, File, Fluent Image.Handle, Getting errors without exception, Html (+15 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.08
Nodes (17): Config Module, DotenvEnv, Notes, Secret providers, Notes, 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering (+9 more)

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "XFileDisk"
Cohesion: 0.08
Nodes (6): Developer API, InMemoryFileRecorder, StorageConfig, DiskConfig, StorageServiceProvider, XFileDisk

### Community 48 - "Container"
Cohesion: 0.16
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
Nodes (10): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, ExceptionConfig (+2 more)

### Community 55 - "Application Flow"
Cohesion: 0.25
Nodes (8): Application Flow, Command dispatch, Design guarantees, HTTP request, Middleware, Read next, Routing, Shutdown

### Community 56 - ".text"
Cohesion: 0.11
Nodes (9): Router, ResolvedRoute, RouterTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService, MiddleService (+1 more)

### Community 57 - "Route"
Cohesion: 0.08
Nodes (18): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+10 more)

### Community 58 - "Override"
Cohesion: 0.19
Nodes (3): MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.05
Nodes (37): Main, System property overrides, Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, ProviderLoader, ServiceProvider (+29 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (10): IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry, Stored (+2 more)

### Community 61 - "RetryPolicy"
Cohesion: 0.11
Nodes (3): RetryPolicy, JobTest, NatsQueueIntegrationTest

### Community 62 - "Queue Adapters"
Cohesion: 0.25
Nodes (8): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`)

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

### Community 71 - ".Collection"
Cohesion: 0.11
Nodes (3): Page, Group, Keyed

### Community 72 - "ValidationRule"
Cohesion: 0.15
Nodes (3): AdultAgeRule, AbstractWorkspaceRule, ValidationRule

### Community 73 - "Request"
Cohesion: 0.10
Nodes (8): HomeController, UserController, Startup, Cookies and sessions, ExceptionHandler, HttpKernel, Request, RequestInputTest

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

### Community 81 - "Module Authoring"
Cohesion: 0.06
Nodes (33): Adding Tests, Adding the module to the parent POM, `bind(A, B)` — reusable factory, Binding Strategies, Config-Driven Modules, Config-List Provider Loading, Creating a New Interface, Creating your own facade (+25 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - ".pruneDeletesOnlyOldPublishedRows"
Cohesion: 0.18
Nodes (5): Outbox, OutboxRelay, OutboxTest, FakeDatabase, OrderPlaced

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "Override"
Cohesion: 0.16
Nodes (3): CastedArticle, EditableUser, RecordingQueryBuilder

### Community 89 - "CommandContext"
Cohesion: 0.04
Nodes (17): CommandContext, AiChatCommand, AiExplainCommand, AiGenerateModuleCommand, AiInstallCommand, BuildCommand, CacheClearCommand, MakeControllerCommand (+9 more)

### Community 90 - "Quick Start"
Cohesion: 0.33
Nodes (6): 1. Install the CLI, 2. Create and run an app, 3. Add a route, 4. Choose a template, Next steps, Quick Start

### Community 91 - "build-docs-site.py"
Cohesion: 0.07
Nodes (19): main(), blurb_of(), build_site(), collect_pages(), convert_links(), convert_page(), crumb(), finalize() (+11 more)

### Community 92 - "ServiceProvider"
Cohesion: 0.17
Nodes (5): ServiceProvider, ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder

### Community 94 - "Session"
Cohesion: 0.07
Nodes (6): Cookie-backed sessions, Session, SessionStore, StubSession, InMemorySessionStore, MemorySession

### Community 96 - "io.javelin.core.queue.Job"
Cohesion: 0.13
Nodes (3): CapturingQueue, JobQueue, Queue

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.13
Nodes (6): DefaultEventDispatcher, EventDispatcher, EventListener, Events, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.21
Nodes (3): DemoScheduleJob, ExecutionRecord, InMemoryExecutionHistory

### Community 105 - ".handle"
Cohesion: 0.08
Nodes (11): 3. Browser login with CSRF, What happens on a bad CSRF token, Cookie, CookieAndSessionContractTest, RequestAttributesTest, CsrfMiddleware, SessionConfig, SessionMiddleware (+3 more)

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 107 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (11): CaffeineCacheServiceProvider, OutboxServiceProvider, JacksonJsonServiceProvider, MailServiceProvider, McpServiceProvider, McpServiceProviderTest, DbPoolStats, ObservabilityServiceProvider (+3 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - ".handle"
Cohesion: 0.18
Nodes (6): JWT adapter, Revocable API tokens, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest

### Community 118 - "steps"
Cohesion: 0.07
Nodes (29): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+21 more)

### Community 122 - "with"
Cohesion: 0.05
Nodes (49): GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, jobs, native, release, templates (+41 more)

### Community 124 - "Docker Compose"
Cohesion: 0.09
Nodes (17): AppServiceProvider, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration (+9 more)

### Community 125 - ".of"
Cohesion: 0.13
Nodes (10): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), Queue Module, Reliability, Job (+2 more)

### Community 126 - ".output"
Cohesion: 0.06
Nodes (3): JavelinCli, ModuleManager, ConsoleOutput

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 129 - "OpenTelemetryTracerTest.java"
Cohesion: 0.06
Nodes (9): Endpoints, Health checks, Metrics, Observability Module, Tracing, NoopTracer, OpenTelemetryTracer, Tracer (+1 more)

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

### Community 138 - "Deployment Module"
Cohesion: 0.15
Nodes (12): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+4 more)

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "CommandRegistry"
Cohesion: 0.15
Nodes (8): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry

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
Cohesion: 0.16
Nodes (8): Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD, ChannelInitializer<SocketChannel>

### Community 152 - "io.javelin.core.queue.Job"
Cohesion: 0.23
Nodes (3): QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 154 - "TaskDefinition"
Cohesion: 0.13
Nodes (7): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest, SchedulerLock

### Community 156 - ".Handle"
Cohesion: 0.21
Nodes (3): HttpResilienceTest, Fixture, Handler

### Community 157 - "RabbitMqQueue"
Cohesion: 0.17
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 158 - "Override"
Cohesion: 0.22
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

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
Cohesion: 0.18
Nodes (3): DatabaseApiTokenStore, Parsed, DatabaseApiTokenStoreTest

### Community 166 - "server"
Cohesion: 0.22
Nodes (9): server, host, idle_timeout_seconds, port, request_timeout_seconds, static_after_routes, static_cache_immutable, static_cache_seconds (+1 more)

### Community 167 - "ProjectLauncher"
Cohesion: 0.23
Nodes (4): ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.11
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 171 - "io.javelin.core.QueryBuilder"
Cohesion: 0.17
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 174 - "DefaultValidator"
Cohesion: 0.18
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - "Handle"
Cohesion: 0.20
Nodes (4): Example, Javelin Support, Public API, Handle

### Community 178 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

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
Cohesion: 0.17
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "ContainerTest"
Cohesion: 0.20
Nodes (8): ContainerTest, Alpha, Ambiguous, CircularA, CircularB, Failing, Service, Zeta

### Community 187 - ".handle"
Cohesion: 0.11
Nodes (4): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, CorsConfig, CorsMiddleware

### Community 190 - "AI chatbot with an OpenAI-compatible API"
Cohesion: 0.29
Nodes (7): 1. Pick a provider, 2. Configure the client, 3. Add a chat service, 5. Add the page, 6. Guardrails that matter, 7. Test it, AI chatbot with an OpenAI-compatible API

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 194 - "JSON Jackson Module"
Cohesion: 0.33
Nodes (5): API, Backward compatibility, Configuration, JSON Jackson Module, Registration

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 199 - "NettyHttpServerIntegrationTest"
Cohesion: 0.20
Nodes (4): HttpTimeoutConfig, HttpTimeoutConfigTest, NettyHttpServerIntegrationTest, RunningServer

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

### Community 204 - "Using Kotlin in your app"
Cohesion: 0.25
Nodes (8): 1. Requirements, 2. Add Kotlin to a generated app, 3. Routes and middleware are just lambdas, 4. Providers are plain classes, 6. Nullability, 7. Test it, Not yet supported, Using Kotlin in your app

### Community 205 - "io.javelin.core.Response"
Cohesion: 0.10
Nodes (7): ConfigurableExceptionHandler, ErrorPageResolver, FileErrorPageResolver, IdempotencyMiddleware, SecureHeadersMiddleware, SessionAuthMiddleware, SessionPrincipalResolver

### Community 206 - "security"
Cohesion: 0.15
Nodes (13): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+5 more)

### Community 207 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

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

### Community 215 - "YamlConfig"
Cohesion: 0.08
Nodes (13): Config interface methods, ConfigServiceProvider, Environment expression resolution, YamlConfig, ConfigServiceProvider, DotenvEnv, Entry, EnvSecretProvider (+5 more)

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - "Collection"
Cohesion: 0.17
Nodes (12): Collection, Conditional chaining and debugging, Converting to Map, Creating collections, Flatten, Partition, Plucking and grouping, Querying (+4 more)

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 221 - "Json"
Cohesion: 0.17
Nodes (3): Json, Json, JsonMapper

### Community 225 - "JdbcDatabaseServiceProvider"
Cohesion: 0.16
Nodes (4): DatabaseManager, JdbcDatabaseServiceProvider, NoopLogger, JdbcDatabaseServiceProviderTest

### Community 226 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 233 - "CliException"
Cohesion: 0.07
Nodes (10): CliException, GenerateCommandSupport, MakeJobCommand, MakeMiddlewareCommand, MakeMigrationCommand, MakeModuleCommand, MakeProviderCommand, FileGenerator (+2 more)

### Community 234 - ".load"
Cohesion: 0.11
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 235 - "inputs"
Cohesion: 0.20
Nodes (10): description, required, type, confirm, version, workflow_dispatch, description, required (+2 more)

### Community 237 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

### Community 239 - ".registersWorkspaceDefaultsAndLoadsValidationRulesOnBoot"
Cohesion: 0.33
Nodes (3): JavelinStarterServiceProviderTest, TestConfig, TestEnv

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Mail Module"
Cohesion: 0.17
Nodes (10): Address validation, Configuration, Mail Module, Queued delivery and failures, Test transport, 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP (+2 more)

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 250 - "PebbleViewExtensions"
Cohesion: 0.06
Nodes (16): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider (+8 more)

### Community 251 - "Security"
Cohesion: 0.10
Nodes (15): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, 1. Disks and cache are configured explicitly, 2. Write and read files (+7 more)

### Community 252 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 253 - "with"
Cohesion: 0.22
Nodes (9): with, cache, distribution, gpg-passphrase, gpg-private-key, java-version, server-id, server-password (+1 more)

### Community 254 - "EventServiceProvider"
Cohesion: 0.14
Nodes (14): Developer API, Errors, Events Module, Queued listeners, Service provider, Transactional outbox, 1. Configure, 2. Schedule tasks (+6 more)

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
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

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

### Community 270 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, INPUT_CONFIRM, INPUT_MODULES, INPUT_VERSION, MAVEN_GPG_PASSPHRASE, env

### Community 271 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 272 - "Distributing providers"
Cohesion: 0.33
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database JDBC Module"
Cohesion: 0.17
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 278 - "Response"
Cohesion: 0.06
Nodes (10): Core interfaces you can implement, DefaultExceptionHandler, HtmlResponse, JsonResponse, RedirectResponse, Response, ValidationErrors, View (+2 more)

### Community 280 - "ProductionValidator"
Cohesion: 0.25
Nodes (3): deploy:validate — Check production configuration, Production validation, ProductionValidator

### Community 281 - "io.javelin.core.ServiceProvider"
Cohesion: 0.05
Nodes (32): TrustedProxyResolver, Bearer authentication, CORS, CSRF, HSTS and CSP, PasswordHasher, RequestSizeLimitMiddleware, SecureHeadersMiddleware (+24 more)

### Community 284 - "Application"
Cohesion: 0.08
Nodes (9): JavelinConsole, Application profile, JavelinConsole, RouteListCommand, ServeCommand, Application, DevProfileMiddleware, ProfileWiringTest (+1 more)

### Community 286 - "steps"
Cohesion: 0.33
Nodes (6): steps, if, name, run, shell, uses

### Community 289 - ".resolve"
Cohesion: 0.17
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 290 - "Exception Module"
Cohesion: 0.33
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 292 - "include_dependencies"
Cohesion: 0.40
Nodes (5): default, description, required, type, include_dependencies

### Community 296 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (14): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, NativeImageConfigTest, DefaultExceptionHandlerTest, HttpKernelTest, ResponseTest (+6 more)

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
Cohesion: 0.18
Nodes (4): MemoryRateLimitStore, Bucket, MemoryRateLimitStoreTest, MutableClock

### Community 308 - "Ai"
Cohesion: 0.40
Nodes (5): Ai, Conditional configuration, Non-streaming chat, Streaming chat, Unit tests

### Community 310 - ".adapterFor"
Cohesion: 0.20
Nodes (3): HttpServerDriverProviderTest, DriverConfig, DriverEnv

### Community 312 - "MetricsRegistry"
Cohesion: 0.07
Nodes (11): Health, HealthIndicator, HealthRegistry, MetricsRegistry, Observability, ObservabilityConfig, ObservabilityMiddleware, RuntimeSnapshot (+3 more)

### Community 314 - "QueryBuilder"
Cohesion: 0.14
Nodes (3): QueryBuilder, Condition, Order

### Community 315 - "Input"
Cohesion: 0.40
Nodes (5): Creating input, Input, Reading values, Transformation, Validation

### Community 319 - "Database Queue Module"
Cohesion: 0.40
Nodes (4): Behavior, Configuration, Database Queue Module, Programmatic use

### Community 323 - "Reliable background jobs"
Cohesion: 0.29
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 325 - "UpdateCommand"
Cohesion: 0.12
Nodes (5): DeployNativeConfigCommand, ScheduleRunCommand, UpdateCommand, VersionCommand, Provider

### Community 326 - "Production deployment"
Cohesion: 0.14
Nodes (12): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment, 1. Unit-test framework pieces directly (+4 more)

### Community 328 - "Core Module"
Cohesion: 0.06
Nodes (31): Config, Core Module, Database, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel (+23 more)

### Community 333 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 335 - "Queue NATS Module"
Cohesion: 0.50
Nodes (4): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module

### Community 337 - ".shutdown"
Cohesion: 0.18
Nodes (9): Application, Container, Container, Worker, Configuration, Dispatching to queues, Reliability, Scheduler Module (+1 more)

### Community 338 - "Pattern Reference"
Cohesion: 0.50
Nodes (4): Checklist for new modules, Module type matrix, Pattern Reference, Standard service provider template

### Community 340 - "HTTP Netty Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 341 - "HTTP Undertow Module"
Cohesion: 0.67
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

### Community 342 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 344 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 346 - "Status"
Cohesion: 0.67
Nodes (3): Status, DRAFT, PUBLISHED

## Knowledge Gaps
- **24 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1378 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **142 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `ServiceProvider`, `Override`, `path`, `AppProfile`, `io.javelin.core.ServiceProvider`, `objects`, `JdkHttpServer.java`, `map`, `Container`, `io.javelin.core.Config`, `.adapterFor`, `Javelin.java`, `path`, `.shutdown`, `YamlConfig`, `CommandContext`, `ServiceProvider`, `.register`, `.load`, `ApplicationTest`, `io.javelin.core.Application`, `.registersWorkspaceDefaultsAndLoadsValidationRulesOnBoot`, `.output`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.14532019704433496 - nodes in this community are weakly interconnected._
- **Why does `Database` connect `Model` to `Override`, `Middleware`, `JdbcDatabase.java`, `JdbcDatabase`, `.run`, `Database JDBC Module`, `Response`, `Override`, `MigrationRunner`, `DatabaseApiTokenStore`, `objects`, `map`, `Override`, `Javelin.java`, `Database Queue Module`, `path`, `.ignoresKotlinDefaultArgumentMarkerOverloads`, `Core Module`, `DatabaseQueue`, `.select`, `.shutdown`, `.increment`, `.handle`, `EventServiceProvider`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.09302325581395349 - nodes in this community are weakly interconnected._
- **Why does `RecordingLogger` connect `SqlTimer` to `io.javelin.core.StructuredLogger`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.11954022988505747 - nodes in this community are weakly interconnected._