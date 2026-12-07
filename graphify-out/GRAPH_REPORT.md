# Graph Report - javelin-framework  (2026-12-07)

## Corpus Check
- 550 files · ~146,771 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5665 nodes · 14165 edges · 323 communities (191 shown, 132 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1998 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4bbd17d9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ServiceProvider
- Disk
- Override
- .run
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- org.junit.jupiter.api.Test
- StaticAssetResolver
- .from
- path
- ProfileConfig
- Override
- Model
- locale
- CLI Reference
- Date
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- GenerateCommandSupport
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- ModuleManager
- Validation
- JdkHttpServer.java
- io.javelin.core.ServiceProvider
- MigrationRunner
- .ok
- JdkHttpServerIntegrationTest
- io.javelin.core.queue.Job
- Support Module
- DefaultValidator
- Middleware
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
- .text
- Route
- Override
- Javelin.java
- MemoryIdempotencyStore
- MetricsRegistry
- JobQueue
- pebble
- docs/README.md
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
- ContainerTest
- otel-collector-config.yml
- Str
- DefaultValidator
- environment
- QueryBuilder
- HealthRegistry
- Quick Start
- build-docs-site.py
- Json
- .stringify
- .load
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
- YamlConfig
- Tracer
- Installation Guide
- ApplicationTest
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
- .lookup
- ScheduleSpec
- CorePerformanceRegressionTest
- .metricsResponse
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
- DeveloperWorkflowTest
- server
- ProjectLauncher
- MapConfig
- CliException.java
- Cache
- private
- .run
- ViewRenderer
- queue
- .resolve
- .manager
- Deployment Module
- ValkeyCache
- JavelinViewExtension
- primary
- log
- Logger
- SmtpTransport.java
- .handle
- io.javelin.core.Env
- GraalvmConfigGenerator
- Queue Adapters
- .of
- Application
- database
- Obj
- CapturingQueue
- Override
- session
- objects
- Arr
- NettyHttpServerIntegrationTest
- CliOutputTest
- security
- Full Worked Example
- PebbleViewRenderer
- CorePerformanceRegressionTest
- Mail Module
- security
- arraylist
- cache
- aggregate-performance.py
- cors
- cache
- Cache Module
- .handle
- scheduler
- Request
- scheduler
- CronExpression
- Config
- io.pebbletemplates.pebble.extension.Filter
- .login
- SystemdUnit
- RecordingLogger
- io.javelin.core.Database
- Database CRUD, step by step
- otel-collector
- .handle
- MailManager
- ProviderInstallCommand
- Session
- Docker Compose
- .instance
- TestConfig
- ProviderLoaderTest
- MigrateCommand
- AdultAgeRule
- native
- steps
- JSON Jackson Module
- Config
- UpdateCommand
- io.javelin.core.Request
- errors
- PrometheusText
- Sending mail
- mail
- mail
- PebbleViewExtensions
- Javelin CLI
- env
- .database
- observability
- MailMessage
- templates
- session
- on
- path
- Production Performance Tuning
- provider
- TestMailTransport
- io.github.memran:javelin-bom
- io.github.memran:javelin-parent
- cors
- errors
- observability
- Storage Module
- ProviderRegistryTest
- Distributing providers
- ProviderVersion
- Override
- server
- Database
- ModuleCatalog
- need_command
- UpdateCommand
- HttpServerAdapter
- InMemorySchedulerLock
- Files and caching
- .validate
- Observability Module
- Agent Guide
- .rollbackCommandReplaysYamlDownStatements
- Exception Module
- Application Flow
- ProviderListCommand
- Production deployment
- web.java
- LimitedInputStream
- DbIdentifiers
- JdbcDatabaseServiceProvider.java
- TransactionCallback
- Operator
- JavelinVersion
- Scheduler Module
- .handle
- OpenTelemetryTracer
- TestConfig
- Pattern Reference
- Javelin Docs
- NoopLogger
- HTTP Common Module
- Config
- AdultAgeRule
- Scheduling and events
- Core Module
- NoopTracer
- HTTP Netty Module
- Testing your app
- .read
- HTTP Undertow Module

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 63 edges
5. `CommandContext` - 54 edges
6. `Router` - 54 edges
7. `ServiceProvider` - 54 edges
8. `Database` - 49 edges
9. `Config` - 44 edges
10. `CLI Reference` - 44 edges

## Surprising Connections (you probably didn't know these)
- `SecureHeadersMiddleware` --references--> `SecurityServiceProvider`  [INFERRED]
  docs/modules/security.md → modules/javelin-security/src/main/java/io/javelin/security/SecurityServiceProvider.java
- `SecurityServiceProvider` --references--> `SecurityServiceProvider`  [INFERRED]
  docs/modules/security.md → modules/javelin-security/src/main/java/io/javelin/security/SecurityServiceProvider.java
- `RateLimitStore` --references--> `Database`  [INFERRED]
  docs/modules/security.md → modules/javelin-core/src/main/java/io/javelin/core/Database.java
- `Notes` --references--> `ValkeyCacheServiceProvider`  [INFERRED]
  docs/modules/cache.md → modules/javelin-cache-valkey/src/main/java/io/javelin/cache/valkey/ValkeyCacheServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java

## Import Cycles
- None detected.

## Communities (323 total, 132 thin omitted)

### Community 0 - "ServiceProvider"
Cohesion: 0.13
Nodes (9): ProviderSorter, ServiceProvider, ProviderSorterTest, CycleA, CycleB, FirstProvider, NeedsFirstProvider, SecondProvider (+1 more)

### Community 2 - "Disk"
Cohesion: 0.12
Nodes (5): Disk, StorageManager, StoredFile, Storage, StorageTest

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+26 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 13 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (14): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, NativeImageConfigTest, DefaultExceptionHandlerTest, HttpKernelTest, ResponseTest (+6 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.23
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.20
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.03
Nodes (35): AbstractCommand, CliException, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BenchCommand, BuildCommand (+27 more)

### Community 22 - "Override"
Cohesion: 0.15
Nodes (4): DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 24 - "Model"
Cohesion: 0.07
Nodes (13): Model, Model instance methods, Model overridable methods, Model static methods, 3. Generate the model, User, Model, ModelTest (+5 more)

### Community 26 - "CLI Reference"
Cohesion: 0.04
Nodes (49): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI, bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files (+41 more)

### Community 29 - "GenerateCommandSupport"
Cohesion: 0.06
Nodes (11): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand (+3 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 34 - "JdkHttpServer.java"
Cohesion: 0.14
Nodes (4): JdkHttpServer, RequestRejected, NettyHttpServer, UndertowHttpServer

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.06
Nodes (31): Secret providers, TrustedProxyResolver, CORS, CSRF, HSTS and CSP, PasswordHasher, RequestSizeLimitMiddleware, SecureHeadersMiddleware (+23 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.12
Nodes (9): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationRunner, MigrationFile, MigrationRecord (+1 more)

### Community 37 - ".ok"
Cohesion: 0.16
Nodes (6): AutomationExampleController, BackendController, QueueExampleController, UserRegisteredEvent, InvoiceJob, SendEmailJob

### Community 39 - "io.javelin.core.queue.Job"
Cohesion: 0.15
Nodes (4): Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.18
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 42 - "Middleware"
Cohesion: 0.05
Nodes (17): make:middleware — Generate middleware, Bearer authentication and authorization, Middleware, Bearer authentication, JWT adapter, Middleware, Next, Authenticated (+9 more)

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "XFileDisk"
Cohesion: 0.09
Nodes (5): InMemoryFileRecorder, StorageConfig, DiskConfig, StorageServiceProvider, XFileDisk

### Community 48 - "Container"
Cohesion: 0.17
Nodes (3): Why startup is fast, Container, Binding

### Community 49 - "Console Module"
Cohesion: 0.11
Nodes (16): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+8 more)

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
Cohesion: 0.10
Nodes (9): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ExceptionConfig, HttpAdapterConfig (+1 more)

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 56 - ".text"
Cohesion: 0.13
Nodes (4): Router, ResolvedRoute, Routes, RouterTest

### Community 57 - "Route"
Cohesion: 0.09
Nodes (17): Route, RouteHandler, Router, Routes, Routing, HttpMethod, DELETE, GET (+9 more)

### Community 58 - "Override"
Cohesion: 0.19
Nodes (3): MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.08
Nodes (23): Adding to the hardcoded provider list, Integrating with Starter, Provider registration order, Registration order matters, Default Service Providers, HTTP driver selection, Javelin, JavelinStarterServiceProvider (+15 more)

### Community 60 - "MemoryIdempotencyStore"
Cohesion: 0.12
Nodes (11): IdempotencyMiddleware, IdempotencyStore, Lookup, Hit, InProgress, Miss, MemoryIdempotencyStore, Entry (+3 more)

### Community 61 - "MetricsRegistry"
Cohesion: 0.15
Nodes (5): MetricsRegistry, ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest, TestConfig

### Community 62 - "JobQueue"
Cohesion: 0.08
Nodes (12): Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`), Valkey / Redis (`javelin-queue-valkey`) (+4 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 64 - "docs/README.md"
Cohesion: 0.15
Nodes (4): Config Module, DotenvEnv, Notes, Tutorials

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
Cohesion: 0.06
Nodes (8): HomeController, DefaultExceptionHandler, HtmlResponse, JsonResponse, RedirectResponse, Response, ValidationErrors, ViewTest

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

### Community 76 - "with"
Cohesion: 0.05
Nodes (44): GH_REPO, GH_TOKEN, GPG_PASSPHRASE, GPG_PRIVATE_KEY, asset, os, version, jobs (+36 more)

### Community 77 - "Override"
Cohesion: 0.16
Nodes (3): FakeDatabase, FakeQueryBuilder, MutableClock

### Community 81 - "Module Authoring"
Cohesion: 0.06
Nodes (31): Adding Tests, Adding the module to the parent POM, `bind(A, B)` — reusable factory, Binding Strategies, Config-Driven Modules, Config-List Provider Loading, Creating a New Interface, Creating your own facade (+23 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - "ContainerTest"
Cohesion: 0.16
Nodes (10): ContainerTest, Alpha, Ambiguous, CircularA, CircularB, CloseableResource, Dependency, Failing (+2 more)

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 86 - "DefaultValidator"
Cohesion: 0.09
Nodes (13): Notes, 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, 7. Secrets, Build a secure web app and API (+5 more)

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.08
Nodes (5): QueryBuilder, CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder

### Community 89 - "HealthRegistry"
Cohesion: 0.22
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 90 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 91 - "build-docs-site.py"
Cohesion: 0.18
Nodes (12): blurb_of(), collect_pages(), convert_links(), convert_page(), crumb(), main(), order_key(), render_page() (+4 more)

### Community 92 - "Json"
Cohesion: 0.22
Nodes (4): Json, Json, DefaultJsonMapper, JsonMapper

### Community 94 - ".load"
Cohesion: 0.08
Nodes (12): AppServiceProvider, Main, Phase 2: Boot, Startup Time, System property overrides, ConfigServiceProvider, How the generated app boots, ConfigServiceProvider (+4 more)

### Community 96 - "MultipartData"
Cohesion: 0.07
Nodes (5): MultipartData, PartDisposition, UploadedFile, RequestMultipartTest, File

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
Cohesion: 0.19
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (13): Developer API, 1. Configure, ValkeyCacheServiceProviderTest, JdbcDatabaseServiceProvider, EventServiceProvider, JacksonJsonServiceProvider, MailServiceProvider, DbPoolStats (+5 more)

### Community 109 - "install.sh script"
Cohesion: 0.42
Nodes (10): add_path(), check_dependencies(), detect_platform(), fail(), need_command(), remove_path(), resolve_version(), install.sh script (+2 more)

### Community 110 - "install.ps1"
Cohesion: 0.38
Nodes (3): Get-Platform(), Get-Tag(), Write-Fail()

### Community 114 - "Handle"
Cohesion: 0.06
Nodes (9): 3. Browser login with CSRF, What happens on a bad CSRF token, Ai, Handle, Message, Reply, Http, Handle (+1 more)

### Community 118 - "steps"
Cohesion: 0.07
Nodes (27): concurrency, cancel-in-progress, group, environment, runs-on, steps, name, url (+19 more)

### Community 122 - "with"
Cohesion: 0.11
Nodes (18): with, cache, components, distribution, fail_on_unmatched_files, files, generate_release_notes, github-token (+10 more)

### Community 124 - "Provider Loader Module"
Cohesion: 0.18
Nodes (8): Configuration, Diagnostics, Distribution, Java API, Manifest, Provider Loader Module, Service provider, ProviderConflict

### Community 125 - "Override"
Cohesion: 0.17
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

### Community 128 - "YamlConfig"
Cohesion: 0.18
Nodes (4): Config interface methods, Environment expression resolution, YamlConfig, YamlConfig

### Community 130 - "Installation Guide"
Cohesion: 0.15
Nodes (12): 1. Requirements, 2. Install the `javelin` CLI, 3. Framework dependencies, 4. Create and verify a workspace, 5. Docker install (optional), 6. Troubleshooting, 7. Updating, 8. Maven Central and the BOM (+4 more)

### Community 131 - "ApplicationTest"
Cohesion: 0.15
Nodes (6): ApplicationTest, BaseProvider, DependentProvider, FirstResource, RecordingProvider, SecondResource

### Community 132 - "db"
Cohesion: 0.25
Nodes (8): environment, image, restart, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER, db

### Community 133 - "SupportUtilitiesTest"
Cohesion: 0.31
Nodes (3): SupportUtilitiesTest, Person, Profile

### Community 134 - "dev.mjs"
Cohesion: 0.25
Nodes (3): bin, env, watchers

### Community 135 - ".measure"
Cohesion: 0.14
Nodes (5): QueryTimingConfig, SqlTimer, SqlTimerTest, RecordingLogger, LoggingTracer

### Community 136 - "depends_on"
Cohesion: 0.22
Nodes (9): depends_on, condition, db, nats, otel-collector, valkey, condition, condition (+1 more)

### Community 137 - "healthcheck"
Cohesion: 0.57
Nodes (7): healthcheck, interval, retries, test, timeout, healthcheck, healthcheck

### Community 138 - ".of"
Cohesion: 0.09
Nodes (15): Queue contracts, Configuration, Contracts, Developer API, Contracts (javelin-core), NatsQueue, NatsQueueServiceProvider, Notes (+7 more)

### Community 139 - "TestConfig"
Cohesion: 0.19
Nodes (5): new — Create a workspace, Options, BillingProvider, CoreProvider, TestConfig

### Community 141 - "services"
Cohesion: 0.40
Nodes (4): volumes, natsdata, pgdata, valkeydata

### Community 142 - "ConsoleKernel"
Cohesion: 0.25
Nodes (3): CommandRegistry, CommandRegistry, ConsoleKernel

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
Nodes (6): Cron, Daily, Interval, Monthly, Weekly, ScheduleSpec

### Community 150 - "CorePerformanceRegressionTest"
Cohesion: 0.17
Nodes (3): HttpThroughputRegressionTest, PerformanceReport, Measurement

### Community 154 - "Scheduler"
Cohesion: 0.13
Nodes (7): ExecutionHistory, Scheduler, SchedulerConfig, SchedulerLock, TaskDefinition, SchedulerTest, SchedulerLock

### Community 157 - "RabbitMqQueue"
Cohesion: 0.16
Nodes (3): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest

### Community 158 - ".handle"
Cohesion: 0.10
Nodes (4): RequestLoggingMiddleware, RequestLoggingMiddlewareTest, CorsConfig, CorsMiddleware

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

### Community 174 - "ViewRenderer"
Cohesion: 0.20
Nodes (7): Core interfaces you can implement, Example: Implementing `Cache` (javelin-cache), Implementing a Core Interface, View, ViewRenderer, View, ViewRenderer

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 176 - ".resolve"
Cohesion: 0.16
Nodes (3): JwtTokenIssuer, JwtTokenResolver, JwtTokenResolverTest

### Community 178 - "Deployment Module"
Cohesion: 0.15
Nodes (12): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Production validation (+4 more)

### Community 180 - "JavelinViewExtension"
Cohesion: 0.30
Nodes (3): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.18
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 186 - ".handle"
Cohesion: 0.13
Nodes (6): ConfigurableExceptionHandler, ErrorPageResolver, FileErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "io.javelin.core.Env"
Cohesion: 0.19
Nodes (4): EnvSecretProvider, TypeReference<>, TypeReference<>, YamlConfigTest

### Community 189 - "Queue Adapters"
Cohesion: 0.29
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 190 - ".of"
Cohesion: 0.16
Nodes (9): Errors, Events Module, Queued listeners, Service provider, RetryPolicy, JobHandlerRegistry, Registration, QueueWorkerTest (+1 more)

### Community 191 - "Application"
Cohesion: 0.05
Nodes (18): TracingProvider, JavelinConsole, Application Profile, Programmatic use, Selecting the profile, What changes, Application profile, JavelinConsole (+10 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 195 - "Override"
Cohesion: 0.17
Nodes (3): MailTest, CapturingQueue, TestConfig

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 199 - "NettyHttpServerIntegrationTest"
Cohesion: 0.17
Nodes (4): HttpTimeoutConfig, HttpTimeoutConfigTest, NettyHttpServerIntegrationTest, RunningServer

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 202 - "Full Worked Example"
Cohesion: 0.20
Nodes (10): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+2 more)

### Community 203 - "PebbleViewRenderer"
Cohesion: 0.31
Nodes (3): Options and caching, PebbleViewRenderer, Options

### Community 204 - "CorePerformanceRegressionTest"
Cohesion: 0.27
Nodes (7): CorePerformanceRegressionTest, DeepService, FactoryService, InstanceService, LeafService, MiddleService, SingletonService

### Community 205 - "Mail Module"
Cohesion: 0.17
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

### Community 214 - "Cache Module"
Cohesion: 0.18
Nodes (9): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes, Cache Valkey Module, Notes, ValkeyCache (+1 more)

### Community 215 - ".handle"
Cohesion: 0.28
Nodes (4): RateLimitMiddleware, RateLimitStore, RateLimitMiddleware, RateLimitStore

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - "Request"
Cohesion: 0.06
Nodes (10): UserController, ExceptionHandler, HttpKernel, Request, CookieAndSessionContractTest, RequestAttributesTest, RequestInputTest, CsrfMiddleware (+2 more)

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.12
Nodes (4): DatabaseManager, JdbcDatabaseServiceProviderTest, DatabaseExecutionHistory, DatabaseSchedulerLock

### Community 226 - "Database CRUD, step by step"
Cohesion: 0.25
Nodes (8): 1. Pick a database, 2. Create the table with a migration, 4. Write the controller, 5. Register the routes, 6. Try it, 7. Test it, Database CRUD, step by step, Notes

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 231 - "Session"
Cohesion: 0.07
Nodes (9): Cookies and sessions, Cookie-backed sessions, Cookie, Session, SessionStore, StubSession, InMemorySessionStore, MemorySession (+1 more)

### Community 232 - "Docker Compose"
Cohesion: 0.15
Nodes (11): Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration, Running (+3 more)

### Community 233 - ".instance"
Cohesion: 0.16
Nodes (5): ValidationRuleLoader, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig, TestEnv

### Community 235 - "ProviderLoaderTest"
Cohesion: 0.32
Nodes (4): ProviderLoaderTest, BaseLoadedProvider, DependentLoadedProvider, LoadedOrder

### Community 238 - "native"
Cohesion: 0.22
Nodes (9): asset, os, native, include, needs, runs-on, strategy, fail-fast (+1 more)

### Community 239 - "steps"
Cohesion: 0.56
Nodes (9): steps, steps, steps, name, run, shell, uses, steps (+1 more)

### Community 241 - "JSON Jackson Module"
Cohesion: 0.33
Nodes (5): API, Backward compatibility, Configuration, JSON Jackson Module, Registration

### Community 245 - "errors"
Cohesion: 0.50
Nodes (4): errors, pages_dir, redact, redact_keys

### Community 247 - "Sending mail"
Cohesion: 0.29
Nodes (5): 1. Compose and send, 2. Plain text, attachments and inline images, 3. Production SMTP, 4. Reliability and safety, Sending mail

### Community 248 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 249 - "mail"
Cohesion: 0.25
Nodes (8): mail, driver, from, retry, test, backoff_ms, max_attempts, dir

### Community 250 - "PebbleViewExtensions"
Cohesion: 0.23
Nodes (7): Automatic escaping, Layouts, includes and components, Rendering, Service provider, Shared view data, View Pebble Module, PebbleViewExtensions

### Community 252 - "Javelin CLI"
Cohesion: 0.29
Nodes (6): AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image

### Community 253 - "env"
Cohesion: 0.29
Nodes (7): CENTRAL_PASSWORD, CENTRAL_USERNAME, GPG_PASSPHRASE, GPG_PRIVATE_KEY, MAVEN_GPG_PASSPHRASE, VERSION, env

### Community 255 - "observability"
Cohesion: 0.33
Nodes (6): observability, enabled, health_path, metrics_path, ready_path, tracing

### Community 256 - "MailMessage"
Cohesion: 0.21
Nodes (3): MailMessage, SmtpConfig, SmtpTransport

### Community 257 - "templates"
Cohesion: 0.67
Nodes (3): templates, needs, runs-on

### Community 258 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 259 - "on"
Cohesion: 0.67
Nodes (3): on, push, tags

### Community 261 - "Production Performance Tuning"
Cohesion: 0.22
Nodes (9): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching (+1 more)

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

### Community 270 - "Storage Module"
Cohesion: 0.13
Nodes (9): Configuration, File recorder, Safety, Service provider, Startup logging, Storage Module, 3. Private downloads, AuthenticatedDownloadPolicy (+1 more)

### Community 272 - "Distributing providers"
Cohesion: 0.33
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database"
Cohesion: 0.07
Nodes (22): Database, QueryBuilder, TransactionCallback, Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider (+14 more)

### Community 281 - "HttpServerAdapter"
Cohesion: 0.09
Nodes (14): HttpServerAdapter, HTTP JDK Module, JdkHttpServer, JdkHttpServiceProvider, Notes, Static file serving, Trusted proxy resolution, Configuration (+6 more)

### Community 284 - "Files and caching"
Cohesion: 0.33
Nodes (6): 1. Disks and cache are configured explicitly, 2. Write and read files, 4. S3 or MinIO, 5. Caching, Files and caching, Notes

### Community 285 - ".validate"
Cohesion: 0.20
Nodes (3): deploy:validate — Check production configuration, ProductionValidator, ValidationIssue

### Community 286 - "Observability Module"
Cohesion: 0.33
Nodes (5): Endpoints, Health checks, Metrics, Observability Module, Tracing

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 289 - ".rollbackCommandReplaysYamlDownStatements"
Cohesion: 0.36
Nodes (3): MigrationCommandTest, Env, RecordingDatabase

### Community 290 - "Exception Module"
Cohesion: 0.33
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "Application Flow"
Cohesion: 0.11
Nodes (18): Application Flow, Boot Sequence, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development) (+10 more)

### Community 293 - "Production deployment"
Cohesion: 0.25
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 300 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 302 - "Scheduler Module"
Cohesion: 0.20
Nodes (9): Application, Container, Container, Worker, Configuration, Dispatching to queues, Reliability, Scheduler Module (+1 more)

### Community 303 - ".handle"
Cohesion: 0.18
Nodes (4): MemoryRateLimitStore, Bucket, MemoryRateLimitStoreTest, MutableClock

### Community 309 - "Pattern Reference"
Cohesion: 0.50
Nodes (4): Checklist for new modules, Module type matrix, Pattern Reference, Standard service provider template

### Community 310 - "Javelin Docs"
Cohesion: 0.67
Nodes (3): Javelin Docs, Module Index, Reading Order

### Community 315 - "HTTP Common Module"
Cohesion: 0.29
Nodes (6): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, EtagStats

### Community 320 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 321 - "Core Module"
Cohesion: 0.14
Nodes (14): Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel, HttpMethod (+6 more)

### Community 325 - "HTTP Netty Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 329 - "HTTP Undertow Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

## Knowledge Gaps
- **21 isolated node(s):** `API`, `MINIMAL`, `SAAS`, `WEB`, `DEV` (+16 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1313 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **132 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ServiceProvider` connect `ServiceProvider` to `Agent Notes`, `Core Module`, `Application`, `ApplicationTest`, `io.javelin.core.ServiceProvider`, `ProviderLoaderTest`, `ViewRenderer`, `Scheduler Module`, `Distributing providers`, `Module Authoring`, `Architecture`, `arraylist`, `Pattern Reference`, `Javelin Framework`, `Javelin.java`, `Provider Loader Module`, `.load`, `Agent Guide`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **What connects `API`, `MINIMAL`, `SAAS` to the rest of the system?**
  _21 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ServiceProvider` be split into smaller, more focused modules?**
  _Cohesion score 0.12698412698412698 - nodes in this community are weakly interconnected._
- **Why does `Application` connect `Application` to `ServiceProvider`, `ApplicationTest`, `path`, `path`, `map`, `ProfileConfig`, `HttpServerAdapter`, `.rollbackCommandReplaysYamlDownStatements`, `io.javelin.core.ServiceProvider`, `list`, `Scheduler Module`, `Container`, `Javelin.java`, `arraylist`, `.load`, `.instance`, `ProviderLoaderTest`, `io.javelin.core.Application`, `.output`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.11596638655462185 - nodes in this community are weakly interconnected._
- **Why does `Config` connect `Config` to `YamlConfig`, `.rollbackCommandReplaysYamlDownStatements`, `Application`, `io.javelin.core.ServiceProvider`, `path`, `.measure`, `MapConfig`, `MapConfig`, `.instance`, `list`, `.from`, `map`, `ProfileConfig`, `HttpServerAdapter`, `Env`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `Collection` be split into smaller, more focused modules?**
  _Cohesion score 0.05505952380952381 - nodes in this community are weakly interconnected._