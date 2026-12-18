# Security Module

Artifact: `io.github.memran:javelin-security`

`javelin-security` provides explicit security middleware and password hashing helpers.

## PasswordHasher

`PasswordHasher` uses PBKDF2WithHmacSHA256 with 210,000 iterations for password hashing.

```java
PasswordHasher hasher = new PasswordHasher();

// Hash a password for storage
String hash = hasher.hash("user-secret-123");
// "210000:<base64-salt>:<base64-digest>"

// Verify against stored hash
boolean correct = hasher.verify("user-secret-123", hash);  // true
boolean wrong = hasher.verify("wrong-password", hash);      // false
```

- `hasher.hash(String password)` -- creates a PBKDF2 hash with a random salt. The output string encodes all parameters (algorithm, iterations, salt, hash) for storage in a single column.
- `hasher.verify(String password, String hash)` -- checks a plaintext password against a stored hash. Returns `true` if the password matches.

```java
// Typical usage in authentication:
PasswordHasher hasher = app.make(PasswordHasher.class);

// During registration:
String storedHash = hasher.hash(request.input().text("password").orElseThrow());

// During login:
if (hasher.verify(inputPassword, storedHash)) {
    // password matches
} else {
    // authentication failed
}
```

## SecureHeadersMiddleware

`SecureHeadersMiddleware` adds safe default HTTP security headers to every response.

```java
SecureHeadersMiddleware middleware = new SecureHeadersMiddleware();
```

Applied headers:
- `X-Content-Type-Options: nosniff`
- `X-Frame-Options: DENY`
- `Referrer-Policy: no-referrer`
- `Permissions-Policy: geolocation=(), microphone=(), camera=()`

Registered automatically by `SecurityServiceProvider` on all routes.

## RequestSizeLimitMiddleware

`RequestSizeLimitMiddleware` rejects requests whose body exceeds the configured size limit.

```java
// Limit to 1 MB
RequestSizeLimitMiddleware middleware = new RequestSizeLimitMiddleware(1_048_576);
```

- `new RequestSizeLimitMiddleware(int maxBytes)` -- creates a middleware that returns a 413 (Payload Too Large) response if `request.bodyLength() > maxBytes`.

```java
// Register on specific routes:
app.router().add(Route.post("/upload", uploadHandler)
    .middleware(new RequestSizeLimitMiddleware(10_485_760)));

// Or globally:
router.middleware(new RequestSizeLimitMiddleware(2_097_152));
```

## RateLimitMiddleware

`RateLimitMiddleware` limits repeated requests from the same client IP. The default constructor keeps counters in memory; pass a `RateLimitStore` to share them across instances.

```java
// Allow 100 requests per 60 seconds per client IP
RateLimitMiddleware middleware = new RateLimitMiddleware(100, 60_000);
```

```java
// Apply to an API group:
router.group("/api", List.of(new RateLimitMiddleware(60, 60_000)), api -> {
    api.get("/users", userController::index);
    api.post("/users", userController::store);
});

// Apply to a specific route:
router.get("/search", searchHandler)
    .middleware(new RateLimitMiddleware(30, 60_000));
```

Over-limit requests get a 429 (`Too Many Requests`) JSON response. Limits must be at least 1 and windows positive, otherwise the constructor throws.

### RateLimitStore

```java
RateLimitStore store = app.make(RateLimitStore.class); // memory default, bound by SecurityServiceProvider
long hits = store.increment("api:127.0.0.1", Duration.ofMinutes(1)); // 1, 2, 3, ... per fixed window
```

- `store.increment(key, window)` -- records one hit and returns the hits in the current fixed window. Windows are fixed (`windowStart = now - (now % window)`), not sliding.
- `MemoryRateLimitStore` -- process-local `ConcurrentHashMap` counters. Cheap, no dependencies, but resets on restart and is not shared between instances.
- `DatabaseRateLimitStore` -- counters in a `rate_limits` table through the application's `Database`, shared by every instance and surviving restarts. The table is created lazily with `create table if not exists` on first use.

```java
// Shared counters; replace the default binding in your own provider:
app.instance(RateLimitStore.class, new DatabaseRateLimitStore(app.make(Database.class)));

router.group("/api", List.of(
    new RateLimitMiddleware(app.make(RateLimitStore.class), "api", 60, 60_000)), api -> { ... });
```

The `name` (`"api"` above) prefixes keys as `name:remoteAddress`, so limiters with different budgets sharing one store never count against each other. Old windows accumulate one row per key per window, so prune on a schedule you already own:

