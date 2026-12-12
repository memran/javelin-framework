# Installation Guide

This guide covers installing the Javelin CLI, consuming the framework from Maven Central, working on the framework source, verifying the setup, and fixing common problems. For the fastest path to a running app, start with the [Quick Start](quick-start.md).

## 1. Requirements

| Requirement | Version | Used for |
|---|---|---|
| JDK | 25+ | Compiling and running the framework/apps (`maven.compiler.release=25`) |
| Maven | 3.9+ | Building framework modules and generated workspaces |
| npm or bun | any recent | Building Tailwind CSS and Alpine.js assets (`web`/`saas` templates; optional) |
| Docker with Compose | v2+ | Running the app + PostgreSQL + Valkey + NATS stack (optional) |
| Git | any recent | Cloning and building the framework from source (optional) |
| GraalVM with `native-image` | 25 | Building the native CLI locally (optional) |

Verify:

```bash
java -version
mvn -v
bun --version   # or: npm --version
docker compose version
```

Set `JAVA_HOME` to a JDK 25+ installation if `java` resolves to an older JDK.

## 2. Install the `javelin` CLI

The published CLI is a GraalVM native executable. It runs without a JVM; generated applications still need Java 25 and Maven. The installer detects the OS and CPU, downloads the matching binary from the latest GitHub Release, verifies its SHA-256 checksum against `checksums.txt`, installs it into `~/.javelin/bin` (Windows: `%USERPROFILE%\.javelin\bin`), adds that directory to the user PATH, and finishes with `javelin doctor`.

Linux/macOS:

```bash
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

Windows PowerShell:

```powershell
irm https://memran.github.io/javelin-framework/install.ps1 | iex
```

Verify in a new terminal:

```bash
javelin --version   # Javelin CLI 1.0.0
javelin doctor
```

These URLs are served from the project's GitHub Pages site (`site/`). The Pages workflow copies the root `install.sh` and `install.ps1` verbatim into the published site, so the installer always matches the tagged release logic. To use a custom domain instead, configure it in the repository's Pages settings and substitute that domain in the commands above.

Supported binaries: `javelin-linux-x86_64`, `javelin-linux-aarch64`, `javelin-macos-x86_64`, `javelin-macos-aarch64` and `javelin-windows-x86_64.exe`.

Installer options (pass with `sh -s --` when piping to `sh`, or as PowerShell parameters):

```bash
INSTALLER=https://memran.github.io/javelin-framework/install.sh
curl -fsSL "$INSTALLER" | sh -s -- --check        # show the latest release and install location
curl -fsSL "$INSTALLER" | sh -s -- --update       # replace the installed binary with a verified release
curl -fsSL "$INSTALLER" | sh -s -- --uninstall    # remove the binary and its PATH entry
curl -fsSL "$INSTALLER" | JAVELIN_VERSION=v1.0.0 sh   # pin a release
```

```powershell
.\install.ps1 -Check
.\install.ps1 -Update
.\install.ps1 -Uninstall
.\install.ps1 -Version v1.0.0
```

No administrator privileges are required: PATH changes are written to the current user's profile.

`javelin update` checks the latest GitHub release and prints the matching installer command; it does not replace the binary itself. Use the installer with `--update` / `-Update` to upgrade.

### Building the CLI from a checkout

The source installers live under `scripts/` and build the shaded CLI jar in place:

```bash
sh scripts/dev-install.sh
```

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\dev-install.ps1
```

The development launcher runs the source build with `java -jar` and uses the repository's development version (`0.1.0-SNAPSHOT`). To let generated apps resolve that version, install the framework artifacts locally first (see [Working on the framework from source](#working-on-the-framework-from-source)).

To rebuild just the jar after changing CLI source:

```bash
mvn -pl :javelin-console -am package -DskipTests
```

To build the native executable locally (requires GraalVM with `native-image`):

```bash
mvn -pl :javelin-console -am package -Pnative -DskipTests
```

## 3. Framework dependencies

### Using a released version

Released Javelin artifacts are published to Maven Central under the `io.github.memran` group; the current release is `1.0.0`. No framework checkout or local Maven install is required.

Generated workspaces import `javelin-bom` and declare Javelin modules without versions. To consume Javelin from an existing Maven project, do the same:

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>io.github.memran</groupId>
            <artifactId>javelin-bom</artifactId>
            <version>1.0.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>io.github.memran</groupId>
        <artifactId>javelin-starter</artifactId>
    </dependency>
    <dependency>
        <groupId>io.github.memran</groupId>
        <artifactId>javelin-http-netty</artifactId>
    </dependency>
