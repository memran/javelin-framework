# CLI Reference

This page documents every `javelin` CLI command with full examples and typical output. All commands run from your Javelin project root.

---

## Getting Started

```bash
# Show available commands
javelin --help

# Show version
javelin version

# Run diagnostics
javelin doctor
```

Bare `javelin` prints the same command list as `javelin --help` (exit code `0` either way):

```
Javelin Framework
Usage: javelin [-hV] [--project=<project>] [COMMAND]
Javelin Framework command line tools
  -h, --help                Show this help message and exit.
      --project=<project>   Select a Javelin application project, for example:
                              --project demo-app
  -V, --version             Print version information and exit.
Commands:
  new                   Create a new Javelin application
  serve                 Start the Javelin HTTP server
  dev                   Print development mode guidance (no file watcher yet)
  routes:list           List registered routes
  route:list            List registered routes
  make:provider         Create a service provider and its manifest
  make:middleware       Create HTTP middleware
  make:view             Create a Pebble view
  make:job              Create a queued job definition
  provider:install      Install a provider from modules/ or Maven coordinates
  provider:list         List discovered providers and conflicts
  module:list           List official modules and their install status
  module:add            Add a module dependency and register its provider
  module:remove         Remove a module dependency and its provider
  module:update         Change an installed module's version
  make:controller       Create a controller class
  make:service          Create an application service
  make:model            Create a model class
  make:module           Create a feature module
  make:migration        Create a database migration
  migrate               Run pending database migrations
  migrate:rollback      Rollback the last migration batch
  seed                  Run database seeders
  test                  Run project tests
  build                 Build the current project
  native                Build a GraalVM native image
  queue:work            Start a queue worker
  queue:status          Show queue backend status
  queue:failed          List failed jobs stored by the configured queue
  queue:retry           Replay failed jobs from the configured queue
  schedule:run          Run due scheduled tasks
  cache:clear           Clear framework cache files
  config:cache          Write config cache marker (reserved for future boot optimization)
  doctor                Check the local Javelin environment
  logs                  Print recent application log lines
  docker                Build and manage the Docker Compose stack
  deploy:validate       Validate production configuration
  deploy:service        Generate a systemd unit file
  deploy:native-config  Generate GraalVM reachability metadata
  bench                 Run a small HTTP load test
  version               Show CLI version
  update                Check whether a newer Javelin CLI is available
  ai:install            Install AI assistant configuration
  ai:chat               Start an AI chat session
  ai:generate           Generate framework artifacts with AI assistance
  ai:explain            Explain a stacktrace or diagnostic file
```

`route:list` is an alias of `routes:list`. Every command below has its own section with examples and typical output.

---

## new — Create a workspace

Scaffolds a complete Javelin project in a new directory.

```bash
javelin new my-blog
```

```
Project created: my-blog (WEB template)
Next: cd my-blog && npm install && npm run build
Run 'javelin doctor' to verify the local environment.
```

For `api` and `minimal` the hints are `Next: cd <name> && javelin build` and `Then: javelin serve`. Every template also prints the doctor hint.

Every new project includes:

- Java skeleton: `pom.xml`, `Main.java`, `app/`, `routes/`, `config/`, `tests/`, `logback.xml`, `logback-prod.xml`, `config/native-image.txt`
- Secrets: `.env` with a random per-project `APP_KEY` (JWT signing); `.gitignore` excludes `.env`, `target/`, `node_modules/` and runtime dirs
- Agent instructions: `AGENTS.md` points AI agents at the version-matched [Agent Guide](agent-guide.md) and at `docs/` as the single source of truth; `README.md` links the same docs and the generated layout
- HTTP driver: Netty adapter dependency with `javelin.starter.http-driver: netty` in config
- Welcome page: `resources/views/welcome.peb` extends `resources/views/layouts/app.peb` and imports the reusable `resources/views/components/alert.peb` macro; the layout uses local `/css/app.css` and `/js/app.js` with an Alpine.js interaction
- JSON and sessions: `javelin-json-jackson` provider plus configurable `json.*` and `session.*` keys in `config/app.yaml`
- Frontend sources: `resources/assets/app.css` (Tailwind v4) and `resources/assets/app.js` (Alpine.js)
- Frontend build: `package.json`, `scripts/dev.mjs`, output into `public/css` and `public/js`
- Docker: `docker-compose.yml` (app + PostgreSQL + Valkey cache + NATS/JetStream), `Dockerfile` (asset build → jar → runtime), `.dockerignore`
- Frontend proxy: `nginx.conf` and `Caddyfile` (opt-in Compose profiles `--profile nginx` / `--profile caddy`)
- Install scripts: `install.sh`, `install.ps1`
- Build scripts: `build.sh`, `build.ps1` with `assets`, `java`, `all` modes; the Dockerfile calls these during `docker compose build`

