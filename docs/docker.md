# Docker Tutorial

This tutorial runs a generated Javelin application with PostgreSQL, Valkey, NATS JetStream, and an OpenTelemetry collector using the Docker Compose stack included in the `web` and `saas` templates.

## Prerequisites

- Docker Engine or Docker Desktop with Compose v2 (`docker compose version`)
- A generated `web` or `saas` application. The `api` and `minimal` templates are backend-only and do not include Docker files.

## 1. Create the application

```bash
javelin new my-app --template=web
cd my-app
```

You do not need to run `install.sh` or build assets first; the Docker build runs both stages.

## 2. Start the stack

```bash
docker compose up --build
```

The first build compiles the frontend assets, packages the application jar, and creates the runtime image. When the services are healthy, open:

```text
http://127.0.0.1:8080
http://127.0.0.1:8080/health
```

`/health` returns `{"status":"ok"}`.

## What starts

| Service | Purpose | Host port |
|---|---|---|
| `app` | Javelin application in production mode | `8080` |
| `db` | PostgreSQL 16 | internal only |
| `valkey` | Valkey cache | `127.0.0.1:6379` |
| `nats` | NATS JetStream queue | `127.0.0.1:4222`, monitoring `8222` |
| `otel-collector` | OpenTelemetry collector | `127.0.0.1:4317`, `4318` |
| `nginx` | Optional reverse proxy | `8081` |
| `caddy` | Optional reverse proxy | `8082` |

The app waits for the database, Valkey, and NATS health checks before starting. Compose sets:

```text
APP_ENV=prod
DATABASE_HOST=db
DATABASE_PORT=5432
CACHE_DRIVER=valkey
QUEUE_DRIVER=nats
TRACING_DRIVER=otel
```

The generated `Dockerfile` has three stages:

1. Node builds Tailwind CSS and the Alpine.js bundle.
2. Maven packages the application jar.
3. A Java 25 JRE runs the jar with `serve`.

## 3. Configure local values

Compose reads `.env` for the published app port and database password:

```bash
SERVER_PORT=8090
DB_PASSWORD=change-me
```

```bash
docker compose up --build
```

The database stores its data in the `pgdata` volume, Valkey in `valkeydata`, and NATS in `natsdata`. To reset all three:

```bash
docker compose down -v
```

## 4. Rebuild and inspect

After changing Java, templates, or assets:

```bash
docker compose up --build
```

Useful commands:

```bash
docker compose ps
docker compose logs -f app
docker compose logs -f db
docker compose down
```

## 5. Add a reverse proxy

Start nginx or Caddy with an optional Compose profile:

```bash
docker compose --profile nginx up --build    # http://127.0.0.1:8081
docker compose --profile caddy up --build    # http://127.0.0.1:8082
```

Both proxies forward `X-Forwarded-*` headers to the app. The generated configuration trusts Docker bridge networks so client IPs resolve correctly.

## 6. Run without Docker

For local development, the generated app can run directly:

```bash
./install.sh          # Windows: .\install.ps1
javelin serve
```

Without Compose, the generated config defaults to an in-memory cache and a file queue, and PostgreSQL must be reachable at the configured host/port. This is the fastest loop for editing Java or templates because it does not rebuild a container image.

## Troubleshooting

### Port already in use

Change the published app port (and the proxy ports if used):

```bash
SERVER_PORT=8090 docker compose up --build
```

### App exits while services are starting

Check the dependency health:

```bash
docker compose ps
docker compose logs db valkey nats
```

The application waits for `db`, `valkey`, and `nats` to become healthy.

### Database password changed after the first run

The PostgreSQL volume keeps the original password. Recreate the stack with a fresh volume:

```bash
docker compose down -v
DB_PASSWORD=new-secret docker compose up --build
```

### Docker files are missing

Only the `web` and `saas` templates generate `Dockerfile`, `docker-compose.yml`, proxy configs, and the OpenTelemetry collector config. Recreate the project with `--template=web` or `--template=saas`.

## Next steps

- [Deployment](deployment.md) — production tuning, proxies, health checks, and benchmarks.
- [Installation](installation.md) — CLI installation, Maven coordinates, and source builds.
- [Application Flow](application-flow.md) — boot sequence and request lifecycle.