</dependencies>
```

Then run `mvn -U test`; Maven downloads the artifacts and their transitive dependencies from Central. See [Maven Central and the BOM](#8-maven-central-and-the-bom) for module management details.

### Working on the framework from source

The repository is on the development version `0.1.0-SNAPSHOT`. Install it into your local Maven repository when you use a source-built CLI:

```bash
mvn clean install        # full build with tests
mvn -DskipTests install  # faster artifact install for local development
```

Artifacts are installed under `~/.m2/repository/io/github/memran`. Without this step, a workspace generated by the development CLI fails to resolve `io.github.memran:javelin-starter:0.1.0-SNAPSHOT`.

Useful development commands:

```bash
mvn verify                                                    # full test suite
mvn -pl demo-app -am package -DskipTests                      # build the demo app
java -jar demo-app/target/javelin-demo-app-0.1.0-SNAPSHOT.jar serve
sh scripts/dev-install.sh                                     # development CLI launcher
```

See [Build And Test](../README.md#build-and-test) for the full reactor, driver-specific demo builds, and benchmark instructions.

## 4. Create and verify a workspace

```bash
javelin new my-app --template=web
cd my-app
```

The generated workspace includes its own `install.sh` / `install.ps1`. They check for JDK 25+ and Maven 3.9+, then run `mvn package`. This compiles the app, runs the tests, and creates the runnable jar in `target/`:

```bash
./install.sh
```

```powershell
.\install.ps1
```

Skip the build with `--skip-build` / `-SkipBuild`.

The generated `pom.xml` sets `<javelin.version>` to the CLI version. A released CLI generates `1.0.0`, so dependencies resolve from Maven Central. A source-built CLI generates `0.1.0-SNAPSHOT`, which requires the local install from the previous section.

Build the frontend assets for `web` and `saas` workspaces (npm or bun):

```bash
bun install && bun run build
# or: npm install && npm run build
```

Then serve:

```bash
javelin serve
```

If you skipped the installer or changed the code, package the app first with `javelin build`. `serve` needs the runnable jar in `target/`.

See the [Quick Start](quick-start.md) for the full first-app walkthrough.

## 5. Docker install (optional)

Install Docker Desktop (or Docker Engine + Compose v2), then verify `docker compose version`.

The `web` and `saas` templates include a standalone `docker-compose.yml` that starts the app, PostgreSQL, Valkey and NATS/JetStream. From the generated app directory:

```bash
docker compose up --build
```

Because released apps use the `1.0.0` BOM, their image build resolves Javelin from Maven Central and needs no local framework artifacts. A source-built CLI generates `0.1.0-SNAPSHOT` projects, whose Docker builds cannot resolve the development artifacts from the host; for local framework development, use the repository demo stack:

```bash
docker compose -f demo-app/docker-compose.yml up --build
```

The build context is the repository root; the Dockerfile builds the frontend assets, then the Maven reactor (`-pl demo-app -am`), then packages the runtime image.

Stop and clean up:

```bash
docker compose -f demo-app/docker-compose.yml down
```

## 6. Troubleshooting

| Symptom | Cause | Fix |
|---|---|---|
| `javelin` is not recognized | PATH change needs a new shell | Open a new terminal; check `~/.javelin/bin` (Windows: `%USERPROFILE%\.javelin\bin`) is on PATH |
| `Unsupported class file major version` or compiler errors | Wrong JDK | Install JDK 25+ and point `JAVA_HOME` at it |
| `Could not resolve io.github.memran:javelin-starter:1.0.0` | Maven cannot reach Central (offline, proxy, or mirror) | Check the network/proxy, run `mvn -U test`, or configure a mirror in `~/.m2/settings.xml` |
| `Could not resolve io.github.memran:javelin-starter:0.1.0-SNAPSHOT` | Source-built CLI without local framework artifacts | Run `mvn -DskipTests install` from the framework root |
| `javelin new` refuses to write | Directory exists | Choose another name or pass `--force` |
| `mvn clean` fails to delete a jar | A running server holds the file | Stop `javelin serve` / the demo app, then retry |
| CSS loads but has no styling | Tailwind never saw the templates | Ensure the asset build copies/scans `resources/views` and `app/views`; use `build.sh` and rebuild assets |
| `APP_ENV=prod` behaves like dev | BOM or typo in `.env` | Write `.env` as plain UTF-8; values `prod`/`production` select production |
| Port 8080 already in use | Another process owns the port | Change `SERVER_PORT` in `.env` or stop the other process |
| `Connection refused` to Valkey/NATS | Providers active without servers | Start the Compose services, or set `CACHE_DRIVER=memory` / `QUEUE_DRIVER=none` locally |
| Startup logs show `σèáΦ╜╜µ£¼σ£░...` | Old `logback.xml` forces UTF-8 while the Windows console uses its active code page | Add `<charset>${stdout.encoding:-UTF-8}</charset>` inside the console encoder, or copy the current `logback.xml` from a freshly generated workspace |
| `java.lang.Error: Unresolved compilation problem` at startup | An IDE compiled a broken class into `target/classes` and Maven reused it | Run `mvn clean package` (or delete `target/`) and rebuild |
| Chinese `x-file-storage` lines at startup | The storage library logs disk setup at INFO | Generated projects set `org.dromara.x.file.storage` to WARN; add that logger to an older `logback.xml` or set `log.level.org.dromara.x.file.storage: WARN` in `config/app.yaml` |

## 7. Updating

For a published CLI, check the latest release, then run the verified installer:

```bash
javelin update
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

```powershell
.\install.ps1 -Update
```

To move a generated workspace to a newer Javelin release, change the `<javelin.version>` property in its `pom.xml` and run:

```bash
mvn -U test
```

After pulling framework changes in a checkout:

```bash
git pull
mvn clean install                                       # refresh local artifacts
mvn -pl :javelin-console -am package -DskipTests        # refresh the CLI jar
sh scripts/dev-install.sh --skip-build                  # refresh the development launcher
```

Inside an existing generated workspace, rebuild assets with `./build.sh` and rerun `./install.sh` to verify the workspace still builds.

## 8. Maven Central and the BOM

Released framework modules, adapters, providers, starters and `javelin-bom` are published to Maven Central under the `io.github.memran` group by the manual, module-scoped **Maven Release** workflow. Tag pushes do not publish to Maven Central. The current release is `1.0.0`; the demo app is never published.

Generated projects import `javelin-bom`, so their Javelin dependencies have no explicit versions. `javelin module:add` extends the same managed set; pass `--version` only to pin an override. To upgrade a workspace, change its `<javelin.version>` property and run `mvn -U test`.

Browse the published artifacts at <https://repo1.maven.org/maven2/io/github/memran/> or see the [1.0.0 GitHub Release](https://github.com/memran/javelin-framework/releases/tag/v1.0.0).
