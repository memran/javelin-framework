# Events Module

Artifact: `io.github.memran:javelin-events`

`javelin-events` provides a small in-process dispatcher with synchronous and queue-backed listeners.

## Developer API

```java
import io.javelin.events.Events;

Events.listen(UserRegistered.class, event -> emailService.welcome(event.userId()));
Events.listenQueued(UserRegistered.class, event -> analyticsService.track(event.userId()));

Events.dispatch(new UserRegistered(userId));
```

Listeners are keyed by the concrete event class. Synchronous listeners run immediately on the dispatching thread; queued listeners are wrapped in a `QueuedEvent` job and published through `io.javelin.queues.Queue`.

## Queued listeners

`EventServiceProvider` registers a single handler for subject `queued.event` in the existing `JobHandlerRegistry`. When the queue worker consumes the job, the dispatcher deserializes the event and invokes only the listeners registered with `listenQueued`. This keeps the queue integration to one handler regardless of how many event types exist.

Queued listeners therefore share the queue's retry policy, timeout, failed-job storage and replay behavior. Queue a provider in `config.providers` (generated projects do this) before dispatching queued events; without an active `Queue` binding, dispatch dereferences an uninitialized facade and fails with a `NullPointerException`, not a configured validation error.

## Transactional outbox

Artifact: `io.github.memran:javelin-events-outbox`

`dispatch()` publishes to the broker immediately, so an event can be published without its transaction committing (or committed without ever being published when the broker is down). The outbox fixes the dual write: append the event inside the same database transaction, and a relay publishes it afterwards.

```java
db.transaction(tx -> {
    tx.table("orders").insert(Map.of("id", orderId, "total", total));
    Outbox.append(tx, new OrderPlaced(orderId)); // same transaction, same thread
});
```

`Outbox.append(database, event)` stores the event type and JSON payload in the `javelin_outbox` table (`create table if not exists` runs on relay start, or call `Outbox.ensureTable(database)` yourself). `OutboxRelay` polls for unpublished rows, publishes each one as the usual `queued.event` job through the configured `JobQueue`, and marks it published inside one transaction — so the existing `EventServiceProvider` handler receives outbox rows unchanged. Delivery is at-least-once (a crash between publish and mark can republish), so queued listeners must stay idempotent.

```yaml
events:
  outbox:
    enabled: true
    batch_size: 50
    poll_interval_ms: 500
```

Register `OutboxServiceProvider` after the database and queue providers. Registration does nothing unless `events.outbox.enabled` is true and both a `Database` and a `JobQueue` are bound; `boot()` starts the relay and `shutdown()` stops it. When `queue.driver` is `database`, a plain `Queue.dispatch` inside the transaction is already atomic and no outbox is needed — use this module with the file, Valkey, RabbitMQ and NATS backends.

Reclaim published rows on a schedule you already own:

```java
Outbox.prune(database, Duration.ofDays(7).toMillis(), Clock.systemUTC());
```

`prune` deletes published rows older than the given age and returns the deleted count; unpublished rows are never touched.

## Service provider

`EventServiceProvider` binds `EventDispatcher`, activates the static `Events` facade during `boot()` and registers the queued-event job handler when a `JobHandlerRegistry` is available. Register it in `config.providers` (generated projects do this by default):

```java
new EventServiceProvider().register(app);
new EventServiceProvider().boot(app);

EventDispatcher dispatcher = app.make(EventDispatcher.class);
dispatcher.dispatchQueued("user.registered", payload);
Set<String> types = dispatcher.eventTypes();
Events.use(dispatcher);   // explicit facade override; Events.active() returns the current one
```

## Errors

A synchronous listener that throws is wrapped in `IllegalStateException` with the event type. Queued listener failures are handled by the queue worker and retried according to the registered `RetryPolicy`.