```java
DatabaseRateLimitStore limits = (DatabaseRateLimitStore) app.make(RateLimitStore.class);
Schedule.dispatchJob("prune-rate-limits", new Schedules.Interval(Duration.ofHours(1)),
        () -> Job.of("ratelimit.prune", Map.of()));
// ... in the handler: limits.prune(Duration.ofHours(1));
```

`prune(window)` deletes windows older than the current one and returns the deleted row count.

## IdempotencyMiddleware

`IdempotencyMiddleware` turns a client-supplied `Idempotency-Key` header into at-most-once execution for mutating requests. Send a unique key per operation (a UUID is ideal); a retry with the same key on the same `METHOD path` gets the original status, headers and body without running the handler again.

```java
router.group("/api", List.of(new IdempotencyMiddleware(Duration.ofHours(24))), api -> {
    api.post("/payments", paymentController::charge);
});
```

```java
// Retries are safe: the second POST returns the stored 201 without charging twice.
curl -X POST http://127.0.0.1:8080/api/payments \
  -H 'Content-Type: application/json' -H 'Idempotency-Key: 550e8400-e29b-41d4-a716-446655440000' \
  -d '{"amount":100}'
```

- Requests without the header pass straight through, as do `GET`/`HEAD` even with the header. A blank header value answers `400`.
- Keys are scoped to `METHOD path:key`, so the same value on different endpoints never collides.
- Replays add an `Idempotent-Replayed: true` header.
- A key claimed by a request still executing answers `409`, so concurrent duplicates never double-execute.
- Server errors (`5xx`), handler exceptions and streaming (file) responses are never stored: the claim is released and a retry re-executes instead of replaying the failure.

### IdempotencyStore

```java
IdempotencyStore store = app.make(IdempotencyStore.class); // memory default, bound by SecurityServiceProvider
```

- `MemoryIdempotencyStore` -- process-local `ConcurrentHashMap` entries. Cheap, no dependencies, but resets on restart and is not shared between instances.
- `DatabaseIdempotencyStore` -- entries in an `idempotency_keys` table through the application's `Database`, shared by every instance and surviving restarts. The table is created lazily with `create table if not exists` on first use; claims are a single `INSERT` and first-claim races resolve through the primary key.

```java
// Shared keys; replace the default binding in your own provider:
app.instance(IdempotencyStore.class, new DatabaseIdempotencyStore(app.make(Database.class)));

router.group("/api", List.of(
    new IdempotencyMiddleware(app.make(IdempotencyStore.class), Duration.ofHours(24))), api -> { ... });
```

Expired entries behave as a miss on lookup and are deleted lazily. Reclaim the rest on a schedule you already own:

```java
DatabaseIdempotencyStore keys = (DatabaseIdempotencyStore) app.make(IdempotencyStore.class);
Schedule.dispatchJob("prune-idempotency-keys", new Schedules.Interval(Duration.ofHours(1)),
        () -> Job.of("idempotency.prune", Map.of()));
// ... in the handler: keys.prune();
```

`prune()` deletes expired entries and returns the deleted row count.

## Revocable API tokens

`ApiTokenStore` issues opaque bearer tokens that can be revoked before they expire. Unlike stateless JWTs, every token is looked up server-side, so `revoke` and `revokeAll` take effect immediately. Only SHA-256 hashes are stored; raw tokens are shown once at creation.

```java
ApiTokenStore tokens = app.make(ApiTokenStore.class); // memory default, bound by SecurityServiceProvider

// Issue a token (show `token()` to the caller exactly once):
ApiTokenStore.CreatedToken issued = tokens.create("alice", Set.of("users.read"), Duration.ofDays(30));
// issued.id(), issued.token() -> "jvt_<id>.<secret>", issued.expiresAt()

// Protect routes with the existing bearer middleware plus permission checks:
router.get("/api/users", userController::index)
    .middleware(new BearerAuthMiddleware(new ApiTokenResolver(tokens)))
    .middleware(new RequiresPermissionMiddleware("users.read"));

// Revoke one token, or every token belonging to a subject:
tokens.revoke(issued.id());
tokens.revokeAll("alice");
```

- `verify(rawToken)` resolves a token to its `Authenticated` principal, or empty when the token is unknown, revoked or expired. `ApiTokenResolver` adapts the store to `BearerTokenResolver`, so `BearerAuthMiddleware` (401 on unknown) and the `Requires*` middleware keep working unchanged. It deliberately does not replace the global `BearerTokenResolver` binding, so JWT and API-token routes coexist — wire each route explicitly.
- `MemoryApiTokenStore` -- process-local `ConcurrentHashMap` entries. Cheap, no dependencies, but resets on restart and is not shared between instances.
- `DatabaseApiTokenStore` -- tokens in an `api_tokens` table through the application's `Database`, shared by every instance and surviving restarts. The table is created lazily with `create table if not exists` on first use.