### Options

| Flag | Description |
|---|---|
| `--force` | Allow writing into an existing directory and overwrite generated files |
| `--template <web\|api\|minimal\|saas>` | Pick the starter file set (default: `web`) |
| `--validation-rule <Name>` | Generate a specific starter validation rule (default: `AdultAgeRule`) |

```bash
javelin new --force my-blog
javelin new --template=api billing-api
javelin new --template=minimal tiny-app
javelin new --template=saas portal
javelin new --validation-rule TeenAgeRule teen-app
```

Templates:

| Template | Generates |
|---|---|
| `web` | Pebble views, local Tailwind/Alpine assets, Docker Compose and optional nginx/Caddy proxies |
| `api` | JSON handlers and routes; no frontend or Docker scaffold |
| `minimal` | The smallest compiling app: config, one JSON handler, routes and tests |
| `saas` | The `web` set plus a dashboard route/view and an example `BillingProvider` |

Every template produces a project that compiles and runs with `javelin serve`. A released CLI resolves framework dependencies from Maven Central; a source-built development CLI (`0.1.0-SNAPSHOT`) requires the framework artifacts to be installed locally.

The `package.json` scripts run with either `npm` or `bun`. For watch mode use `npm run dev`, or `bun run dev:bun` when only bun is installed. The Dockerfile builds assets with npm for reproducible images; locally either runtime works.

---

## serve — Production server

Starts the HTTP server for a packaged application. Run `javelin build` first if `target/` has no runnable jar. Blocks until Ctrl+C.

```bash
javelin serve
```

```
Server running: http://127.0.0.1:8080
Routes: 4 | Startup: 42ms
```

### Config

Reads `server.host` (default `127.0.0.1`) and `server.port` (default `8080`) from `config/app.yaml`:

```yaml
server:
  host: 127.0.0.1
  port: 8080
```

Bind `0.0.0.0` explicitly in containers and Compose deployments:

```yaml
server:
  host: 0.0.0.0
  port: 8080
```

`javelin serve --watch` prints the same file-watching notice as `javelin dev`; it does not watch files.

To override those values, pass system properties to the JVM when starting the jar directly:

```bash
java -Djavelin.root=/app -Dserver.port=9000 -jar target/my-blog-1.0.0-SNAPSHOT.jar serve
```

The `javelin` launcher forwards its arguments to the application command; it does not accept `-D` JVM options. It does accept the global `--project <dir>` option before the command name.

---

## dev — Development guidance

Prints development guidance. The current CLI does not watch files or restart the server; rebuild with `javelin build` and restart `javelin serve` after changes.

```bash
javelin dev
```

```
Development mode: file watching is not implemented yet.
Rebuild with `javelin build` and restart `javelin serve` after changes.
```

---

## make:controller — Generate a controller

Scaffolds a route handler class with an example multipart upload method. All `make:*` generators refuse to overwrite an existing file unless `--force` is passed; `make:view` additionally accepts `--layout <name>` (default `layouts/app`).

```bash
javelin make:controller UserController
```

```
Controller created: app/controllers/UserController.java
```

Generated file (`app/controllers/UserController.java`):

```java
package app.controllers;

import io.javelin.core.Request;
import io.javelin.core.Response;

import java.nio.file.Path;

public final class UserController {
    public Response index(Request request) {
        Path saved = request.saveFile("file", Path.of("storage/uploads")).orElseThrow();
        // Example: user.fill(Map.of("avatar_path", saved.toString())); user.save();
        return Response.text("UserController ready");
    }
}
```

### Route registration

After generating, register the controller routes:

```java
import app.controllers.UserController;

UserController users = app.make(UserController.class);
app.router().get("/users", users::index);
```

---

## make:model — Generate a model

Scaffolds a domain model class extending `Model`.

```bash
javelin make:model Product
```

```
Model created: app/models/Product.java
```

Generated file (`app/models/Product.java`):

