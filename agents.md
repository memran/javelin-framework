# Agent Notes

## Stack

- JDK 25+ and Maven 3.9+. CI uses Temurin 25 (GraalVM 25 for the native CLI).
- Local pom version stays `0.1.0-SNAPSHOT`. Releases set the version from `v*` tags via `versions:set` — never bump versions by hand.

## Commands

- Full check (what CI runs): `mvn -B clean verify`
- Single module: `mvn -pl :<artifactId> -am test` — when combining `-Dtest=...` with `-am`, also pass `-Dsurefire.failIfNoSpecifiedTests=false` or unrelated modules fail.
- Demo app: `mvn -pl demo-app -am package -DskipTests`
- CLI development: `mvn -pl :javelin-console -am package -DskipTests`, then `./javelin` (Linux/macOS) or `.\javelin.cmd` (Windows).
- Docs preview: `pip install markdown`, then `python scripts/build-docs-site.py` from the repo root and serve `site/`.
- Docs are versioned: Pages builds every `v*` tag into `site/docs/<tag>/`, mirrors the newest tag at `site/docs/`, and builds `main` into `site/docs/next/` — pushing a `v*` tag publishes its snapshot with no manual step.
- Codebase questions: run `graphify query "<question>"` (or `explain`/`path`/`section`) before grepping or reading raw files. After changing source, docs, or repo structure: `graphify update .` from the repo root. Never hand-edit `graphify-out/` outputs; regenerate them. `graphify-out/` is local-only and gitignored — never commit it.

## Architecture Intent

Javelin is not Spring Boot. Keep behavior explicit, modular, and cheap to start. Core owns contracts; adapters implement them; starter wires defaults; app routes load through configured `ServiceProvider` classes.

- MUST favor provider registration over scanning or implicit discovery.
- MUST use JDK types and the standard library first when they are enough.
- MUST keep classes small, single-purpose, and names direct and stable.
- MUST keep startup cheap and dependency graphs shallow.
- NEVER add Spring, Hibernate, annotation scanning, broad reflection, hidden singletons, hidden cross-module coupling, ORM-style behavior, or magic config parsing.
- PRESERVE backward compatibility for shared APIs unless a break is clearly required.

## Gotchas (verified, do not re-learn the hard way)

- `Container` auto-wires the widest **non-synthetic** constructor and skips Kotlin `DefaultConstructorMarker` overloads — but it does **not** apply Kotlin default values. Prefer explicit `singleton`/`factory` bindings when a parameter has no meaningful binding.
- `TemplateEngine` replaces only spaced `{{ key }}` for keys in the values map (Pebble `{{ name }}` vars survive generation — a test locks this).
- `${VAR:default}` in `config/app.yaml` falls back only when the variable is absent; empty `.env` values do NOT trigger it.
- `serve` blocks on a latch; bare `javelin` prints the command list, and `CliOutputTest` locks quoted CLI output — update it when help text changes.
- `cli-bundle` is `activeByDefault`: plain `package` attaches the `all` classifier uber-jar (the templates job needs it). Central deploys must exclude it with `-P '!cli-bundle'`. Do not reintroduce phase or property overrides for this — `<phase>` is not Maven-interpolated and same-POM child config wins.
- New `QueryBuilder`/`Database` additions MUST be `default` methods so existing test doubles still compile; `MemoryRateLimitStore` preserves the exact old middleware behavior.

## Docs and Generators

- `docs/` is the single source of truth. `site/docs/` is gitignored and CI-built — never edit generated HTML.
- MUST update docs alongside code when public usage changes; MUST keep generated project templates aligned with the runtime API.
- MUST verify generated file contents and command results in tests when generated output changes.

## Tests

- MUST add tests when shared contracts, request flow, database behavior, generators, or provider wiring changes; prefer focused unit tests, add integration-style tests only when changes cross module boundaries.
- MUST test public behavior consumers rely on, not private implementation; keep fixtures minimal and deterministic.

## Releases

- Pushing a `v*` tag runs `release.yml`: validates, tests, builds native CLI binaries and template zips, creates the GitHub Release. **Tag pushes never publish to Maven Central.**
- Central publishing is the manual **Actions → Maven Release** workflow: explicit module list plus typing `publish` in the confirm field. Publish **at most one release per calendar month** (Sonatype free Central limits are monthly per org; December 2026 burned ~196 MB / 1,350 files on two releases).
- `maven-release.yml` publishes with `-P 'release,!cli-bundle'` and polls `repo1.maven.org` until the artifacts resolve — check it before announcing a release.

## Next Useful Work

- WebSocket support.
- OAuth / external identity providers.