```java
// Shared revocation; replace the default binding in your own provider:
app.instance(ApiTokenStore.class, new DatabaseApiTokenStore(app.make(Database.class)));
```

Expired tokens behave as unknown and are never returned. Reclaim them on a schedule you already own:

```java
ApiTokenStore tokens = app.make(ApiTokenStore.class);
Schedule.dispatchJob("prune-api-tokens", new Schedules.Interval(Duration.ofHours(1)),
        () -> Job.of("apitokens.prune", Map.of()));
// ... in the handler: tokens.prune();
```

`prune()` deletes expired tokens and returns the deleted count. Requires `BearerAuthMiddleware` from `javelin-core` (`io.javelin.core.security`) and `RequiresPermissionMiddleware` on the same route for authorization.

## SecurityServiceProvider

`SecurityServiceProvider` wires security defaults into the application.

```java
SecurityServiceProvider provider = new SecurityServiceProvider();
provider.register(app);
provider.boot(app);
```

- `provider.register(app)` -- registers `PasswordHasher` as a singleton in the container.
- `provider.boot(app)` -- reads `security.max_request_bytes` from config and adds `SecureHeadersMiddleware` and `RequestSizeLimitMiddleware` to the router.

```java
// Config keys used:
// security.max_request_bytes: 1048576 (1 MB default)
// security.trusted_proxies: (list of trusted proxy IPs)
```

```java
// After security provider is booted:
PasswordHasher hasher = app.make(PasswordHasher.class);
```

## Trusted proxy configuration

To resolve `Request.remoteAddress()` correctly behind a reverse proxy, configure trusted proxies:

```yaml
# config/app.yaml
security:
  trusted_proxies:
    - 127.0.0.1
    - 10.0.0.0/8
```

Each selected HTTP adapter provider (Netty, JDK or Undertow) reads `security.trusted_proxies` itself through `TrustedProxyResolver`; `JdkHttpServiceProvider` only wires the JDK adapter when the driver is `jdk`. Client IP resolution from `X-Forwarded-For` or `Forwarded` headers only happens when the immediate connection is from a trusted IP or CIDR range. Wildcard trust (`"*"`) is rejected; see [HTTP Common](http-common.md) for the chain-parsing rules.

## Bearer authentication

