# Tutorials

Step-by-step guides for building with Javelin:

- [Build a secure web app and API](secure-web-app.md) — sessions, CSRF, validation, JWT bearer tokens, CORS and secrets in one generated app.
- [Using Kotlin in your app](kotlin.md) — Kotlin setup, SAM handlers, providers, container interop and testing.
- [Database CRUD](database-crud.md) — migration, model, controller, routes and tests for a JSON resource API.
- [Files and caching](files-and-cache.md) — named disks, private downloads, S3/MinIO and the Caffeine cache.
- [Reliable background jobs](background-jobs.md) — dispatch, delayed jobs, workers, retries and failed-job replay without Redis or RabbitMQ.
- [Scheduling and events](scheduling-and-events.md) — cron/interval schedules, queue dispatch, locks and event listeners.
- [Sending mail](mail.md) — templates, attachments, SMTP transports and queued delivery.
- [Testing your app](testing.md) — unit tests, in-process route tests, container wiring and pre-ship checks.
- [AI integration](ai-integration.md) — agents, CLI AI helpers, the chat client and MCP tools.
- [Distributing providers](provider-distribution.md) — manifests, generators, install and diagnostics.
- [Production deployment](production-deployment.md) — observability, validation, service packaging and benchmarking.

Most tutorials run against the repository `demo-app`, so you can follow along without creating a project first: build it with `mvn -pl demo-app -am package -DskipTests` and serve it with `javelin serve` (or `java -jar demo-app/target/javelin-demo-app-*.jar serve`). [Distributing providers](provider-distribution.md) and [Production deployment](production-deployment.md) instead assume a generated app (`javelin new my-app`), because they cover packaging and provider distribution. For command details see the [CLI Reference](../cli-reference.md); for module APIs see the [Module Index](../README.md). If you are an AI agent, read the [Agent Guide](../agent-guide.md) first: `docs/` is the single source of truth.