```java
package app.models;

import io.javelin.core.Database;
import io.javelin.core.Model;

public final class Product extends Model {
    public Product(Database database) {
        super(database);
    }

    public Product(Database database, Long id) {
        super(database, id);
    }

    // Use fill(...) or forceFill(...) with fillable()/guarded() for mass assignment.
    // Override casts() when you want date, enum, or scalar fields to hydrate from strings.
    // Override attributes() only when you want to expose a custom computed map.
}
```

---

## make:service — Generate a service

Scaffolds a service class for business logic.

```bash
javelin make:service PaymentService
```

```
Service created: app/services/PaymentService.java
```

```java
package app.services;

public final class PaymentService {
    public String name() {
        return "PaymentService";
    }
}
```

---

## make:provider — Generate a service provider

Scaffolds a service provider and a versioned manifest for distribution.

```bash
javelin make:provider Billing
```

Creates:

- `app/providers/BillingProvider.java`
- `modules/billing/provider.json` with name, `providerClass`, version and compatibility bounds

```java
package app.providers;

import io.javelin.core.Application;
import io.javelin.core.ServiceProvider;

public final class BillingProvider implements ServiceProvider {
    @Override
    public void register(Application app) {
        // app.singleton(InvoiceService.class, InvoiceService::new);
    }
}
```

Register it in `config/app.yaml` or enable its manifest through `provider.enabled`.

---

## make:middleware — Generate middleware

```bash
javelin make:middleware Audit
```

Creates `app/middleware/AuditMiddleware.java` implementing `Middleware`. Register it with `app.router().middleware(new AuditMiddleware())`.

---

## make:view — Generate a Pebble view

```bash
javelin make:view users/index
javelin make:view users/show --layout layouts/dashboard
```

Creates `resources/views/users/index.peb` extending `layouts/app` by default. Paths are relative to `resources/views`; `..` segments are rejected. Pass `--force` to overwrite.

---

## make:job — Generate a queued job

```bash
javelin make:job SendEmail
```

Creates `app/jobs/SendEmailJob.java` with a `SUBJECT` of `send_email` and a `Job.of(payload)` factory. Register a handler for that subject with `JobHandlerRegistry` during boot.

---

## provider:install — Install a provider

```bash
javelin provider:install billing                       # local modules/billing
javelin provider:install com.example:billing:1.2.0     # jar from ~/.m2
```

For Maven coordinates the command copies the jar into `modules/<artifact>/`, reads `META-INF/javelin/provider.json`, adds a POM dependency and enables the provider class in `config/app.yaml`.

---

## provider:list — Inspect providers

```bash
javelin provider:list
```

Prints each discovered provider with version, status, class and dependencies, plus any conflicts (duplicates, incompatible versions, missing dependencies or cycles).

---

## module:list / module:add / module:remove / module:update — Manage modules

Official modules are listed with their install status:

```bash
javelin module:list
```

`module:add` edits `pom.xml` and registers the provider class in `config/app.yaml`. It resolves dependencies through Maven unless `--no-resolve` is passed. Third-party coordinates are accepted as `group:artifact[:version]`.

```bash
javelin module:add mail
javelin module:add com.example:billing:1.2.0
javelin module:add queue-nats --version 1.0.0 --no-resolve
javelin module:update mail --version 1.0.0
javelin module:remove mail
```

Versions default to the project's `<javelin.version>` property. Released module versions whose major/minor differ from the CLI version are rejected. Duplicate registrations are skipped, and a failed edit restores both files. Maven remains responsible for transitive dependencies.

---

## make:module — Generate a module

Creates a service-provider stub for a feature module. Workspace projects use a flat layout, so no `src/` tree is generated.

```bash
javelin make:module Payment
```

```
Created: modules/PaymentModule
```

The generated `modules/PaymentModule/PaymentModule.java` declares package `modules.paymentmodule`. Add that class name to `providers:` in `config/app.yaml` to activate it; generated POMs compile `modules/**/*.java`.

---

## make:migration — Generate a migration

Creates a timestamped YAML migration file.

```bash
javelin make:migration create_users_table --table users
```

```
Migration created: database/migrations/20250101000001_create_users_table.yml
```

The default `--type` is `create-table`, so the generated YAML is:

```yaml
name: create_users_table
type: create-table
table: users
up:
  - sql: |
      create table users (
          id bigint generated by default as identity primary key,
          name varchar(255)
      )
down:
  - sql: drop table users
```

### Migration types

