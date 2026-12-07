# Agent Guide

This page is the canonical instruction set for AI coding agents working on a Javelin application. Every project created by `javelin new` gets an `AGENTS.md` that summarizes these rules and links back here.

**`docs/` is the single source of truth.** If a generated summary disagrees with this page, this page wins. If this page disagrees with the source code, stop and report the mismatch with file paths — do not guess and do not patch around it.

## 1. Read the docs before writing code

Always read the pages for the area you are changing:

1. [`README.md`](README.md) — the index and the recommended reading order.
2. [`quick-start.md`](quick-start.md) — the end-to-end bootstrap path.
3. [`architecture.md`](architecture.md) and [`application-flow.md`](application-flow.md) — module boundaries, boot sequence and request lifecycle.
4. The page under [`modules/`](modules/) for **every** module you touch. Each page documents the public API with usage examples.
5. A matching page under [`tutorials/`](tutorials/README.md) when you combine features (security, jobs, mail, caching, deployment, provider distribution).
6. [`cli-reference.md`](cli-reference.md) for exact command syntax before you run a `javelin` command.

In a framework checkout the docs are at `<framework-root>/docs/`. In a generated application they are published at <https://github.com/memran/javelin-framework/tree/main/docs>; the generated `AGENTS.md` pins that link to the release used by the project. Use the pinned version so the docs match your dependency versions.

## 2. Bootstrap a project

Follow [`quick-start.md`](quick-start.md) from the top. The short form is:

```bash
javelin new my-app --template=web
cd my-app
./install.sh          # Windows: .\install.ps1
javelin serve
```

Verify the app at <http://127.0.0.1:8080> and `GET /health`. For backend-only projects use `--template=api` or `--template=minimal`; skip the frontend build steps. Rebuild Java changes with `javelin build` before restarting `serve`, or use `javelin dev` for rebuild-on-change.

The generated layout is flat (no `src/` tree): `Main.java` is the entry point, `routes/web.java` registers routes, `app/providers/AppServiceProvider.java` is the application provider, `config/app.yaml` is explicit configuration, and `tests/` holds JUnit tests. [`application-flow.md`](application-flow.md#boot-sequence) explains how these files are loaded.

## 3. How to write Javelin code

- **Explicit composition, no magic.** Register providers by class name in `config/app.yaml`. Do not introduce annotation scanning, reflection-based discovery, hidden singletons or ORM-style abstractions.
- **Use the contracts.** Depend on interfaces from `javelin-core`. Adapters in other modules are replaceable; configure them, do not hard-code them.
- **Register services in a provider.** Implement `ServiceProvider`, do one-time bindings in `register(Application)` and route/event wiring in `boot(Application)`. Keep providers small and single-purpose.
- **Add routes explicitly.** Use `Routes.add(app.router(), get(path, handler))` (or `post`, `put`, `delete`) in `routes/web.java`; resolve collaborators with `app.make(Class)` and pass them through constructors.
- **Configure with keys and documented defaults.** Put local overrides in `.env` and application settings in `config/app.yaml`; document any new key in the matching module page.
- **Keep security defaults on.** Starter wiring enables secure headers, sessions, CSRF/CORS and validation; do not silently disable them.
- **Test the public behavior.** Add a focused unit test for a contract or adapter change and an integration-style test when a change crosses module boundaries. Test generated output when a generator changes.

Every public API you use must have a runnable example in the relevant `docs/modules/*.md` page. When you add or change a public function, add or update that example in the same change; the docs are not an afterthought.

## 4. Before you finish

1. Re-read the module pages for everything you changed and confirm signatures, config keys and defaults still match the code.
2. Run `javelin build` (or `./install.sh`) and the module test suite; run `javelin doctor` and `javelin routes:list` when boot or routing changed.
3. Update the docs and generated stubs together when public usage changes, so generated projects and `docs/` stay aligned.

## 5. When something is unclear

Do not invent an API. Find the matching page in `docs/`, find the contract in `javelin-core`, or ask. If the docs are missing an example or contradict the code, record the exact file and line and fix the documentation instead of working around it.