Bearer-token and permission middleware are part of `javelin-core` (package `io.javelin.core.security`), not this module. They are intentionally small: you supply a `BearerTokenResolver` function and the middleware produces 401/403 responses. See [Core — Bearer authentication and authorization](core.md#bearer-authentication-and-authorization) for the full example.

## Cookie-backed sessions

`SessionServiceProvider` is opt-in; add it to `config.providers`:

```yaml
providers:
  - io.javelin.security.SessionServiceProvider

session:
  cookie_name: javelin_session
  ttl_seconds: 1800
  secure: true
  http_only: true
  same_site: Lax
```

It binds a `SessionStore` and registers `SessionMiddleware`, which attaches a `Session` to each request and returns the session cookie on the response.

```java
Session session = request.session().orElseThrow();
session.put("user_id", 42);
session.save();                 // optional: middleware also saves after the handler
session.invalidate();            // middleware sends an expired cookie
```

Rotate the id once authentication succeeds, so a pre-login id cannot be reused (session fixation):

```java
session.put("javelin.user", principal);
session.regenerate(); // new id, same data; the middleware writes the new cookie
```

`regenerate()` keeps the data and issues a new id. It is a `default` on the `Session` contract that throws `UnsupportedOperationException`; `InMemorySessionStore` implements it, and a custom `SessionStore` should override it for the same protection.

Core also provides the `Cookie` value type and response helpers:

```java
return Response.text("ok").withCookie(Cookie.session("pref", "dark"));
return Response.redirect("/login").withoutCookie("javelin_session");
String theme = request.cookie("pref").orElse("light");
```

`InMemorySessionStore` is process-local and intended for single-instance deployments. Register a different `SessionStore` provider for shared sessions across instances. Cookie defaults are `Secure`, `HttpOnly`, `Path=/`, `SameSite=Lax`; keep `secure: true` behind HTTPS. Multiple `Set-Cookie` values are joined with `", "` in the single header supported by the response model.

## CORS

`CorsServiceProvider` enables configurable CORS. With no `cors.allowed_origins`, its middleware does nothing.

```yaml
cors:
  allowed_origins:
    - https://app.example.com
  allow_credentials: false
  max_age_seconds: 600
```

`CorsMiddleware` handles preflight (`OPTIONS` with `Access-Control-Request-Method`) and returns 204 with `Allow-Origin`, `Allow-Methods`, `Allow-Headers`, `Max-Age` and `Vary: Origin`. Unknown origins are rejected on preflight with 403 and receive no CORS headers on actual requests. `*` must be listed explicitly; combine it with `allow_credentials: false` (the middleware echoes the concrete origin when credentials are enabled). The kernel's automatic OPTIONS response now passes through global middleware, so preflight works on routes that only define GET.

```java
new CorsServiceProvider().register(app);
new CorsServiceProvider().boot(app);
CorsConfig cors = CorsConfig.from(app.config());
app.router().middleware(new CorsMiddleware(cors));
```

## CSRF

`CsrfServiceProvider` adds the synchronizer-token pattern for browser sessions. Register it after `SessionServiceProvider`.

```yaml
providers:
  - io.javelin.security.SessionServiceProvider
  - io.javelin.security.CsrfServiceProvider
```

Safe methods (`GET`, `HEAD`, `OPTIONS`) create a token in the session and return it as `X-CSRF-Token`. Unsafe methods must supply the same token in `X-CSRF-Token` or the `_token` form field; mismatches return 403. Comparison uses `MessageDigest.isEqual`. Requests with a Bearer token are skipped, so API clients are not forced through browser CSRF.

```java
new CsrfServiceProvider().register(app);
new CsrfServiceProvider().boot(app);
```

## Session authentication

`SessionAuthServiceProvider` resolves a principal from `javelin.user` in the session and exposes it under the same attribute used by `RequiresAuthenticationMiddleware` and `RequiresPermissionMiddleware`.

```java
session.put("javelin.user", new Authenticated("alice", Set.of("users.read")));
// or simply: session.put("javelin.user", "alice");  // no permissions
```

Register it after `SessionServiceProvider`; it is a no-op when there is no session or no principal.

```java
new SessionAuthServiceProvider().register(app);
new SessionAuthServiceProvider().boot(app);
SessionConfig sessionConfig = SessionConfig.from(app.config());
SessionStore sessions = app.make(SessionStore.class);
app.router().middleware(new SessionAuthMiddleware());
```

## JWT adapter

`JwtTokenResolver` verifies HS256 JWTs with JDK crypto and maps `sub` and `permissions`/`scope` claims to `Authenticated`:

```java
JwtTokenIssuer issuer = new JwtTokenIssuer(secret, "javelin", "my-api", 3600);
String token = issuer.issue("alice", Set.of("users.read"));
JwtTokenResolver resolver = new JwtTokenResolver(secret, "javelin", "my-api");
Optional<Authenticated> principal = resolver.resolve(token);
```

```yaml
security:
  jwt:
    secret: ${APP_KEY:}       # falls back to the APP_KEY environment value
    issuer: javelin
    audience: my-api
```

`JwtAuthServiceProvider` binds a `BearerTokenResolver`; combine it with core's `BearerAuthMiddleware` on protected routes:

```java
new JwtAuthServiceProvider().register(app);
app.router().add(Route.get("/me", user::show)
        .middleware(new BearerAuthMiddleware(app.make(BearerTokenResolver.class))));
```

Tokens with an invalid signature, unsupported `alg`, expired `exp`, future `nbf` or mismatched issuer/audience are rejected. `SecureHeadersMiddleware` also accepts explicit config:

```java
new SecureHeadersMiddleware(app.config());
```

## Password hashing

`PasswordHasher` delegates to a `PasswordHashStrategy`. The default is PBKDF2 (`210,000` iterations, unchanged legacy format); BCrypt is available:

```yaml
security:
  password:
    hash: bcrypt      # or pbkdf2
    bcrypt_cost: 12
```

`verify(...)` also accepts legacy PBKDF2 and BCrypt hashes regardless of the active strategy, so changing strategies does not lock out existing users.

```java
PasswordHasher bcrypt = new PasswordHasher(new BcryptStrategy(12));
PasswordHasher pbkdf2 = new PasswordHasher(new Pbdkdf2Strategy());
```

## HSTS and CSP

`SecureHeadersMiddleware` always sets the four baseline headers. HSTS and CSP are opt-in:

```yaml
security:
  hsts:
    enabled: true
    max_age_seconds: 31536000
  csp: "default-src 'self'"
```

HSTS is only emitted for HTTPS requests (or when no `X-Forwarded-Proto` is present).

## Notes

- Keep security defaults enabled in starter wiring.
- Use middleware for request protection, not global magic.
- `SecureHeadersMiddleware` and `RequestSizeLimitMiddleware` are applied automatically by the starter.
- `RateLimitMiddleware`, CORS, CSRF, session auth and JWT are explicit providers — add only what your app needs.
- Secrets should come from `SecretProvider` (environment first, then files); see [Config](config.md#secret-providers).