```bash
# Table creation scaffold (default)
javelin make:migration create_users_table --type create-table --table users --columns "name varchar(255)"

# Column addition scaffold
javelin make:migration add_avatar_to_users --type add-column --table users --column avatar_path --datatype "varchar(512)"

# Data seed scaffold
javelin make:migration seed_users --type seed --table users

# Raw SQL scaffold
javelin make:migration custom_sql --type generic
```

**add-column** output:

```yaml
name: add_avatar_to_users
type: add-column
table: users
column: avatar_path
datatype: varchar(512)
up:
  - sql: alter table users add column avatar_path varchar(512)
down:
  - sql: alter table users drop column avatar_path
```

**seed** output:

```yaml
name: seed_users
type: seed
table: users
up:
  - sql: |
      insert into users (name)
      values ('Example row')
down:
  - sql: delete from users where name = 'Example row'
```

Filenames use `yyyyMMddHHmmss_<snake_case_name>.yml`; pass `--force` to overwrite an existing file. See [Database Migration](modules/db-migration.md) for the YAML contract and dialects.

---

## migrate — Run pending migrations

Executes all migration files that have not yet been applied.

```bash
javelin migrate
```

```
Migrated: 20250101000001 Create users table
Migrated: 20250101000002 Add avatar_path to users
Migrated: 20250101000003 Seed users table
```

### What happens

1. Reads all `.yml` files from `database/migrations/` sorted by filename.
2. Checks the `javelin_migrations` table for already-applied files.
3. Executes each pending migration's `up` statements in a single transaction per file.
4. Records each applied migration in `javelin_migrations`.
5. Returns the list of applied migration names.

### On first run

The `migrate` command automatically creates the `javelin_migrations` tracking table if it does not exist:

```sql
create table if not exists javelin_migrations (
    id bigint generated by default as identity primary key,
    migration_name varchar(255) not null unique,
    batch integer not null,
    ran_at timestamp not null
);
```

Dialect-specific variants live in `MigrationDialects`; a custom dialect can be supplied through `MigrationRunner`.

---

## migrate:rollback — Roll back migrations

Reverts the last batch of migrations.

```bash
javelin migrate:rollback
```

```
Rolled back: 20250101000003 Seed users table
Rolled back: 20250101000002 Add avatar_path to users
```

Each migration's `down` statements are executed in reverse order. A "batch" is all migrations applied in a single `migrate` run.

---

## routes:list — Display registered routes

Lists all registered routes with their HTTP method, path and optional route name.

```bash
javelin routes:list
```

```
Method   Path                                 Name
GET      /                                    
GET      /health                              
GET      /users                                
GET      /users/{id}                          users.show
```

`route:list` is an alias of `routes:list`. The command boots the application first, so it reflects provider-registered routes as well as those in `routes/web.java`.

---

## seed — Run database seeds

Executes all pending seed-type migrations.

```bash
javelin seed
```

```
Seeded: 20250101000003 Seed users table
```

---

## test — Run tests

Delegates to Maven to run the test suite.

```bash
javelin test
```

```
[INFO] Scanning for projects...
[INFO] Running tests...
[INFO] Tests run: 42, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

The command runs `mvn test` and does not forward Maven properties. To select a test class, run Maven directly:

```bash
mvn -Dtest=UserControllerTest test
```

---

## build — Package the application

Builds the project into a runnable JAR with `mvn package`. This compiles the app and runs its tests.

```bash
javelin build
```

```
[INFO] Building jar: target/my-blog-1.0.0-SNAPSHOT.jar
[INFO] BUILD SUCCESS
```

Run `mvn clean package` when `target/classes` contains stale classes from an IDE. For a faster build without tests, run `mvn package -DskipTests` directly.

---

## native — Build a GraalVM native image

Builds a native executable using GraalVM `native-image`. Requires GraalVM JDK to be installed.

```bash
javelin native
```

```
[INFO] Building native image...
[INFO] ====================================================================
[INFO] Produced artifacts:
[INFO] target/javelin-app (executable) — 18 MB
[INFO] ====================================================================
[INFO] BUILD SUCCESS
```

Run the native binary directly:

```bash
./target/javelin-app
```

---

## queue:work — Process the queue

Starts a worker that processes queued jobs.

```bash
javelin queue:work            # run until interrupted
javelin queue:work --once     # process one job in the foreground and exit
```

```
Queue worker started. Processing jobs...
[2025-01-01T12:00:00] Processed: send-welcome-email-42
[2025-01-01T12:00:01] Processed: generate-report-17
^C
Shutting down queue worker...
```

---

## queue:status — Check queue status

Displays the current state of the queue.

```bash
javelin queue:status
```

```
Queue: FileQueue
  Pending: 12
  Failed: 2
  Handlers: 3
