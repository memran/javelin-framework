# Observability Module

Artifact: `io.github.memran:javelin-observability`

`javelin-observability` adds built-in health, readiness and metrics endpoints plus a small metrics registry and tracing contract.

## Endpoints

Registered automatically by `ObservabilityServiceProvider`:

| Path | Response |
|---|---|
| `GET /health` | liveness status and checks; `503` when a check is down |
| `GET /ready` | readiness status; `503` when not ready |
| `GET /metrics` | JSON metrics, runtime, startup timings and DB pool stats |

With `Accept: text/plain`, `/metrics` returns a Prometheus-compatible text exposition (`Content-Type: text/plain; version=0.0.4; charset=utf-8`). Paths are configurable:

```yaml
observability:
  enabled: true
  health_path: /health
  ready_path: /ready
  metrics_path: /metrics
  tracing: none      # none | log | otel
```

## Metrics

```java
import io.javelin.observability.Observability;

MetricsRegistry metrics = Observability.metrics();
metrics.increment("emails.sent");
metrics.increment("emails.sent", 5);
long sent = metrics.counter("emails.sent");
metrics.gauge("queue.depth", 12);
Number depth = metrics.gauge("queue.depth");
Set<String> counters = metrics.counterNames();
Map<String, Object> snapshot = metrics.snapshot();

HealthRegistry health = Observability.health();
Map<String, Health> live = health.liveness();
Map<String, Health> ready = health.readiness();
boolean readyNow = health.isReady();
Health ok = Health.up();
boolean healthy = ok.healthy();

Observability.use(metrics, health, Observability.tracer());
Map<String, Object> stages = StartupProfile.snapshot();
RuntimeSnapshot runtime = RuntimeSnapshot.capture();
Map<String, Object> runtimeMap = runtime.toMap();
List<PoolStats> pools = DbPoolStats.collect(app);
```

Every request increments `http.requests` and `http.response.<status>`. The metrics endpoint also reports JVM heap/non-heap, thread counts, virtual-thread scheduler parallelism, startup milestones and HikariCP active/idle/max connections per configured database.

The text view normalizes names to `javelin_<name>` (dots become underscores), emits `HELP` and `TYPE` lines from the registry's counter/gauge types, prefixes runtime and startup values with `javelin_runtime_` / `javelin_startup_`, and labels pool gauges as `javelin_db_pool_active{pool="primary"}`. Non-numeric values such as `started_at` stay in the JSON view and are omitted from text. Register application gauges with `Observability.metrics().gauge("static.etag.hit_rate", resolver.etagStats().hitRate())`; they appear as `javelin_static_etag_hit_rate`. No Prometheus client library is required.

## Health checks

```java
Observability.health().live("custom", () -> Health.up(Map.of("detail", 1)));
Observability.health().ready("database", () -> {
    try {
        app.make(Database.class).table("javelin_migrations").first();
        return Health.up();
    } catch (RuntimeException exception) {
        return Health.down("database unreachable");
    }
});
```

Built-in liveness checks cover heap usage and thread count; a default readiness check reports the application as up.

## Tracing

`Tracer` is a small span contract:

```java
Observability.tracer().span("import.users", () -> importer.run());
Observability.tracer().run("import.users", () -> importer.run());
StartupProfile.stage("migrations");
```

- `none` — no-op tracer (default),
- `log` — logs span durations through the structured logger,
- `otel` — uses OpenTelemetry's global tracer when `opentelemetry-api` is present.

The OTel API dependency is optional, so applications that do not use tracing do not pay for it. Javelin does **not** install an OTel SDK or exporter: `tracing: otel` alone records spans into `GlobalOpenTelemetry` but exports nothing. Applications must add `opentelemetry-sdk` plus an exporter (for example OTLP or Jaeger) and initialize `GlobalOpenTelemetry` during their own bootstrap, before Javelin providers boot. Without that setup, use `tracing: log` to see span durations in the structured logs.

The demo app wires this in `app/providers/TracingProvider.java`. Set `TRACING_DRIVER=otel` and `OTEL_EXPORTER_OTLP_ENDPOINT` (for example `http://localhost:4317`) to export spans over OTLP/gRPC, then call `GET /demo/tracing`. The same provider installs an OTLP metrics pipeline (`SdkMeterProvider` + 15s `PeriodicMetricReader`) against the same endpoint and records a `javelin.demo.startup` counter, so the collector receives metrics alongside traces. With no endpoint configured the adapter stays inactive and local runs need no collector.

The demo Compose stack includes an `otel-collector` service with trace and metrics pipelines to the debug exporter, and the app is configured to send spans and metrics to it. After `docker compose -f demo-app/docker-compose.yml up --build`, call `/demo/tracing` and watch the spans and `javelin.demo.startup` metrics with `docker compose -f demo-app/docker-compose.yml logs -f otel-collector`. Generated projects get the same collector and `otel-collector-config.yml` scaffold.
