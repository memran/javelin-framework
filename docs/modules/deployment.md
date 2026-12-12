# Deployment Module

Artifact: `io.github.memran:javelin-deployment`

`javelin-deployment` adds production config validation, Linux service packaging, GraalVM metadata generation and a repeatable load test.

## Production validation

```bash
javelin deploy:validate
```

`ProductionValidator` reports explicit issues, for example:

- missing application name,
- unknown queue driver,
- wildcard `security.trusted_proxies`,
- `mail.driver: test` or placeholder JWT secrets in production,
- CORS wildcard combined with credentials,
- in-memory scheduler history/lock in production.

```java
List<ValidationIssue> issues = ProductionValidator.validate(app.config(), app.env());
for (ValidationIssue issue : issues) {
    System.out.println(issue); // "ERROR app.name: ..."
}
ValidationIssue error = ValidationIssue.error("app.name", "missing application name");
ValidationIssue warning = ValidationIssue.warning("mail.driver", "test driver in production");
```

`javelin doctor` includes the same validation when run with an application context.

## Linux service

```bash
javelin deploy:service --app billing --user javelin
```

Generates `deploy/billing.service` with `WorkingDirectory`, `EnvironmentFile`, `ExecStart=java -jar ... serve`, restart policy and basic hardening (`NoNewPrivileges`, `PrivateTmp`).

```java
SystemdUnit unit = new SystemdUnit("billing", "javelin", "/srv/billing",
    "/srv/billing/app.jar", System.getProperty("java.home"), "/srv/billing/.env");
String rendered = unit.render();
String app = unit.appName();
```

## GraalVM metadata

```bash
javelin deploy:native-config
```

Generates starter `reflect-config.json` and `resource-config.json` under `resources/META-INF/native-image/javelin/`. Combine with `javelin native` (which runs `mvn -Pnative native:compile`). The starter covers Javelin's own provider loading and common resources only. Add application classes and resource patterns explicitly:

```bash
javelin deploy:native-config --class app.providers.BillingProvider --resource 'errors/.*'
```

```java
List<Path> generated = new GraalvmConfigGenerator()
    .write(Path.of("."), List.of("app.providers.BillingProvider"), List.of("errors/.*"));
```

For a repeatable setup, list the same entries in `config/native-image.txt` (created by `javelin new`), one `class: ...` or `resource: ...` per line. `deploy:native-config` reads that file automatically and merges it with any CLI flags. `demo-app/config/native-image.txt` and `demo-app/resources/META-INF/native-image/demo/` show committed examples covering the demo controllers, providers, jobs, DTOs, templates and error pages.

## Benchmarks

```bash
javelin bench --url http://127.0.0.1:8080/health --concurrency 20 --seconds 10
```

`BenchmarkRunner` uses JDK HttpClient on virtual threads and reports total requests, successes/failures, requests per second and p50/p95 latency. It is intentionally small and repeatable rather than a full load-testing product.

```java
BenchmarkRunner.Result result = new BenchmarkRunner()
    .run("http://127.0.0.1:8080/health", 10, Duration.ofSeconds(5));
long rps = result.requestsPerSecond();
```

## Performance regression suite

`mvn verify` also runs fast performance regression tests in `modules/javelin-deployment/src/test/java/io/javelin/deployment/perf`:

| Suite | What it measures |
|---|---|
| `core` | static and parameterized route lookup, raw kernel dispatch, a five-layer middleware pipeline, container instance/singleton/factory lookups and constructor auto-wiring |
| `http-jdk` | end-to-end loopback throughput through the real `JdkHttpServer` adapter, using `BenchmarkRunner` |

Each suite warms up, takes the median of three timed rounds (one round for the HTTP load test), and asserts conservative throughput floors. Floors are deliberately well below typical local results so CI hardware variance does not cause flakes; they catch order-of-magnitude regressions, not micro-optimizations.

Results print as `[PERF] ...` lines and are written as JSON to `modules/javelin-deployment/target/performance-core.json` and `performance-http-jdk.json` for dashboards. `python scripts/aggregate-performance.py` combines them into `target/performance-report.json`; GitHub Actions runs it and publishes all three files as the `javelin-performance-reports` artifact on every CI run. Run on quiet hardware for comparable numbers; use `javelin bench` or the longer manual tests in [deployment.md](../deployment.md) for production-sizing figures.

## CI/CD

The repository includes:

- `.github/workflows/ci.yml` — JDK 25 setup, Maven cache, `mvn verify`, demo jar build, performance reports and a Windows/Linux/macOS CLI E2E matrix that generates and builds every template on push/PR. Docker-backed broker tests are not part of CI; they remain opt-in locally.
- `.github/workflows/release.yml` — on a `v*` tag: validates the version, tests every module, builds native `javelin` binaries with GraalVM Native Image for Windows x64, Linux x64/ARM64 and macOS Intel/Apple Silicon, packages versioned template archives, then creates a GitHub Release with checksums and signatures. This workflow does **not** publish to Maven Central.
- `.github/workflows/maven-release.yml` — manual `workflow_dispatch` only: publishes an explicit list of modules to Maven Central. It requires a module list and typing `publish` to confirm. Tag pushes never trigger it.

