# Production deployment

This tutorial uses the generated app layout and the runnable `demo-app`.

## 1. Observe the application

Generated apps enable the observability endpoints by default:

```bash
curl http://127.0.0.1:8080/health
curl http://127.0.0.1:8080/ready
curl -H 'Accept: application/json' http://127.0.0.1:8080/metrics
```

`/metrics` includes counters, JVM memory/threads, virtual-thread scheduler parallelism, startup milestones and HikariCP pool usage. Add your own checks with `Observability.health().ready(...)`.

## 2. Validate configuration

```bash
javelin deploy:validate
```

Fix `ERROR` findings before deploying; `WARN` findings are recommendations for multi-instance setups. `javelin doctor` reports the same issues alongside basic file checks.

## 3. Package and run

```bash
javelin build
java -jar target/my-app-1.0.0-SNAPSHOT.jar serve
```

Replace `my-app` with the directory name you passed to `javelin new`. The jar is `target/<artifactId>-<version>.jar` as declared in the generated `pom.xml` (version `1.0.0-SNAPSHOT`); `javelin serve` discovers that same jar automatically, so the explicit `java -jar` form is only needed when you run outside the CLI.

The `web` and `saas` templates generate a Dockerfile that builds assets, packages the jar and runs it on a JRE 25 runtime, plus a Compose stack with PostgreSQL, Valkey and NATS so the app itself stays stateless. `api` and `minimal` are backend-only and emit neither file; use the [Deployment guide](../deployment.md) to add them when needed.

## 4. Linux service

```bash
javelin deploy:service --app billing --user javelin
sudo cp deploy/billing.service /etc/systemd/system/
sudo systemctl enable --now billing
```

## 5. Benchmark before release

```bash
javelin bench --url http://127.0.0.1:8080/health --concurrency 20 --seconds 10
```

Record hardware and JVM flags alongside results; see `docs/deployment.md` for earlier measured numbers and caveats.

## 6. CI/CD and native images

The repository's GitHub Actions workflows verify every push, build the demo jar and publish release artifacts on `v*` tags. For GraalVM:

```bash
javelin deploy:native-config
javelin native
```

The generated metadata is a starter: it covers Javelin's provider loader, `Application` and common resource paths. Add application entries to `config/native-image.txt` (one `class: ...` or `resource: ...` per line) or pass `javelin deploy:native-config --class ... --resource ...`. The demo app's `config/native-image.txt` and `resources/META-INF/native-image/demo/` files list its controllers, providers, jobs, DTOs, templates and error pages as a concrete example.
