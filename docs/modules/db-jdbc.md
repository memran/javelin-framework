# Database JDBC Module

Artifact: `io.github.memran:javelin-db-jdbc`

`javelin-db-jdbc` provides a HikariCP-backed JDBC database implementation, a YAML migration runner, and a service provider for core wiring.

## JdbcDatabase

`JdbcDatabase` implements the `Database` contract using HikariCP connection pooling.

```java
HikariConfig hikariConfig = new HikariConfig();
hikariConfig.setJdbcUrl("jdbc:postgresql://localhost:5432/myapp");
hikariConfig.setUsername("user");
hikariConfig.setPassword("pass");
hikariConfig.setMaximumPoolSize(10);

JdbcDatabase db = new JdbcDatabase(hikariConfig);
```

- `new JdbcDatabase(HikariConfig config)` -- creates a database instance backed by a HikariCP connection pool.
- `db.dataSource()` -- returns the underlying `javax.sql.DataSource` (a HikariCP instance) for direct JDBC access.

### Database operations

```java
// Fluent queries
QueryBuilder qb = db.table("users");
List<Map<String, Object>> users = qb.where("active", true).get();
Optional<Map<String, Object>> user = qb.where("email", "alice@example.com").first();

// Pagination
List<Map<String, Object>> page2 = db.table("users").paginate(2, 20);

// Insert
long newId = db.table("users").insert(Map.of("name", "Alice", "email", "alice@example.com"));

// Update
int updated = db.table("users").where("id", 1).update(Map.of("name", "Bob"));

// Delete
int deleted = db.table("users").where("id", 1).delete();

// Raw SQL (DDL / migration runner only; values cannot be bound here)
int affected = db.execute("DELETE FROM sessions WHERE expires < NOW()");

// Parameterized writes (values are bound, never concatenated)
int bumped = db.execute(
    "update users set age = age + ? where age < ?", List.of(5, 30));

// Raw parameterized SQL (values are bound, never concatenated)
List<Map<String, Object>> rows = db.select(
    "select id, email from users where active = ?", List.of(true));

// Typed mapping without an ORM: you own the lambda, no reflection
List<String> emails = db.select(
    "select email from users where active = ?", List.of(true),
    row -> (String) row.get("email"));

// Transactions
String result = db.transaction(database -> {
    long orderId = database.table("orders").insert(Map.of("total", 100));
    database.table("logs").insert(Map.of("order_id", orderId, "action", "created"));
    return "completed";
});

// Close
db.close();
```

### QueryBuilder

`QueryBuilder` provides a fluent interface for table queries.

```java
QueryBuilder qb = db.table("products");

// Filter
qb.where("category", "electronics");
qb.where("price", 100); // adds to WHERE clause (ANDed)
qb.whereIn("status", List.of("active", "trial"));
qb.whereNull("deleted_at");
qb.whereNotNull("email");

// Projection, ordering and slicing
qb.select("id", "name", "price");
qb.orderBy("price");       // ascending
qb.orderByDesc("created_at");
qb.limit(20).offset(40);

// Single result
Optional<Map<String, Object>> product = qb.first();

// Multiple results
List<Map<String, Object>> products = qb.get();

// Aggregates
long total = db.table("products").where("category", "electronics").count();
boolean any = db.table("products").where("category", "electronics").exists();

// Lookup by primary key
Optional<Map<String, Object>> row = db.table("products").find(7L);

// Paginated results
List<Map<String, Object>> page = qb.paginate(1, 10); // page 1, 10 per page

// Insert
long id = qb.insert(Map.of("name", "Widget", "price", 9.99));

// Update (with WHERE already set)
int updated = qb.update(Map.of("price", 12.99));

// Delete (with WHERE already set)
int deleted = qb.delete();
```

- `builder.where(column, value)` -- adds a `column = ?` condition. Can be called multiple times (conditions are ANDed).
- `builder.whereIn(column, values)` -- adds a `column IN (...)` condition. Rejects an empty list.
- `builder.whereNull(column)` / `builder.whereNotNull(column)` -- adds an `IS NULL` / `IS NOT NULL` condition.
- `builder.select(columns...)` -- narrows the returned columns (default `*`).
- `builder.orderBy(column)` / `builder.orderByDesc(column)` -- orders ascending / descending. Repeat for secondary keys.
- `builder.limit(n)` / `builder.offset(n)` -- caps / skips rows for `get()`. `first()` always applies `LIMIT 1`; `paginate()` overrides both.
- `builder.first()` -- returns the first matching row as `Optional<Map<String, Object>>`.
- `builder.get()` -- returns all matching rows as `List<Map<String, Object>>`.
- `builder.count()` -- returns the matching row count via `SELECT COUNT(*)`.
- `builder.exists()` -- returns true when at least one row matches via a `LIMIT 1` query.
- `builder.find(id)` -- shortcut for `where("id", id).first()`.
- `builder.paginate(page, perPage)` -- returns a page of results using LIMIT/OFFSET.
- `builder.insert(values)` -- inserts a row and returns the generated key.
- `builder.update(values)` -- updates matching rows and returns the count.
- `builder.delete()` -- deletes matching rows and returns the count.

Table, column and ordering identifiers are validated (`[A-Za-z_][A-Za-z0-9_]*`, with `.` for `table.column` and `*` for `select("*")`) and rejected with `IllegalArgumentException`; values are always bound through prepared statements, never concatenated.

## MigrationRunner

`MigrationRunner` manages database schema changes through YAML migration files.