```

---

## queue:failed — List failed jobs

```bash
javelin queue:failed
```

```
abc123  emails.welcome  attempts=3
def456  invoices.send  attempts=5
```

Read-only inspection for the file, database, Valkey and RabbitMQ backends. NATS has no failed-job store.

---

## queue:retry — Replay failed jobs

```bash
javelin queue:retry                 # replay every failed job in the backend
javelin queue:retry <failed-id>     # replay one job
```

The file, database, Valkey and RabbitMQ adapters keep a durable failed-job store (RabbitMQ uses the `javelin.jobs.failed` queue). NATS does not, so the command reports that no failed jobs are available instead of inventing an id.

---

## schedule:run — Run scheduled tasks

Executes all due scheduled tasks.

```bash
javelin schedule:run
```

```
[2025-01-01T12:00:00] Running: cleanup-expired-sessions
[2025-01-01T12:00:00] Running: send-daily-digest
```

---

## cache:clear — Clear framework cache files

Deletes everything under `storage/cache/` (keeps the directory itself).

```bash
javelin cache:clear
```

```
Cache cleared
```

---

## config:cache — Cache configuration

Writes a `generated=true` marker to `storage/cache/config.cache`. The file is a placeholder for future boot-time config caching; the runtime still reads `config/` and `.env` on every start.

```bash
javelin config:cache
```

```
Config cached
```

---

## doctor — System diagnostics

Runs a series of checks on the environment and configuration.

```bash
javelin doctor
```

```
Javelin Doctor
══════════════
Java: 25
OK   pom.xml
OK   config/app.yaml
OK   .env
OK   storage
```

`doctor` prints the Java runtime version, checks `pom.xml`, `config/app.yaml`, `.env` and `storage`, and reports production-validation findings. It does not probe the database or count migration files; database settings live in `config/app.yaml` under `database.*` (see [Database JDBC](modules/db-jdbc.md)).

---

## logs — Print recent log lines

```bash
javelin logs
javelin logs --lines 200
javelin logs --path storage/logs/worker.log
```

Reads `storage/logs/app.log` by default and prints the last 50 lines. The command is file-based: use your log shipper for live follow or rotation.

---

## docker build / docker up / docker down — Compose stack

```bash
javelin docker build
javelin docker up
javelin docker up --profile nginx
javelin docker down
```

These delegate to `docker compose`, using `docker-compose.yml` in the project root. Without a profile no reverse proxy starts. Docker must be installed and running; the CLI reports an actionable error when the binary is missing. Docker scaffolding is generated by the `web` and `saas` templates.

---

## version — Show version

```bash
javelin version
```

```
Javelin CLI 1.0.0
```

```bash
javelin --version
```

```
Javelin CLI 1.0.0
```

---

## update — Check for a newer CLI

```bash
javelin update
javelin update --tag v1.0.0
```

Prints the current and latest release with the verified installer command. Replacement itself is performed by `install.sh --update` or `install.ps1 -Update`, which verify the SHA-256 checksum before installing.

---

## AI Commands

### ai:install — Configure AI

Creates `.javelin/ai.properties` with default configuration.

```bash
javelin ai:install
```

```
AI tooling installed: .javelin/ai.properties
```

Generated file (`.javelin/ai.properties`):

```properties
provider=openai-compatible
base_url=http://127.0.0.1:11434/v1
chat_path=/chat/completions
model=
api_key=
system=
timeout_seconds=60
```

### ai:chat — Chat with AI

Sends a prompt to the configured AI provider.

```bash
javelin ai:chat "generate a UserController with validation"
```

```
AI: Here's a UserController with validation:

public final class UserController {
    public Response store(Request request) {
        Validation.of(request.input())
            .required("name")
            .email("email")
            .minLength("password", 8)
            .validate();

        return Response.json(Map.of("created", true), 201);
    }
}
```

Streaming mode:

```bash
javelin ai:chat --stream "write a poem about Java"
```

```
AI: Java, mighty and evergreen...
     (tokens stream in real-time)
```

### ai:generate — Generate a module

Uses AI to generate a complete module.

```bash
javelin ai:generate "blog module with posts and comments"
```

```
AI generated module: modules/javelin-blog/
  pom.xml
  src/main/java/io/javelin/blog/
    BlogServiceProvider.java
    Post.java
    Comment.java
    BlogController.java
