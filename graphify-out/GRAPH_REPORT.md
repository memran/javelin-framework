# Graph Report - javelin-framework  (2026-12-07)

## Corpus Check
- 543 files · ~143,447 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 81 file(s) not represented in the graph (top: .stub 57, (none) 11, .xml 3)

## Summary
- 5563 nodes · 13817 edges · 333 communities (185 shown, 148 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 1924 edges (avg confidence: 0.87)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e5d6188d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Application
- Disk
- Override
- CliException
- io.github.memran:javelin-starter
- Collection
- Schedule.java
- .text
- StaticAssetResolver
- .from
- path
- ProfileConfig
- Override
- Model
- CLI Reference
- Date
- .typedCacheAccessConvertsJsonBackToTheRequestedType
- GenerateCommandSupport
- ProviderRegistry
- .imageSupportDetectsAndReadsImageMetadata
- ModuleManager
- Validation
- io.javelin.core.HttpKernel
- io.javelin.core.ServiceProvider
- MigrationRunner
- .ok
- JdkHttpServerIntegrationTest
- io.javelin.core.queue.Job
- Support Module
- DefaultValidator
- Authenticated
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
- MemorySession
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
- JsonMapper
- .stringify
- .load
- Env
- Request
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
- .rendersRegisteredFiltersAndFunctions
- ScheduleSpec
- map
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
- File
- server
- ProjectLauncher
- MapConfig
- CliException.java
- Cache
- private
- org.junit.jupiter.api.Test
- HtmlResponse
- queue
- .resolve
- .manager
- Deployment Module
- ValkeyCache
- RecordingLogger
- primary
- log
- Logger
- SmtpTransport.java
- .handle
- io.javelin.core.Env
- GraalvmConfigGenerator
- Queue Adapters
- .of
- AppProfile
- database
- Obj
- CapturingQueue
- Override
- session
- objects
- Arr
- NettyHttpServerIntegrationTest
- .bodyStream
- security
- MultipartData
- .keys
- QueryBuilder
- Mail Module
- security
- Collection.java
- cache
- aggregate-performance.py
- cors
- cache
- Cache Module
- JdkHttpServer
- scheduler
- .withAttribute
- scheduler
- CronExpression
- Config
- MetricsRegistry
- SecurityExampleController
- SystemdUnit
- Database JDBC Module
- io.javelin.core.Database
- Database CRUD, step by step
- otel-collector
- ValidationRuleRegistry
- MailManager
- ProviderInstallCommand
- Cookie
- Docker Compose
- .instance
- TestConfig
- StubSession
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
- PebbleViewExtensions
- .boot
- DefaultExceptionHandler
- env
- .database
- observability
- MailMessage
- templates
- session
- on
- io.javelin.cli.CommandContext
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
- Security
- HttpServerAdapter
- InMemorySchedulerLock
- Files and caching
- ProductionValidator
- NoopLogger
- Agent Guide
- .rollbackCommandReplaysYamlDownStatements
- Exception Module
- Application Flow
- ProviderListCommand
- Production deployment
- LimitedInputStream
- SchedulerLock
- Build a secure web app and API
- .register
- Operator
- JavelinVersion
- .shutdown
- .handle
- .register
- TestConfig
- WorkspaceAgeRule
- TestConfig
- .register
- Config
- AI Commands
- NoopLogger
- HTTP Common Module
- Config
- .collect
- CircularA
- AdultAgeRule
- Scheduling and events
- Core Module
- NoopTracer
- Generator Helpers
- migrate — Run pending migrations
- HTTP Netty Module
- Testing your app
- .read
- Install
- HTTP Undertow Module
- EnvSecretProvider
- DemoScheduleJob
- DefaultJsonMapper

## God Nodes (most connected - your core abstractions)
1. `Application` - 84 edges
2. `Response` - 82 edges
3. `Request` - 81 edges
4. `Collection` - 63 edges
5. `CommandContext` - 54 edges
6. `Router` - 54 edges
7. `ServiceProvider` - 54 edges
8. `Database` - 48 edges
9. `CLI Reference` - 44 edges
10. `Config` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Endpoints` --references--> `ObservabilityServiceProvider`  [INFERRED]
  docs/modules/observability.md → modules/javelin-observability/src/main/java/io/javelin/observability/ObservabilityServiceProvider.java
- `Reliability` --references--> `JobQueue`  [INFERRED]
  docs/modules/queue.md → modules/javelin-queue/src/main/java/io/javelin/queue/JobQueue.java
- `Notes` --references--> `ValkeyCacheServiceProvider`  [INFERRED]
  docs/modules/cache.md → modules/javelin-cache-valkey/src/main/java/io/javelin/cache/valkey/ValkeyCacheServiceProvider.java
- `TemplateEngine` --references--> `TemplateEngine`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/cli/generator/TemplateEngine.java
- `ConsoleServiceProvider` --references--> `ConsoleServiceProvider`  [INFERRED]
  docs/modules/console.md → modules/javelin-console/src/main/java/io/javelin/console/ConsoleServiceProvider.java

## Import Cycles
- None detected.

## Communities (333 total, 148 thin omitted)

### Community 0 - "Application"
Cohesion: 0.05
Nodes (25): JavelinConsole, ConfigServiceProvider, JavelinConsole, RouteListCommand, ServeCommand, Application, ProviderSorter, ServiceProvider (+17 more)

### Community 2 - "Disk"
Cohesion: 0.11
Nodes (5): Disk, DownloadPolicy, StorageManager, StoredFile, Storage

### Community 5 - "CliException"
Cohesion: 0.11
Nodes (4): CliException, MakeMigrationCommand, FileGenerator, TemplateEngine

### Community 9 - "io.github.memran:javelin-starter"
Cohesion: 0.17
Nodes (34): io.github.memran:javelin-cache, io.github.memran:javelin-cache-caffeine, io.github.memran:javelin-cache-valkey, io.github.memran:javelin-config, io.github.memran:javelin-console, io.github.memran:javelin-core, io.github.memran:javelin-db-jdbc, io.github.memran:javelin-db-migration (+26 more)

### Community 11 - "Collection"
Cohesion: 0.06
Nodes (4): Collection, Group, Keyed, Partition

### Community 13 - ".text"
Cohesion: 0.09
Nodes (12): DefaultExceptionHandlerTest, HttpKernelTest, ResponseTest, RouterTest, ValidationErrorsTest, CorePerformanceRegressionTest, DeepService, FactoryService (+4 more)

### Community 15 - "StaticAssetResolver"
Cohesion: 0.19
Nodes (4): StaticAssetResolver, ByteRange, EtagEntry, StaticCachePolicy

### Community 17 - ".from"
Cohesion: 0.22
Nodes (3): LoggingConfig, LoggingConfigTest, MapConfig

### Community 18 - "path"
Cohesion: 0.03
Nodes (20): BenchCommand, ConfigCacheCommand, DeployNativeConfigCommand, DeployServiceCommand, DeployValidateCommand, DevCommand, DockerCommand, DoctorCommand (+12 more)

### Community 22 - "Override"
Cohesion: 0.15
Nodes (4): DatabaseRateLimitStoreTest, FakeDatabase, FakeQueryBuilder, MutableClock

### Community 26 - "CLI Reference"
Cohesion: 0.05
Nodes (42): bench — Small HTTP load test, build — Package the application, cache:clear — Clear framework cache files, CLI Reference, Command summary, Config, config:cache — Cache configuration, deploy:native-config — Generate GraalVM metadata (+34 more)

### Community 29 - "GenerateCommandSupport"
Cohesion: 0.07
Nodes (9): AiGenerateModuleCommand, GenerateCommandSupport, MakeControllerCommand, MakeJobCommand, MakeMiddlewareCommand, MakeModelCommand, MakeModuleCommand, MakeProviderCommand (+1 more)

### Community 31 - ".imageSupportDetectsAndReadsImageMetadata"
Cohesion: 0.15
Nodes (7): Example, Javelin Support, Public API, Image, Dimensions, Handle, Info

### Community 35 - "io.javelin.core.ServiceProvider"
Cohesion: 0.09
Nodes (20): Secret providers, Cookie-backed sessions, CSRF, Session authentication, SecretsServiceProvider, ExceptionHandlerServiceProvider, HttpDriverConfig, StaticFallbackConfig (+12 more)

### Community 36 - "MigrationRunner"
Cohesion: 0.09
Nodes (10): Backward compatibility, Database Migration Module, Dialects, MigrationRunner, MigrationDialect, MigrationDialects, MigrationRunner, MigrationFile (+2 more)

### Community 37 - ".ok"
Cohesion: 0.12
Nodes (5): QueueExampleController, InvoiceJob, Json, JsonResponse, ValidationErrors

### Community 39 - "io.javelin.core.queue.Job"
Cohesion: 0.15
Nodes (4): Queue, QueueFacadeTest, CapturingQueue, SendEmailJob

### Community 40 - "Support Module"
Cohesion: 0.05
Nodes (40): Ad-hoc rules, Ai, Arr, Collection, Conditional chaining and debugging, Conditional configuration, Converting to Map, Creating collections (+32 more)

### Community 41 - "DefaultValidator"
Cohesion: 0.20
Nodes (8): Relationship to `javelin-support`, Service provider, Supported rules, Validation Module, Validator, DefaultValidator, Validator, DefaultValidatorTest

### Community 42 - "Authenticated"
Cohesion: 0.14
Nodes (8): Bearer authentication and authorization, Middleware, Bearer authentication, JWT adapter, Authenticated, BearerAuthMiddleware, BearerTokenResolver, BearerAuthMiddlewareTest

### Community 44 - "app.yaml"
Cohesion: 0.14
Nodes (13): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+5 more)

### Community 46 - "StorageServiceProvider"
Cohesion: 0.21
Nodes (3): StorageConfig, DiskConfig, StorageServiceProvider

### Community 48 - "Container"
Cohesion: 0.17
Nodes (4): Why startup is fast, Container, Binding, InstanceService

### Community 49 - "Console Module"
Cohesion: 0.13
Nodes (12): AbstractCommand, CLI Commands, CliException, Command, CommandContext, Console Module, ConsoleKernel (cli package), ConsoleOutput (+4 more)

### Community 50 - "PasswordHashStrategy"
Cohesion: 0.09
Nodes (6): Password hashing, BcryptStrategy, PasswordHasher, PasswordHashStrategy, Pbdkdf2Strategy, PasswordHashStrategyTest

### Community 51 - "docker-app.yaml"
Cohesion: 0.11
Nodes (18): app, env, name, javelin, starter, json, fail_on_unknown_properties, indent_output (+10 more)

### Community 52 - "with"
Cohesion: 0.07
Nodes (34): runs-on, steps, strategy, jobs, cli-e2e, native-cli, verify, os (+26 more)

### Community 53 - "Javelin Framework"
Cohesion: 0.08
Nodes (25): Architecture at a glance, Boot Flow, Build And Test, Built-in `bench` CLI and regression suite, Cache And Queues, CLI, Database, Documentation (+17 more)

### Community 54 - "Config"
Cohesion: 0.08
Nodes (10): Service provider, CaffeineCacheConfig, Config, DatabaseConfig, Connection, DatabaseConfigTest, ValidationIssue, ExceptionConfig (+2 more)

### Community 55 - "Deployment"
Cohesion: 0.20
Nodes (10): Caddy alternative, Deployment, Graceful Shutdown, Health Checks, Logging And Error Handling, Migration Strategy, Performance Benchmarks, Reverse Proxy (+2 more)

### Community 57 - "Route"
Cohesion: 0.05
Nodes (28): Layer 0 — Foundation, Layer 1 — Contracts, Layer 2 — Adapters, Layer 3 — Toolchain, Layer 4 — Aggregator, Module Dependency Graph, make:middleware — Generate middleware, Route (+20 more)

### Community 58 - "Override"
Cohesion: 0.15
Nodes (4): TransactionCallback, MigrationRunnerTest, RecordingDatabase, RecordingQueryBuilder

### Community 59 - "Javelin.java"
Cohesion: 0.05
Nodes (37): Main, Phase 2: Boot, System property overrides, Phase 1: `register(Application app)`, Phase 2: `boot(Application app)`, Registration order matters, The ServiceProvider Contract, ServiceProvider (+29 more)

### Community 61 - ".middlewareServesHealthReadyAndMetrics"
Cohesion: 0.21
Nodes (3): ObservabilityConfig, ObservabilityMiddleware, ObservabilityTest

### Community 62 - "JobQueue"
Cohesion: 0.07
Nodes (14): make:job — Generate a queued job, Broker-backed integration tests, Choosing an adapter, File (`javelin-queue-file`), NATS JetStream (`javelin-queue-nats`), Programmatic construction, Queue Adapters, RabbitMQ (`javelin-queue-rabbitmq`) (+6 more)

### Community 63 - "pebble"
Cohesion: 0.12
Nodes (15): driver, pebble, allow_override_core_operators, auto_escaping, cache, default_escaping_strategy, default_locale, greedy_match_method (+7 more)

### Community 64 - "docs/README.md"
Cohesion: 0.20
Nodes (3): Javelin Docs, Module Index, Reading Order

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
Nodes (6): HomeController, RedirectResponse, Response, RequiresPermissionMiddleware, SecurityResponses, RequestSizeLimitMiddleware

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

### Community 81 - "Module Authoring"
Cohesion: 0.04
Nodes (44): 1. Create the directory structure, 2. pom.xml, 3. Interface, 4. Implementation, 5. Service provider, 6. Optional middleware, 7. Tests, 8. Add to parent POM (+36 more)

### Community 82 - "nginx"
Cohesion: 0.29
Nodes (7): depends_on, image, ports, profiles, restart, volumes, nginx

### Community 83 - "ContainerTest"
Cohesion: 0.19
Nodes (8): ContainerTest, Alpha, Ambiguous, CloseableResource, Dependency, Failing, Service, Zeta

### Community 84 - "otel-collector-config.yml"
Cohesion: 0.09
Nodes (22): verbosity, exporters, debug, endpoint, endpoint, exporters, processors, receivers (+14 more)

### Community 86 - "DefaultValidator"
Cohesion: 0.14
Nodes (6): Notes, 7. Secrets, CompositeSecretProvider, FileSecretProvider, SecretProvider, SecretProviderTest

### Community 87 - "environment"
Cohesion: 0.12
Nodes (16): environment, APP_ENV, CACHE_DRIVER, DATABASE_HOST, DATABASE_NAME, DATABASE_PASSWORD, DATABASE_PORT, DATABASE_USERNAME (+8 more)

### Community 88 - "QueryBuilder"
Cohesion: 0.09
Nodes (10): ModelTest, CastedArticle, EditableUser, RecordingDatabase, RecordingQueryBuilder, SampleHydratedUser, SampleUser, Status (+2 more)

### Community 89 - "HealthRegistry"
Cohesion: 0.24
Nodes (3): Health, HealthIndicator, HealthRegistry

### Community 90 - "Quick Start"
Cohesion: 0.17
Nodes (12): 10. Full stack with Docker (optional), 1. Prerequisites, 2. Install the CLI, 3. Create an app, 4. Build the frontend assets, 5. Verify the workspace, 6. Run the app, 7. Add a route (+4 more)

### Community 91 - "build-docs-site.py"
Cohesion: 0.18
Nodes (12): blurb_of(), collect_pages(), convert_links(), convert_page(), crumb(), main(), order_key(), render_page() (+4 more)

### Community 92 - "JsonMapper"
Cohesion: 0.23
Nodes (7): Json, API, Backward compatibility, Configuration, JSON Jackson Module, Registration, JsonMapper

### Community 94 - ".load"
Cohesion: 0.13
Nodes (10): AppServiceProvider, Startup Time, Config Module, ConfigServiceProvider, DotenvEnv, Notes, Application, DotenvEnv (+2 more)

### Community 96 - "Request"
Cohesion: 0.11
Nodes (5): UserController, Request, UploadedFile, RequestInputTest, RequestMultipartTest

### Community 100 - "DefaultEventDispatcher"
Cohesion: 0.09
Nodes (13): UserRegisteredEvent, Developer API, Errors, Events Module, Queued listeners, Service provider, DefaultEventDispatcher, EventDispatcher (+5 more)

### Community 101 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 102 - "ExecutionRecord"
Cohesion: 0.27
Nodes (3): ExecutionHistory, ExecutionRecord, InMemoryExecutionHistory

### Community 104 - "JdbcQueryBuilder"
Cohesion: 0.21
Nodes (3): JdbcQueryBuilder, Condition, Order

### Community 106 - "JsonLogEncoder"
Cohesion: 0.21
Nodes (4): JsonLogEncoder, RequestLoggingMiddleware, JsonLogEncoder, JsonLogEncoderTest

### Community 108 - "io.javelin.core.Application"
Cohesion: 0.05
Nodes (14): BackendController, web, CORS, 1. Configure, CaffeineCacheServiceProvider, HttpKernel, JdbcDatabaseServiceProvider, EventServiceProvider (+6 more)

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
Cohesion: 0.18
Nodes (3): MigrationDialectsTest, RecordingDatabase, QueryBuilder

### Community 127 - "CaffeineCache"
Cohesion: 0.16
Nodes (7): Cache Caffeine Module, Configuration, Developer API, CaffeineCache, Expiry<String, Entry>, Entry, CaffeineCacheTest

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

### Community 135 - ".measure"
Cohesion: 0.16
Nodes (4): DbIdentifiers, QueryTimingConfig, SqlTimer, SqlTimerTest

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

### Community 142 - "ConsoleKernel"
Cohesion: 0.14
Nodes (9): CommandRegistry, AI Commands, Architecture, Build, Core Commands, Javelin CLI, Native Image, CommandRegistry (+1 more)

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
Nodes (5): Cron, Daily, Monthly, Weekly, ScheduleSpec

### Community 150 - "CorePerformanceRegressionTest"
Cohesion: 0.17
Nodes (3): HttpThroughputRegressionTest, PerformanceReport, Measurement

### Community 152 - "MailComposer"
Cohesion: 0.14
Nodes (3): AutomationExampleController, Attachment, MailComposer

### Community 154 - "Scheduler"
Cohesion: 0.19
Nodes (6): Scheduler, SchedulerConfig, SchedulerLock, Interval, TaskDefinition, SchedulerTest

### Community 157 - "RabbitMqQueue"
Cohesion: 0.17
Nodes (4): RabbitMqQueue, Claim, RabbitMqQueueIntegrationTest, ClaimedJob

### Community 158 - ".handle"
Cohesion: 0.07
Nodes (8): Next, RequestLoggingMiddleware, RequestLoggingMiddlewareTest, RecordingLogger, CorsConfig, CorsMiddleware, CsrfMiddleware, CorsAndCsrfTest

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
Cohesion: 0.20
Nodes (5): JavelinCli, ProjectLauncher, BuildPlan, Invocation, ParsedArgs

### Community 169 - "CliException.java"
Cohesion: 0.12
Nodes (7): NewCommand, ProjectTemplate, API, MINIMAL, SAAS, WEB, ProviderRegistration

### Community 172 - "private"
Cohesion: 0.12
Nodes (17): private, public, temporary, domain, driver, public, root, domain (+9 more)

### Community 173 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): CliOutputTest, CommandGenerationTest, DeveloperWorkflowTest, NativeImageConfigTest, HttpTimeoutConfigTest, RateLimitMiddlewareTest

### Community 174 - "HtmlResponse"
Cohesion: 0.22
Nodes (4): HtmlResponse, View, ViewRenderer, ViewTest

### Community 175 - "queue"
Cohesion: 0.11
Nodes (19): dir, queue, driver, file, retry, stream, url, valkey (+11 more)

### Community 178 - "Deployment Module"
Cohesion: 0.17
Nodes (11): Benchmarks, CI/CD, Deployment Module, GitHub Pages website, GraalVM metadata, Linux service, Performance regression suite, Publishing to Maven Central (+3 more)

### Community 181 - "primary"
Cohesion: 0.20
Nodes (10): primary, connection_timeout_ms, database, driver, host, max_pool_size, minimum_idle, password (+2 more)

### Community 182 - "log"
Cohesion: 0.20
Nodes (10): netty, io, root, log, channel, correlation_id_header, level, path (+2 more)

### Community 183 - "Logger"
Cohesion: 0.15
Nodes (10): Log, Logger, Logging SLF4J Module, LoggingConfig, Notes, Slf4jLogger, Slf4jLogServiceProvider, StructuredLogger (+2 more)

### Community 185 - "SmtpTransport.java"
Cohesion: 0.12
Nodes (3): SmtpConfig, SmtpTransport, Authenticator

### Community 186 - ".handle"
Cohesion: 0.15
Nodes (5): ConfigurableExceptionHandler, ErrorPageResolver, SensitiveDataRedactor, ConfigurableExceptionHandlerTest, SensitiveDataRedactorTest

### Community 187 - "io.javelin.core.Env"
Cohesion: 0.33
Nodes (3): YamlConfig, TypeReference<>, TypeReference<>

### Community 189 - "Queue Adapters"
Cohesion: 0.33
Nodes (6): 1. Configure the queue, 2. Define and dispatch a job, 3. Register a handler, 4. Worker behavior, 5. Switch backend without changing code, Reliable background jobs

### Community 191 - "AppProfile"
Cohesion: 0.15
Nodes (9): Virtual thread tuning, Application Profile, Programmatic use, Selecting the profile, What changes, AppProfile, DEV, PROD (+1 more)

### Community 192 - "database"
Cohesion: 0.25
Nodes (8): database, connections, default, migrations_dir, query, log_all, slow_ms, timing

### Community 195 - "Override"
Cohesion: 0.17
Nodes (3): MailTest, CapturingQueue, TestConfig

### Community 196 - "session"
Cohesion: 0.33
Nodes (6): session, cookie_name, http_only, same_site, secure, ttl_seconds

### Community 200 - ".bodyStream"
Cohesion: 0.21
Nodes (5): HtmlResponse, JsonResponse, RedirectResponse, Response, Response instance methods, Response static factories, StaticAssetResolverTest

### Community 201 - "security"
Cohesion: 0.14
Nodes (14): enabled, audience, issuer, secret, ttl_seconds, bcrypt_cost, hash, security (+6 more)

### Community 203 - ".keys"
Cohesion: 0.40
Nodes (3): Config interface methods, Environment expression resolution, YamlConfig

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
Cohesion: 0.33
Nodes (5): Cache, Cache Module, CacheServiceProvider, InMemoryCache, Notes

### Community 216 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 217 - ".withAttribute"
Cohesion: 0.10
Nodes (7): RequiresAuthenticationMiddleware, RequestAttributesTest, AuthorizationMiddlewareTest, SessionAuthMiddleware, SessionPrincipalResolver, SessionAuthMiddlewareTest, StubSession

### Community 218 - "scheduler"
Cohesion: 0.25
Nodes (8): scheduler, enabled, history, lock, lock_ttl_seconds, owner, poll_interval_ms, timezone

### Community 219 - "CronExpression"
Cohesion: 0.19
Nodes (6): Configuration, Developer API, Dispatching to queues, Scheduler Module, Schedules, CronExpression

### Community 224 - "Database JDBC Module"
Cohesion: 0.20
Nodes (10): Connection configuration, Database JDBC Module, Database operations, JdbcDatabase, JdbcDatabaseServiceProvider, Migration YAML format, MigrationRunner, Named connections and timing (+2 more)

### Community 225 - "io.javelin.core.Database"
Cohesion: 0.12
Nodes (4): DatabaseManager, JdbcDatabaseServiceProviderTest, DatabaseExecutionHistory, DatabaseSchedulerLock

### Community 226 - "Database CRUD, step by step"
Cohesion: 0.14
Nodes (14): Model, Model instance methods, Model overridable methods, Model static methods, 1. Pick a database, 2. Create the table with a migration, 3. Generate the model, 4. Write the controller (+6 more)

### Community 227 - "otel-collector"
Cohesion: 0.33
Nodes (6): command, image, ports, restart, volumes, otel-collector

### Community 229 - "MailManager"
Cohesion: 0.24
Nodes (3): MailManager, MailTransport, Mail

### Community 231 - "Cookie"
Cohesion: 0.08
Nodes (8): Cookies and sessions, Cookie, Session, SessionStore, CookieAndSessionContractTest, SessionConfig, SessionMiddleware, SessionMiddlewareTest

### Community 232 - "Docker Compose"
Cohesion: 0.22
Nodes (9): Docker Compose, Dockerfile, .dockerignore, Environment file, Full stack (with nginx reverse proxy and Redis), Minimal setup, nginx configuration, Running (+1 more)

### Community 233 - ".instance"
Cohesion: 0.09
Nodes (9): JavelinStarterServiceProvider, ValidationRuleLoader, JavelinStarterServiceProviderTest, TestConfig, TestEnv, ValidationRuleLoaderTest, EmptyValidationConfig, TestConfig (+1 more)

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
Cohesion: 0.06
Nodes (3): StorageExampleController, FileErrorPageResolver, SecureHeadersMiddleware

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
Cohesion: 0.08
Nodes (14): JavelinViewExtension, HeadlineFilter, JavelinVersionFunction, Automatic escaping, Layouts, includes and components, Options and caching, Rendering, Service provider (+6 more)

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
Cohesion: 0.06
Nodes (15): AbstractCommand, CommandContext, AiChatCommand, AiExplainCommand, AiInstallCommand, BuildCommand, CacheClearCommand, MigrateCommand (+7 more)

### Community 261 - "Production Performance Tuning"
Cohesion: 0.25
Nodes (8): Connection pool (HikariCP), JMX monitoring, JVM flags, Native image (GraalVM), Production Performance Tuning, Rate limiting, Request size limit, Template caching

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
Cohesion: 0.25
Nodes (6): Configuration, Developer API, File recorder, Service provider, Startup logging, Storage Module

### Community 272 - "Distributing providers"
Cohesion: 0.25
Nodes (6): 1. Generate a provider, 2. Enable or disable it, 3. Inspect and diagnose, 4. Install a versioned provider JAR, 5. CLI used by a distributed app, Distributing providers

### Community 276 - "server"
Cohesion: 0.50
Nodes (4): server, host, port, static_after_routes

### Community 277 - "Database"
Cohesion: 0.10
Nodes (10): Database, QueryBuilder, TransactionCallback, Behavior, Configuration, Database Queue Module, Programmatic use, Database (+2 more)

### Community 281 - "HttpServerAdapter"
Cohesion: 0.11
Nodes (13): Adding to the hardcoded provider list, Core interfaces you can implement, Integrating with Starter, Provider registration order, JdkHttpServiceProvider, Configuration, Configuration, ExceptionHandler (+5 more)

### Community 284 - "Files and caching"
Cohesion: 0.20
Nodes (8): 1. Disks and cache are configured explicitly, 2. Write and read files, 3. Private downloads, 4. S3 or MinIO, 5. Caching, Files and caching, Notes, AuthenticatedDownloadPolicy

### Community 285 - "ProductionValidator"
Cohesion: 0.25
Nodes (3): deploy:validate — Check production configuration, Production validation, ProductionValidator

### Community 287 - "Agent Guide"
Cohesion: 0.33
Nodes (6): 1. Read the docs before writing code, 2. Bootstrap a project, 3. How to write Javelin code, 4. Before you finish, 5. When something is unclear, Agent Guide

### Community 290 - "Exception Module"
Cohesion: 0.40
Nodes (5): ConfigurableExceptionHandler, Configuration, Error pages, Exception Module, Service provider

### Community 291 - "Application Flow"
Cohesion: 0.11
Nodes (18): Application Flow, Boot Sequence, CLI Dispatch, Configuration Resolution, Console Command Lifecycle, Container Resolution, Content Negotiation on 404, Dev Command (Development) (+10 more)

### Community 293 - "Production deployment"
Cohesion: 0.25
Nodes (7): 1. Observe the application, 2. Validate configuration, 3. Package and run, 4. Linux service, 5. Benchmark before release, 6. CI/CD and native images, Production deployment

### Community 298 - "Build a secure web app and API"
Cohesion: 0.29
Nodes (7): 1. Enable the providers, 2. Build and start the demo, 4. Validation and error rendering, 5. JWT for the API, 6. CORS preflight, Build a secure web app and API, Where to go next

### Community 300 - "Operator"
Cohesion: 0.40
Nodes (5): Operator, EQUAL, IN, IS_NOT_NULL, IS_NULL

### Community 302 - ".shutdown"
Cohesion: 0.29
Nodes (4): Container, Container, Worker, Reliability

### Community 303 - ".handle"
Cohesion: 0.11
Nodes (8): RateLimitMiddleware, RateLimitStore, MemoryRateLimitStore, Bucket, RateLimitMiddleware, RateLimitStore, MemoryRateLimitStoreTest, MutableClock

### Community 313 - "AI Commands"
Cohesion: 0.40
Nodes (5): ai:chat — Chat with AI, AI Commands, ai:explain — Explain code, ai:generate — Generate a module, ai:install — Configure AI

### Community 315 - "HTTP Common Module"
Cohesion: 0.13
Nodes (12): HTTP Common Module, HttpAdapterConfig, HttpDriverConfig, StaticAssetResolver, StaticCachePolicy, HTTP JDK Module, JdkHttpServer, Notes (+4 more)

### Community 320 - "Scheduling and events"
Cohesion: 0.33
Nodes (5): 2. Schedule tasks, 3. Dispatch events, 4. Multi-instance deployments, 5. Manual runs, Scheduling and events

### Community 321 - "Core Module"
Cohesion: 0.11
Nodes (17): Key Design Decisions, Config, Core Module, DefaultExceptionHandler, Env, ExceptionHandler, File Uploads, HttpKernel (+9 more)

### Community 323 - "Generator Helpers"
Cohesion: 0.50
Nodes (4): FileGenerator, Generator Helpers, Names, TemplateEngine

### Community 324 - "migrate — Run pending migrations"
Cohesion: 0.67
Nodes (3): migrate — Run pending migrations, On first run, What happens

### Community 325 - "HTTP Netty Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Netty Module, Programmatic use

### Community 326 - "Testing your app"
Cohesion: 0.40
Nodes (5): 1. Unit-test framework pieces directly, 2. Test routes without a server, 3. Test with a container when you need wiring, 4. What to run before you ship, Testing your app

### Community 328 - "Install"
Cohesion: 0.67
Nodes (3): Create a workspace, From a source checkout, Install

### Community 329 - "HTTP Undertow Module"
Cohesion: 0.50
Nodes (3): Behavior, HTTP Undertow Module, Programmatic use

## Knowledge Gaps
- **21 isolated node(s):** `API`, `MINIMAL`, `SAAS`, `WEB`, `DEV` (+16 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1310 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **148 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Application` connect `Application` to `.rollbackCommandReplaysYamlDownStatements`, `io.javelin.core.ServiceProvider`, `io.javelin.cli.CommandContext`, `.instance`, `io.javelin.core.Application`, `list`, `.shutdown`, `.boot`, `Container`, `.text`, `path`, `Config`, `.register`, `HttpServerAdapter`, `Javelin.java`, `.output`, `AppProfile`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **What connects `API`, `MINIMAL`, `SAAS` to the rest of the system?**
  _21 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Application` be split into smaller, more focused modules?**
  _Cohesion score 0.04610606784519828 - nodes in this community are weakly interconnected._
- **Why does `Database` connect `Database` to `io.javelin.cli.CommandContext`, `Override`, `JdbcDatabase`, `Override`, `Model`, `HttpServerAdapter`, `MigrationRunner`, `list`, `.handle`, `Route`, `Override`, `Javelin.java`, `Scheduling and events`, `objects`, `DatabaseQueue`, `QueryBuilder`, `CronExpression`, `Database JDBC Module`, `Database CRUD, step by step`, `Override`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `Disk` be split into smaller, more focused modules?**
  _Cohesion score 0.10634920634920635 - nodes in this community are weakly interconnected._
- **Why does `ServiceProvider` connect `Application` to `Agent Notes`, `Core Module`, `io.javelin.core.ServiceProvider`, `HttpServerAdapter`, `.instance`, `Distributing providers`, `Module Authoring`, `Javelin Framework`, `Route`, `Javelin.java`, `Provider Loader Module`, `.load`, `Agent Guide`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `CliException` be split into smaller, more focused modules?**
  _Cohesion score 0.10685483870967742 - nodes in this community are weakly interconnected._