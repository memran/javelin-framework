# Graph Report - javelin-framework  (2026-12-07)

## Corpus Check
- 574 files · ~157,231 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5943 nodes · 15076 edges · 340 communities (196 shown, 144 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 2162 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `533ccfc8`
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
- ServiceProvider
- CLI Reference
- Date
- MemoryApiTokenStore
- GenerateCommandSupport
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- .handle
- Validation
- NettyHttpServer
- io.javelin.core.ServiceProvider
- MigrationRunner
- Application.java
- JdkHttpServerIntegrationTest
- CapturingQueue
- Support Module
- DefaultValidator
- .withAttribute
- Input
- app.yaml
- XFileDisk
- Container
- Console Module
- BcryptStrategy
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
- jobs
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
- com.fasterxml.jackson.databind.ObjectMapper
- .stringify
- YamlConfig
- Env
- MultipartData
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
- .handle
- io.javelin.core.Application
- install.sh script
- install.ps1
- ScheduledTask
- Security Module
- Slf4jLogger
- steps
- Config
- with
- NatsQueue.java
- Provider Loader Module
- CaffeineCache
- .run
- Tracer
- Installation Guide
- Application
- db
- SupportUtilitiesTest
- dev.mjs
- .measure
- depends_on
- healthcheck
- RetryPolicy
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
- locale
- .sustainsLoopbackThroughputThroughTheJdkAdapter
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
- DefaultValidator
- queue
- JwtTokenResolverTest
- .manager
- Deployment Module
- ValkeyCache
- CircuitBreaker
- primary
- log
- Logger
- ContainerTest
- .handle
- RecordingLogger
- GraalvmConfigGenerator
- tutorials/README.md
- MailMessage
- Production Performance Tuning
- database
- Obj
- Override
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
- io.javelin.core.Env
- scheduler
- ConsoleKernel
- scheduler
- CronExpression
- Config
- CapturingQueue
- PasswordHashStrategy
- SystemdUnit
- .rollbackCommandReplaysYamlDownStatements
- JdbcDatabaseServiceProvider
- Database CRUD, step by step
- otel-collector
- StubSession
- MailManager
- ProviderInstallCommand
- Session
- DatabaseExecutionHistory
- .instance
- .application
- WorkspaceAgeRule
- MigrateCommand
- AdultAgeRule
- native
- steps
- .register
- Config
- VersionCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Sending mail
- mail
- mail
- PebbleViewExtensions
- AI Commands
- env
- .database
- observability
- MailMessage
- templates
- session
- on
- CommandContext
- Deployment
- provider
- Full Worked Example
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- Files and caching
- ProviderRegistryTest
- Distributing providers
- ProviderVersion
- .load
- server
- Database JDBC Module
- ModuleManager
- need_command
- JacksonJsonServiceProvider.java
- HttpServerAdapter
- InMemorySchedulerLock
- JdkHttpServer
- ProductionValidator
- ConsoleOutput
- Agent Guide
- .resolve
- Exception Module
- Console Command Lifecycle
- ProviderListCommand
- Production deployment
- Json.java
- StubSession
- DbIdentifiers
- HTTP Common Module
- migrate — Run pending migrations
- Operator
- JavelinVersion
- .increment
- MemoryRateLimitStore
- Using Kotlin in your app
- TestConfig
- TestConfig
- Config
- Javelin Docs
- InMemoryCache
- .handle
- Docker Compose
- ModuleCatalog
- .run
- Config
- .tryLock
- Reliable background jobs
- AdultAgeRule
- EventServiceProvider
- Config Module
- LimitedInputStream
- Pbdkdf2Strategy
- ValidationRuleRegistry
- SchedulerLock
- Testing your app
- .read
- .shutdown
- .selectsTheSameConstructorWhenSeveralHaveTheSameArity
- Queue NATS Module
- NoopLogger
- .composerViewAndQueueDispatch
- Generator Helpers
- CircularA
- FileErrorPageResolver
- DemoScheduleJob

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
- `Router` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `Routes` --references--> `Router`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/Router.java
- `ProviderLoader` --references--> `ProviderLoader`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/ProviderLoader.java
- `Notes` --references--> `ServiceProvider`  [INFERRED]
  docs/modules/core.md → modules/javelin-core/src/main/java/io/javelin/core/ServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java

## Import Cycles
- None detected.

## Communities (340 total, 144 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.13
Nodes (8): ProviderSorter, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider, ThirdProvider

### Community 2 - "Disk"
Cohesion: 0.10
Nodes (5): Disk, StorageManager, StoredFile, Storage, StorageTest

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
Cohesion: 0.09
Nodes (9): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, DefaultExceptionHandlerTest, ResponseTest, StaticAssetResolverTest, CorsAndCsrfTest (+1 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.18
Nodes (5): HttpAdapterConfig, StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.18
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.04
Nodes (20): BenchCommand, ConfigCacheCommand, DeployNativeConfigCommand, DeployServiceCommand, DeployValidateCommand, DevCommand, DockerCommand, DoctorCommand (+12 more)

### Community 22 - "Override"
Cohesion: 0.15
Nodes (4): DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.06
Nodes (14): Behavior, Configuration, Database Queue Module, Programmatic use, Database, Model, ModelTest, CastedArticle (+6 more)

### Community 25 - "ServiceProvider"
Cohesion: 0.11
Nodes (13): Checklist for new modules, Module type matrix, Pattern Reference, Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, Standard service provider template, The ServiceProvider Contract, ConfigServiceProvider (+5 more)

### Community 26 - "CLI Reference"
Cohesion: 0.05
Nodes (42): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, Config, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata (+34 more)

### Community 28 - "MemoryApiTokenStore"
Cohesion: 0.09
Nodes (8): ApiTokenResolver, ApiTokenStore, CreatedToken, MemoryApiTokenStore, Entry, Parsed, MemoryApiTokenStoreTest, MutableClock

### Community 29 - "GenerateCommandSupport"
Cohesion: 0.06
Nodes (9): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand (+1 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 34 - "NettyHttpServer"
Cohesion: 0.17
Nodes (3): ExceptionConfig, NettyHttpServer, UndertowHttpServer

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.07
Nodes (22): Secret providers, CSRF, Session authentication, CaffeineCacheServiceProvider, SecretsServiceProvider, ExceptionHandlerServiceProvider, HttpDriverConfig, StaticFallbackConfig (+14 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.10
Nodes (10): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationDialects, MigrationRunner, MigrationFile (+2 more)

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.09
Nodes (13): Notes, 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, 7. Secrets, Build a secure web app and API (+5 more)

### Community 42 - ".withAttribute"
Cohesion: 0.12
Nodes (7): Bearer authentication and authorization, Middleware, RequiresAuthenticationMiddleware, CookieAndSessionContractTest, RequestAttributesTest, AuthorizationMiddlewareTest, SessionAuthMiddlewareTest

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "XFileDisk"
Cohesion: 0.06
Nodes (12): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, InMemoryFileRecorder, StorageConfig (+4 more)

### Community 48 - "Container"
Cohesion: 0.16
Nodes (3): Container, Binding, InstanceService

### Community 49 - "Console Module"
Cohesion: 0.13
Nodes (12): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+4 more)

### Community 51 - "docker-app.yaml"
Cohesion: 0.11
Nodes (18): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+10 more)

### Community 52 - "with"
Cohesion: 0.07
Nodes (34): runs-on, steps, strategy, jobs, cli-e2e, native-cli, verify, os (+26 more)

### Community 53 - "Javelin Framework"
Cohesion: 0.07
Nodes (27): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, CLI, Create a workspace, Database (+19 more)

### Community 54 - "io.javelin.core.Config"
Cohesion: 0.09
Nodes (8): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, JacksonJsonConfig

### Community 55 - "Application Flow"
Cohesion: 0.18
Nodes (11): Application Flow, Configuration Resolution, Container Resolution, Content Negotiation on 404, Error Handling, HTTP Request Lifecycle, HttpKernel Dispatch (Step 4 detailed), Lifecycle Diagram (Full) (+3 more)

### Community 56 - ".text"
Cohesion: 0.10
Nodes (10): Router, ResolvedRoute, HttpKernelTest, RouterTest, CorePerformanceRegressionTest, DeepService, FactoryService, LeafService (+2 more)

### Community 57 - "Route"
Cohesion: 0.07
Nodes (24): make:middleware — Generate middleware, Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache), Implementing a Core Interface, Route, RouteHandler, Router, Routes (+16 more)

### Community 58 - "Override"
Cohesion: 0.20
Nodes (3): MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.06
Nodes (31): Main, Boot Sequence, Phase 1: Entry Point, Phase 2: Boot, Phase 3: Dispatch, System property overrides, Adding to the hardcoded provider list, Integrating with Starter (+23 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (11): IdempotencyMiddleware, IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry (+3 more)

### Community 61 - "HealthRegistry"
Cohesion: 0.09
Nodes (9): Health, HealthIndicator, HealthRegistry, MetricsRegistry, Observability, ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest (+1 more)

### Community 62 - "JobQueue"
Cohesion: 0.07
Nodes (12): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`) (+4 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 65 - "Agent Notes"
Cohesion: 0.13
Nodes (14): Agent Notes, Architect Guidelines, Architecture Intent, Coding Principles, Current MVP Boundaries, Do, Do / Don’t, Don’t (+6 more)

### Community 66 - ".write"
Cohesion: 0.13
Nodes (4): GeneratorSupport, MakeControllerCommand, MakeModelCommand, MakeProviderCommand

### Community 70 - ".resolve"
Cohesion: 0.16
Nodes (4): ProxyAddressMatcher, ProxyNetwork, TrustedProxyResolver, TrustedProxyResolverTest

### Community 71 - "Response"
Cohesion: 0.05
Nodes (9): DefaultExceptionHandler, JsonResponse, Next, RedirectResponse, Response, SecurityResponses, RequestLoggingMiddlewareTest, RequestSizeLimitMiddleware (+1 more)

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

### Community 81 - "Module Authoring"
Cohesion: 0.07
Nodes (28): Adding Tests, Adding the module to the parent POM, `bind(A, B)` — reusable factory, Binding Strategies, Config-Driven Modules, Config-List Provider Loading, Creating a New Interface, Creating your own facade (+20 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - ".pruneDeletesOnlyOldPublishedRows"
Cohesion: 0.18
Nodes (5): Outbox, OutboxRelay, OutboxTest, FakeDatabase, OrderPlaced

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 86 - "Handle"
Cohesion: 0.10
Nodes (6): 3. Browser login with CSRF, What happens on a bad CSRF token, Ai, Handle, Message, Reply

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.12
Nodes (3): QueryBuilder, RecordingDatabase, RecordingQueryBuilder

### Community 89 - "HtmlResponse"
Cohesion: 0.14
Nodes (6): HtmlResponse, ValidationErrors, View, ViewRenderer, ValidationErrorsTest, ViewTest

### Community 90 - "Quick Start"
Cohesion: 0.15
Nodes (13): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+5 more)

### Community 91 - "build-docs-site.py"
Cohesion: 0.18
Nodes (12): blurb_of(), collect_pages(), convert_links(), convert_page(), crumb(), main(), order_key(), render_page() (+4 more)

### Community 92 - "com.fasterxml.jackson.databind.ObjectMapper"
Cohesion: 0.11
Nodes (9): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, DefaultJsonMapper, JsonMapper (+1 more)

### Community 96 - "MultipartData"
Cohesion: 0.06
Nodes (10): HomeController, UserController, ExceptionHandler, HttpKernel, Request, MultipartData, PartDisposition, UploadedFile (+2 more)

### Community 97 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.12
Nodes (6): DefaultEventDispatcher, EventDispatcher, EventListener, Events, EventDispatcherTest, UserRegistered

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.22
Nodes (4): ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory, SchedulerConfig

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.20
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 107 - ".handle"
Cohesion: 0.24
Nodes (4): RateLimitMiddleware, RateLimitStore, RateLimitMiddleware, RateLimitStore

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (12): web, Developer API, OutboxServiceProvider, MailServiceProvider, McpServiceProvider, McpServiceProviderTest, DbPoolStats, ObservabilityServiceProvider (+4 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - "Security Module"
Cohesion: 0.13
Nodes (15): Bearer authentication, CORS, HSTS and CSP, IdempotencyMiddleware, IdempotencyStore, JWT adapter, PasswordHasher, RequestSizeLimitMiddleware (+7 more)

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

### Community 128 - ".run"
Cohesion: 0.17
Nodes (3): MakeMigrationCommand, FileGenerator, TemplateEngine

### Community 129 - "Tracer"
Cohesion: 0.06
Nodes (9): Endpoints, Health checks, Metrics, Observability Module, Tracing, NoopTracer, OpenTelemetryTracer, Tracer (+1 more)

### Community 130 - "Installation Guide"
Cohesion: 0.17
Nodes (12): 1. Requirements, 2. Install the `javelin` CLI, 3. Framework dependencies, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+4 more)

### Community 131 - "Application"
Cohesion: 0.05
Nodes (17): JavelinConsole, Application Profile, Programmatic use, Selecting the profile, What changes, Application profile, JavelinConsole, RouteListCommand (+9 more)

### Community 132 - "db"
Cohesion: 0.25
Nodes (8): environment, image, restart, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER, db

### Community 133 - "SupportUtilitiesTest"
Cohesion: 0.31
Nodes (3): SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - "RetryPolicy"
Cohesion: 0.08
Nodes (17): make:job — Generate a queued job, Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), Queue Module, Reliability (+9 more)

### Community 139 - "TestConfig"
Cohesion: 0.24
Nodes (3): BillingProvider, CoreProvider, TestConfig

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
Cohesion: 0.11
Nodes (18): Architecture, Container (DI), Core Abstractions, Core owns contracts; adapters implement them, Guiding Principles, Key Design Decisions, Layer 0 — Foundation, Layer 1 — Contracts (+10 more)

### Community 148 - "ScheduleSpec"
Cohesion: 0.15
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 150 - ".sustainsLoopbackThroughputThroughTheJdkAdapter"
Cohesion: 0.22
Nodes (3): HttpThroughputRegressionTest, PerformanceReport, Measurement

### Community 154 - "TaskDefinition"
Cohesion: 0.20
Nodes (5): Scheduler, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 156 - ".Handle"
Cohesion: 0.15
Nodes (4): Http, HttpResilienceTest, Fixture, Handler

### Community 157 - "RabbitMqQueue"
Cohesion: 0.18
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 158 - ".header"
Cohesion: 0.09
Nodes (4): RequestLoggingMiddleware, CorsConfig, CorsMiddleware, CsrfMiddleware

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
Cohesion: 0.16
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 166 - "server"
Cohesion: 0.22
Nodes (9): server, host, idle_timeout_seconds, port, request_timeout_seconds, static_after_routes, static_cache_immutable, static_cache_seconds (+1 more)

### Community 167 - "ProjectLauncher"
Cohesion: 0.23
Nodes (4): ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.12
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
Cohesion: 0.17
Nodes (11): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+3 more)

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
Cohesion: 0.20
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "ContainerTest"
Cohesion: 0.20
Nodes (8): 5. Container auto-wiring and default arguments, ContainerTest, CloseableResource, DefaultConstructorMarker, Dependency, Failing, KotlinLike, Service

### Community 186 - ".handle"
Cohesion: 0.15
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 191 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 194 - "Override"
Cohesion: 0.22
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "Core Module"
Cohesion: 0.11
Nodes (18): Config, Core Module, Database, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel (+10 more)

### Community 203 - "SqlTimer"
Cohesion: 0.24
Nodes (3): QueryTimingConfig, SqlTimer, SqlTimerTest

### Community 205 - "Mail Module"
Cohesion: 0.20
Nodes (7): Address validation, Configuration, Logging, Mail Module, Queued delivery and failures, Test transport, MailSubmissionLogger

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

### Community 215 - "io.javelin.core.Env"
Cohesion: 0.24
Nodes (3): EnvSecretProvider, TypeReference<>, TypeReference<>

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - "ConsoleKernel"
Cohesion: 0.25
Nodes (3): CommandRegistry, CommandRegistry, ConsoleKernel

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 219 - "CronExpression"
Cohesion: 0.19
Nodes (6): Configuration, Developer API, Dispatching to queues, Scheduler Module, Schedules, CronExpression

### Community 221 - "CapturingQueue"
Cohesion: 0.23
Nodes (3): QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 222 - "PasswordHashStrategy"
Cohesion: 0.24
Nodes (3): Password hashing, PasswordHasher, PasswordHashStrategy

### Community 224 - ".rollbackCommandReplaysYamlDownStatements"
Cohesion: 0.31
Nodes (3): MigrationCommandTest, Env, RecordingDatabase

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
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 231 - "Session"
Cohesion: 0.05
Nodes (11): Cookies and sessions, Cookie-backed sessions, Cookie, Session, SessionStore, StubSession, InMemorySessionStore, MemorySession (+3 more)

### Community 233 - ".instance"
Cohesion: 0.15
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 244 - "io.javelin.core.Request"
Cohesion: 0.10
Nodes (8): AutomationExampleController, BackendController, QueueExampleController, SecurityExampleController, StorageExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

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

### Community 250 - "PebbleViewExtensions"
Cohesion: 0.07
Nodes (16): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider (+8 more)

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
Cohesion: 0.13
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
Cohesion: 0.06
Nodes (15): AbstractCommand, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand, MigrateCommand (+7 more)

### Community 261 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 262 - "provider"
Cohesion: 0.40
Nodes (5): provider, directory, disabled, enabled, strict

### Community 264 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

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
Cohesion: 0.25
Nodes (6): 1. Disks and cache are configured explicitly, 2. Write and read files, 4. S3 or MinIO, 5. Caching, Files and caching, Notes

### Community 272 - "Distributing providers"
Cohesion: 0.33
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 275 - ".load"
Cohesion: 0.31
Nodes (3): DotenvEnv, Entry, DotenvEnvTest

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database JDBC Module"
Cohesion: 0.17
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 281 - "HttpServerAdapter"
Cohesion: 0.06
Nodes (20): HttpServerAdapter, HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Behavior (+12 more)

### Community 285 - "ProductionValidator"
Cohesion: 0.25
Nodes (3): deploy:validate — Check production configuration, Production validation, ProductionValidator

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 290 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "Console Command Lifecycle"
Cohesion: 0.33
Nodes (6): CLI Dispatch, Console Command Lifecycle, Dev Command (Development), Generator Commands, Migration Commands, Serve Command (Production)

### Community 293 - "Production deployment"
Cohesion: 0.29
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 298 - "HTTP Common Module"
Cohesion: 0.20
Nodes (8): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, TrustedProxyResolver, Trusted proxy configuration, EtagStats

### Community 299 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 300 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 303 - "MemoryRateLimitStore"
Cohesion: 0.18
Nodes (4): MemoryRateLimitStore, Bucket, MemoryRateLimitStoreTest, MutableClock

### Community 305 - "Using Kotlin in your app"
Cohesion: 0.25
Nodes (8): 1. Requirements, 2. Add Kotlin to a generated app, 3. Routes and middleware are just lambdas, 4. Providers are plain classes, 6. Nullability, 7. Test it, Not yet supported, Using Kotlin in your app

### Community 310 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 312 - ".handle"
Cohesion: 0.14
Nodes (7): 3. Private downloads, RowMapper, SessionAuthMiddleware, SessionPrincipalResolver, AuthenticatedDownloadPolicy, DownloadPolicy, Features

### Community 313 - "Docker Compose"
Cohesion: 0.11
Nodes (17): AppServiceProvider, Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration (+9 more)

### Community 318 - "Reliable background jobs"
Cohesion: 0.33
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 320 - "EventServiceProvider"
Cohesion: 0.15
Nodes (14): Developer API, Errors, Events Module, Queued listeners, Service provider, Transactional outbox, 1. Configure, 2. Schedule tasks (+6 more)

### Community 321 - "Config Module"
Cohesion: 0.29
Nodes (7): Config interface methods, Config Module, ConfigServiceProvider, DotenvEnv, Environment expression resolution, Notes, YamlConfig

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 328 - ".shutdown"
Cohesion: 0.33
Nodes (5): Application, Container, Container, Worker, Reliability

### Community 329 - ".selectsTheSameConstructorWhenSeveralHaveTheSameArity"
Cohesion: 0.40
Nodes (3): Alpha, Ambiguous, Zeta

### Community 330 - "Queue NATS Module"
Cohesion: 0.40
Nodes (4): NatsQueue, NatsQueueServiceProvider, Notes, Queue NATS Module

### Community 333 - "Generator Helpers"
Cohesion: 0.50
Nodes (4): FileGenerator, Generator Helpers, Names, TemplateEngine

## Knowledge Gaps
- **24 isolated node(s):** `DEV`, `PROD`, `API`, `MINIMAL`, `SAAS` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1340 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **144 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `ServiceProvider`, `CommandContext`, `HttpServerAdapter`, `ServiceProvider`, `ConsoleOutput`, `io.javelin.core.ServiceProvider`, `Application.java`, `assertequals`, `Container`, `io.javelin.core.Config`, `Javelin.java`, `path`, `.shutdown`, `.rollbackCommandReplaysYamlDownStatements`, `ApplicationTest`, `.instance`, `.application`, `io.javelin.core.Application`, `.register`, `optional`, `.output`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **What connects `DEV`, `PROD`, `API` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._
- **Why does `Database` connect `Model` to `CommandContext`, `JdbcDatabase`, `Architecture`, `.lookup`, `Database JDBC Module`, `Override`, `MigrationRunner`, `DatabaseApiTokenStore`, `assertequals`, `.increment`, `Route`, `Override`, `Javelin.java`, `.run`, `EventServiceProvider`, `Core Module`, `DatabaseQueue`, `list`, `QueryBuilder`, `CronExpression`, `.rollbackCommandReplaysYamlDownStatements`, `Database CRUD, step by step`, `.handle`, `Security Module`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.1024390243902439 - nodes in this community are weakly interconnected._
- **Should `McpServer` be split into smaller, more focused modules?**
  _Cohesion score 0.09797979797979799 - nodes in this community are weakly interconnected._
- **Should `Collection` be split into smaller, more focused modules?**
  _Cohesion score 0.05505952380952381 - nodes in this community are weakly interconnected._