## Publishing to Maven Central

Maven Central publishing is manual and module-scoped. A tag or GitHub Release never runs `mvn deploy`.

Two account prerequisites are outside the repository:

1. **Verify the `io.github.memran` namespace** in the [Sonatype Central Portal](https://central.sonatype.com/) under *Namespaces*. For a code-hosting namespace, add `io.github.memran` and click *Verify Namespace*. If the portal shows *Verification Pending* with a **Verification Key**, create a temporary **public repository named exactly with that key** under the `memran` GitHub account, wait a few minutes, refresh the namespace page until it shows *Verified*, then delete the temporary repository. A DNS TXT record is only used for domain-based namespaces such as `com.example`, not `io.github.*`. If you registered the portal with an email account instead of GitHub, the verification key flow is how you prove ownership. Publishing under a namespace you do not control is rejected by Central.
2. **Create a Central user token** (*Account → Generate User Token*) and store it as the GitHub secrets `CENTRAL_USERNAME` and `CENTRAL_PASSWORD`.

Signing requires an ASCII-armored GPG key:

```bash
gpg --full-generate-key
gpg --armor --export-secret-keys <key-id>   # store as GPG_PRIVATE_KEY
```

Store its passphrase as `GPG_PASSPHRASE`. These secrets are read only by the manual `Maven Release` workflow; never commit them.

Run the workflow from **Actions → Maven Release → Run workflow**, or:

```bash
gh workflow run maven-release.yml \
  -f version=1.1.1 \
  -f modules=javelin-core,javelin-http-netty \
  -f include_dependencies=true \
  -f confirm=publish
```

The workflow:

1. validates the version and every requested artifact ID against the reactor;
2. builds/tests the selected modules and their reactor dependencies into the local repository;
3. deploys only the selected modules with `-pl` (plus upstream dependencies with `-am` when `include_dependencies=true`);
4. verifies the selected POMs are publicly available and writes the result to the job summary.

`demo-app` is rejected by the validator. The job targets the `maven-central` environment, so you can configure required reviewers there for a second approval gate before anything reaches Central.

### Version and BOM caveat

All reactor modules share the parent version. If a selected module depends on another Javelin module that is not already on Central at the new version, leave `include_dependencies=true` (or list the dependency explicitly). Publishing only a downstream module without its new-version dependencies produces POMs that consumers cannot resolve.

Publish `javelin-bom` only when the complete module set for that version exists on Central. A partial BOM that points at unpublished module versions is worse than not publishing the BOM.

Progress and validation failures can be inspected in the Central Portal's *Publishing* view. Common blockers are an unverified namespace, missing POM metadata (`description`, `url`, `licenses`, `developers`, `scm` — all present in the root POM), or an expired GPG key.

Central also enforces monthly per-organization limits on file count, release size and release count. The release profile passes `--no-fonts` to Javadoc because the JDK 25 doclet otherwise copies roughly 4 MB of DejaVu web fonts into every module's javadoc jar, which makes a full 35-module release exceed the default release-size budget. It also sets `checksums` to `required`, so the bundle carries only the mandatory MD5 and SHA-1 checksums. A full release contains 135 primary files; at one signature and two checksums per file that is 540 files, down from 810 when all four checksum types are published. Check the organization's current usage at <https://central.sonatype.com/publishing/usage> before a large release, and contact `central-support@sonatype.com` if a legitimate release pattern needs a higher limit.

To rebuild the native binaries for an existing release without publishing to Central, run the **Native CLI rebuild** workflow (`.github/workflows/native-rebuild.yml`) with the release version. It builds all five binaries, smoke-tests the generator commands, regenerates `checksums.txt` and signatures, and overwrites the assets on the matching GitHub Release. Maven Central artifacts are not touched.

## GitHub Pages website

`site/` contains the project website (`index.html`, `404.html`, `robots.txt`, `sitemap.xml` and `assets/`). `.github/workflows/pages.yml` publishes it on every push to `main` and copies the root `install.sh` / `install.ps1` into the site so the one-line commands are served from the same repository:

```bash
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

```powershell
irm https://memran.github.io/javelin-framework/install.ps1 | iex
```

The workflow calls `actions/configure-pages@v5` with `enablement: true`, which enables Pages and selects the GitHub Actions build source automatically. If the repository permissions do not allow that API call, set **Pages → Build and deployment → Source: GitHub Actions** once in repository settings. A custom domain can be configured in the same settings page, after which the commands above should use that domain.

## Stateless deployments

All stateful boundaries are adapters: database, cache, queue, storage and scheduler locks. Run multiple stateless instances behind a proxy, point them at shared PostgreSQL/Valkey/NATS services, and use `scheduler.lock: database` for scheduled work.
