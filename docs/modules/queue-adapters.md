# Queue Adapters

All adapters implement `JobQueue`, so `Queue.dispatch`, `Queue.later`, the worker and failed-job replay work the same way regardless of backend.

## File (`javelin-queue-file`)

```yaml
queue:
  driver: file
  file:
    dir: storage/queues/file
```

One JSON file per job in `pending/`, `processing/` and `failed/` directories. Claiming is an atomic file move; stale processing files are moved back after twice the lease. No external service required — this is the generated-app default.

## Valkey / Redis (`javelin-queue-valkey`)

```yaml
queue:
  driver: valkey        # "redis" is also accepted
  valkey:
    url: redis://localhost:6379
```

Lettuce-backed sorted sets hold pending jobs (score = run time) and processing jobs (score = claim time); failed jobs are kept in a list. Claims use `ZRANGEBYSCORE` followed by `ZREM` so only one worker wins.

## RabbitMQ (`javelin-queue-rabbitmq`)

```yaml
queue:
  driver: rabbitmq
  rabbitmq:
    uri: amqp://guest:guest@localhost:5672/%2F
```

The main queue is `javelin.jobs`. Delayed jobs use a per-message TTL on `javelin.jobs.delay` with dead-lettering back to the main queue. Failed jobs live in the durable `javelin.jobs.failed` queue, so they survive restarts and are shared by every instance; `failedJobs()` drains and republishes to inspect without loss, and `replay(id)` restores the original job with `attempts=0`. Jobs that fail with no retry delay, or that reach `RetryPolicy.DEFAULT.maxAttempts`, go to the failed queue; other failures are republished to the delay queue.

## NATS JetStream (`javelin-queue-nats`)

```yaml
queue:
  driver: nats
  url: nats://localhost:4222
  stream: JAVELIN
```

The original push-consumer adapter. Handlers are registered through `Queue.subscribe(subject, handler, retryPolicy)` and retries are configured on the JetStream consumer. `later(job, delay)` publishes a `{job, runAt}` envelope on the live subject; the subscriber holds it with `nakWithDelay(remaining)` until due, then handles the original job — durable via the file-backed stream, no extra infra. `fail()`, `failedJobs()`, `replay()` and `pendingCount()` are no-ops: unacknowledged messages are retained by JetStream, and there is no separate failed-job store.

## Programmatic construction

The provider binds `JobQueue` from config. To construct an adapter directly:

```java
JobQueue file = new FileQueue(Path.of("storage/queues/file"));
JobQueue valkey = new ValkeyQueue("redis://localhost:6379");
JobQueue rabbit = new RabbitMqQueue("amqp://guest:guest@localhost:5672/%2F");
JobQueue nats = new NatsQueue("nats://localhost:4222", "JAVELIN", "javelin");
```

Prefer config-driven provider registration in applications; direct construction is for tests and custom providers.

## Broker-backed integration tests

The RabbitMQ and NATS modules include opt-in integration tests. They are skipped in a normal `mvn verify` and run only when a broker URL is provided:

```bash
docker run --rm -d -p 5672:5672 rabbitmq:3-alpine
docker run --rm -d -p 4222:4222 nats:2-alpine -js

JAVELIN_RABBITMQ_URI=amqp://guest:guest@localhost:5672/%2F \
  mvn -pl :javelin-queue-rabbitmq test
JAVELIN_NATS_URL=nats://localhost:4222 \
  mvn -pl :javelin-queue-nats test
```

The RabbitMQ test covers dispatch/claim/ack, delayed delivery, durable failure recording and replay. The NATS test covers push delivery, delayed `later()` delivery (not delivered before due, delivered after) and the absence of polling/failed-job APIs.

## Choosing an adapter

| Driver | External service | Durable failed jobs | Delayed dispatch |
|---|---|---|---|
| `file` | none | files | yes |
| `database` | existing database | table | yes |
| `valkey` / `redis` | Valkey/Redis | list | yes (sorted set) |
| `rabbitmq` | RabbitMQ | durable queue (`javelin.jobs.failed`) | TTL queue |
| `nats` | NATS JetStream | JetStream redelivery (no failed-job store or replay API) | yes (envelope + `nakWithDelay`) |