Module created successfully.
```

### ai:explain — Explain code

Sends the current project context to AI for explanation.

```bash
javelin ai:explain "how does routing work"
```

```
AI: Javelin routing works through the Router class. Routes are registered
via app.router().get("/path", handler) and matched in order using regex
compilation. Path parameters like {id} are extracted and available via
request.param("id"). Middleware wraps each route through a recursive
dispatch chain in HttpKernel.
```

---

## deploy:validate — Check production configuration

Reports `ERROR` and `WARN` findings from `ProductionValidator`. Fix errors before deploying.

```bash
javelin deploy:validate
```

## deploy:service — Generate a systemd unit

Writes `deploy/<app>.service`. Defaults are `--app javelin` and `--user javelin`.

```bash
javelin deploy:service --app billing --user javelin
sudo cp deploy/billing.service /etc/systemd/system/
sudo systemctl enable --now billing
```

## deploy:native-config — Generate GraalVM metadata

Writes reachability metadata under `resources/META-INF/native-image/javelin/`. Add classes and resource patterns explicitly; there is no scanning.

```bash
javelin deploy:native-config --class app.providers.BillingProvider --resource 'errors/.*'
```

## bench — Small HTTP load test

Defaults are `--url http://127.0.0.1:8080/health`, `--concurrency 10` and `--seconds 5`.

```bash
javelin bench --url http://127.0.0.1:8080/health --concurrency 20 --seconds 10
```

See [Deployment](deployment.md) for benchmarking methodology and [Agent Guide](agent-guide.md) for the docs-first workflow agents must follow.

---

## System property overrides

`-D` options are JVM system properties, not `javelin` CLI options. Pass them to `java` when you start the jar directly:

```bash
java -Djavelin.root=/var/www/my-app -Dserver.port=9000 \
  -jar target/my-blog-1.0.0-SNAPSHOT.jar serve
```

`javelin.root` overrides root resolution (see `Javelin.resolveRoot`); config keys such as `server.port` can also be set through `.env` or `config/app.yaml`. The CLI itself accepts the global `--project <dir>` option before the command name, for example `javelin --project /var/www/my-app routes:list`.

## Exit codes

`ConsoleKernel` returns the picocli exit code unchanged: `0` on success and picocli's non-zero code for parse or execution errors. Commands that fail with a `CliException` print an actionable fix and exit with `1`.

## Command summary

| Command | Description |
|---|---|
| `new` | Create a new workspace |
| `serve` | Start production server |
| `dev` | Print development guidance (no watcher yet) |
| `routes:list` / `route:list` | List all registered routes |
| `make:controller` | Scaffold a controller |
| `make:service` | Scaffold a service |
| `make:model` | Scaffold a model |
| `make:provider` | Scaffold a service provider and manifest |
| `make:middleware` | Scaffold HTTP middleware |
| `make:view` | Scaffold a Pebble view |
| `make:job` | Scaffold a queued job definition |
| `provider:install` | Install a local or Maven provider |
| `provider:list` | List providers and conflicts |
| `module:list` | List official modules and install status |
| `module:add` | Add a module dependency and provider |
| `module:remove` | Remove a module dependency and provider |
| `module:update` | Change an installed module version |
| `make:module` | Scaffold a module |
| `make:migration` | Scaffold a YAML migration |
| `migrate` | Run pending migrations |
| `migrate:rollback` | Roll back last migration batch |
| `seed` | Run database seeds |
| `test` | Run the test suite |
| `build` | Package the application |
| `native` | Build GraalVM native image |
| `queue:work` | Process the job queue |
| `queue:status` | Show queue status |
| `queue:failed` | List failed jobs |
| `queue:retry` | Replay failed jobs |
| `schedule:run` | Run scheduled tasks |
| `cache:clear` | Clear application cache |
| `config:cache` | Cache configuration |
| `doctor` | System diagnostics |
| `logs` | Print recent application log lines |
| `docker build\|up\|down` | Delegate to Docker Compose |
| `deploy:validate` | Validate production configuration |
| `deploy:service` | Generate a systemd unit |
| `deploy:native-config` | Generate GraalVM reachability metadata |
| `bench` | Run a small HTTP load test |
| `version` | Show version |
| `update` | Check for a newer CLI release |
| `ai:install` | Configure AI provider |
| `ai:chat` | Chat with AI |
| `ai:generate` | Generate a module via AI |
| `ai:explain` | Explain code via AI |