```java
MigrationRunner runner = new MigrationRunner(database, Path.of("database/migrations"));

// Run pending migrations
List<String> applied = runner.migrate();

// Roll back the last batch
List<String> rolledBack = runner.rollback();

// List migration files
List<Path> files = runner.migrationFiles();
```

- `new MigrationRunner(Database, Path)` -- creates a runner that reads YAML migration files from the given directory.
- `runner.migrate()` -- runs all pending migrations in order. Each migration is a YAML file with `name`, `up`, and `down` keys. Applied migrations are recorded in the `javelin_migrations` table.
- `runner.rollback()` -- rolls back the last batch of migrations by executing their `down` statements in reverse order.
- `runner.migrationFiles()` -- lists migration files sorted by filename (which should be timestamped for ordering).

### Migration YAML format

```yaml
# database/migrations/20240101000001-create-users.yml
name: Create users table
up:
  - |
    CREATE TABLE users (
      id BIGSERIAL PRIMARY KEY,
      name VARCHAR(255) NOT NULL,
      email VARCHAR(255) NOT NULL UNIQUE,
      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    )
down:
  - DROP TABLE IF EXISTS users
```

Additional migration templates generated by `javelin make:migration`:

- `--type create-table --table users` -- scaffolds a CREATE TABLE migration.
- `--type add-column --table users --column avatar_path` -- scaffolds an ALTER TABLE migration.
- `--type seed --table users` -- scaffolds a data seed migration.

```yaml
# Generated by: javelin make:migration --type add-column --table users --column avatar_path
name: Add avatar_path to users
up:
  - ALTER TABLE users ADD COLUMN IF NOT EXISTS avatar_path VARCHAR(500)
down:
  - ALTER TABLE users DROP COLUMN IF EXISTS avatar_path
```

## JdbcDatabaseServiceProvider

`JdbcDatabaseServiceProvider` binds the database into the container.

```java
JdbcDatabaseServiceProvider provider = new JdbcDatabaseServiceProvider();
provider.register(app);
```

- `provider.register(app)` -- reads `database.connections.<name>.*`, builds one bounded HikariCP-backed `JdbcDatabase` per connection, and registers a `DatabaseManager`. The connection named by `database.default` is also bound as `Database`. It registers `MigrationRunner` and query timing alongside them.

### Connection configuration

```yaml
database:
  default: primary
  migrations_dir: database/migrations
  query:
    timing: true          # log slow queries
    slow_ms: 100          # threshold in milliseconds
    log_all: false        # also log every query at DEBUG
  connections:
    primary:
      driver: postgresql
      url: ${DATABASE_URL}          # optional; built from host/port/database when absent
      host: localhost
      port: 5432
      database: app
      username: ${DB_USERNAME}
      password: ${DB_PASSWORD}
      max_pool_size: 10
      minimum_idle: 2
      connection_timeout_ms: 5000
      idle_timeout_ms: 300000
      max_lifetime_ms: 1800000
    reporting:
      driver: sqlite
      database: reports.db
      max_pool_size: 2
```

| Key | Default |
|---|---|
| `database.default` | `default` (falls back to the first configured connection) |
| `database.connections.<name>.driver` | `h2` |
| `database.connections.<name>.url` | built from `driver://host:port/database`; SQLite uses `jdbc:sqlite:<database>` |
| `database.connections.<name>.max_pool_size` | `10` (also accepts legacy `database.pool.max`) |
| `database.connections.<name>.minimum_idle` | `0` |
| `database.connections.<name>.connection_timeout_ms` | `30000` |
| `database.connections.<name>.idle_timeout_ms` | `600000` |
| `database.connections.<name>.max_lifetime_ms` | `1800000` |
| `database.query.timing` | `true` |
| `database.query.slow_ms` | `100` |
| `database.query.log_all` | `false` |

The legacy flat keys (`database.driver`, `database.host`, `database.port`, `database.database`, `database.url`, `database.username`, `database.password`) still work when no `database.connections.*` keys are present.

### Named connections and timing

```java
DatabaseManager manager = app.make(DatabaseManager.class);
Database reporting = manager.database("reporting");
Database primary = manager.defaultDatabase();
String defaultName = manager.defaultName();
Set<String> names = manager.names();
manager.close();

// SqlTimer wraps every SELECT/INSERT/UPDATE/DELETE and raw execute call.
// Slow queries are logged through the core Logger with sql and duration_ms fields.
QueryTimingConfig timing = QueryTimingConfig.from(app.config());
QueryTimingConfig off = QueryTimingConfig.disabled();
SqlTimer timer = new SqlTimer(app.make(Logger.class), timing);
JdbcDatabase jdbc = (JdbcDatabase) manager.defaultDatabase();
JdbcDatabase direct = new JdbcDatabase(jdbc.dataSource(), timer);
```

`JdbcDatabase.transaction()` reuses the current thread's transaction when called from inside another transaction, so nested calls do not open a second connection. Transaction state is held in a `ThreadLocal`; keep a transaction on one thread and do not hand the work to child virtual threads. Pools are bounded by `max_pool_size`, which is the intended way to protect the database under virtual-thread request handling.

## Notes

- PostgreSQL, MySQL/MariaDB and SQLite JDBC drivers are bundled with this module.
- Uses prepared statements for all parameterized queries.
- Migration files are YAML documents with `name`, `up`, and `down` keys; see [DB Migration](db-migration.md).
- The console generator can scaffold `create-table`, `add-column`, and `seed` migration shapes.
- Keep table and column names validated or framework-controlled.
