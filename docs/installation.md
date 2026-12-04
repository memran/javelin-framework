# Installation Guide

This guide covers installing the Javelin CLI, making the framework artifacts available to generated apps, verifying the installation, and fixing common setup problems. For the fastest path to a running app, start with the [Quick Start](quick-start.md).

## 1. Requirements

| Requirement | Version | Used for |
|---|---|---|
| JDK | 25 | Compiling and running the framework/apps (`maven.compiler.release=25`) |
| Maven | 3.9+ | Building framework modules and generated workspaces |
| npm or bun | any recent | Building Tailwind CSS and Alpine.js assets (optional at runtime) |
| Docker with Compose | v2+ | Running the app + PostgreSQL + Valkey + NATS stack (optional) |

Verify:

```bash
java -version
mvn -v
bun --version   # or: npm --version
docker compose version
```

Set `JAVA_HOME` to a JDK 25+ installation if `java` resolves to an older JDK.

## 2. Install the `javelin` CLI

The published CLI is a GraalVM native executable. It runs without a JVM; generated applications still need Java 25 and Maven. The installers detect the OS and CPU, download the matching binary from GitHub Releases, verify its SHA-256 checksum against `checksums.txt`, install it into `~/.javelin/bin` (Windows: `%USERPROFILE%\.javelin\bin`), add that directory to the user PATH, and finish with `javelin doctor`.

Linux/macOS (also the command to publish on the website):

```bash
curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh
```

Windows PowerShell:

```powershell
irm https://memran.github.io/javelin-framework/install.ps1 | iex
```

These URLs are served from the project's GitHub Pages site (`site/`). The Pages workflow copies the root `install.sh` and `install.ps1` verbatim into the published site, so the installer always matches the tagged release logic. To use a custom domain instead, configure it in the repository's Pages settings and substitute that domain in the commands above.

Supported binaries: `javelin-linux-x86_64`, `javelin-linux-aarch64`, `javelin-macos-x86_64`, `javelin-macos-aarch64` and `javelin-windows-x86_64.exe`.

Installer options (pass with `sh -s --` on Unix, or as PowerShell parameters):

```bash
sh -s -- --check        # show the latest release and install location
sh -s -- --update       # replace the installed binary with a verified release
sh -s -- --uninstall    # remove the binary and its PATH entry
JAVELIN_VERSION=v1.0.0 sh ./install.sh   # pin a release
```

```powershell
.\install.ps1 -Check
.\install.ps1 -Update
.\install.ps1 -Uninstall
```

No administrator privileges are required: PATH changes are written to the current user's profile.

### Building the CLI from a checkout

The source installers live under `scripts/` and build the shaded jar in place:

```bash
sh scripts/dev-install.sh
```

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\dev-install.ps1
```

To rebuild just the jar after changing CLI source:

```bash
mvn -pl :javelin-console -am package -DskipTests
```

To build the native executable locally (requires GraalVM with `native-image`):

```bash
mvn -pl :javelin-console -am package -Pnative -DskipTests
```

## 3. Make the framework artifacts available

Generated apps depend on `io.github.memran.javelin:javelin-starter:0.1.0-SNAPSHOT` and the adapter/cache/queue modules. Version `0.1.0-SNAPSHOT` is not published to Maven Central, so install the framework into your local Maven repository once:

```bash
mvn clean install
```

This builds all modules (including `demo-app`) and installs them under `~/.m2/repository/io/javelin`. Without this step, `mvn test` inside a generated workspace fails with "Could not resolve dependencies".

Run the full test suite at any time:

```bash
mvn verify
```

## 4. Create and verify a workspace

```bash
javelin new my-app
cd my-app
```

The generated workspace includes its own `install.sh` / `install.ps1`. They check for JDK 25+ and Maven 3.9+, then run `mvn test`:

```bash
./install.sh
```

```powershell
.\install.ps1
```

Skip the build with `--skip-build` / `-SkipBuild`.

Build the frontend assets (npm or bun):

```bash
bun install && bun run build
# or: npm install && npm run build
```

Then serve:

```bash
javelin serve
```

See the [Quick Start](quick-start.md) for the full first-app walkthrough.

## 5. Docker install (optional)

Install Docker Desktop (or Docker Engine + Compose v2), then verify `docker compose version`.

To run the repository's demo stack with Valkey, NATS/JetStream and PostgreSQL:

```bash
docker compose -f demo-app/docker-compose.yml up --build
```

The build context is the repository root; the Dockerfile builds the frontend assets, then the Maven reactor (`-pl demo-app -am`), then packages the runtime image.

Generated apps contain their own standalone `docker-compose.yml`. Those builds resolve Javelin artifacts from Maven, so `0.1.0-SNAPSHOT` must be available in a repository the build can reach. For local development against this checkout, prefer the demo-app stack above.

Stop and clean up:

```bash
docker compose -f demo-app/docker-compose.yml down
```

## 6. Troubleshooting

| Symptom | Cause | Fix |
|---|---|---|
| `javelin` is not recognized | PATH change needs a new shell | Open a new terminal; check `~/.javelin/bin` (Windows: `%USERPROFILE%\.javelin\bin`) is on PATH |
| `Unsupported class file major version` or compiler errors | Wrong JDK | Install JDK 25+ and point `JAVA_HOME` at it |
| `Could not resolve io.github.memran.javelin:javelin-starter:0.1.0-SNAPSHOT` | Framework not installed locally | Run `mvn clean install` from the repo root |
| `javelin new` refuses to write | Directory exists | Choose another name or pass `--force` |
| `mvn clean` fails to delete a jar | A running server holds the file | Stop `javelin serve` / the demo app, then retry |
| CSS loads but has no styling | Tailwind never saw the templates | Ensure the asset build copies/scans `resources/views` and `app/views`; use `build.sh` and rebuild assets |
| `APP_ENV=prod` behaves like dev | BOM or typo in `.env` | Write `.env` as plain UTF-8; values `prod`/`production` select production |
| Port 8080 already in use | Another process owns the port | Change `SERVER_PORT` in `.env` or stop the other process |
| `Connection refused` to Valkey/NATS | Providers active without servers | Start the Compose services, or set `CACHE_DRIVER=memory` / `QUEUE_DRIVER=none` locally |

## 7. Updating

For a published CLI, use the verified installer or check what is available:

```bash
javelin update
sh -s -- --update
```

```powershell
.\install.ps1 -Update
```

After pulling framework changes in a checkout:

```bash
mvn clean install     # refresh local artifacts
mvn -pl :javelin-console -am package -DskipTests   # refresh the CLI jar (launcher reuses it)
```

Inside an existing generated workspace, rebuild assets with `./build.sh` and rerun `./install.sh` to verify the workspace still builds.

## 8. Maven Central and the BOM

Released framework modules, adapters, providers, starters and `javelin-bom` are published to Maven Central by the `v*` tag workflow. Generated projects import `javelin-bom`, so their Javelin dependencies have no explicit versions. `javelin module:add` extends the same managed set; pass `--version` only to pin an override. The demo app is never published.
