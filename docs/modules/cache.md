# Cache Module

Artifact: `io.github.memran:javelin-cache`

`javelin-cache` provides a simple cache contract and an in-memory implementation for cheap, explicit application caching.

## Cache

`Cache` is the interface for all cache implementations.

```java
Cache cache = app.make(Cache.class);

// Store a value for 5 minutes
cache.put("greeting", "Hello World", Duration.ofMinutes(5));

// Store a value for 1 hour
cache.put("user_42", userData, Duration.ofHours(1));

// Retrieve
Optional<Object> value = cache.get("greeting");
String greeting = (String) cache.get("greeting").orElse("default");

// Remove
cache.forget("greeting");
```

- `cache.put(String key, Object value, Duration ttl)` -- stores a value with a time-to-live. After the TTL expires, `get()` returns empty.
- `cache.get(String key)` -- returns `Optional<Object>` containing the cached value, or empty if the key does not exist or has expired.
- `cache.forget(String key)` -- removes a single entry from the cache.

```java
// Typical usage pattern:
public class UserService {
    private final Cache cache;
    private final Database db;

    public UserService(Cache cache, Database db) {
        this.cache = cache;
        this.db = db;
    }

    public Map<String, Object> findById(long id) {
        String key = "user_" + id;
        return (Map<String, Object>) cache.get(key)
            .orElseGet(() -> {
                var user = db.table("users").where("id", id).first().orElseThrow();
                cache.put(key, user, Duration.ofMinutes(30));
                return user;
            });
    }

    public void update(long id, Map<String, Object> data) {
        db.table("users").where("id", id).update(data);
        cache.forget("user_" + id); // invalidate cache
    }
}
```

## InMemoryCache

`InMemoryCache` is the default lightweight implementation backed by a `ConcurrentHashMap`.

```java
InMemoryCache cache = new InMemoryCache();

cache.put("key", "value", Duration.ofSeconds(30));
cache.get("key");                 // Optional["value"]
cache.get("key", String.class);   // Optional[String]

// JSON-backed value converted to a type
cache.put("user", Map.of("name", "Ada"), Duration.ofMinutes(5));
cache.get("user", User.class);    // Optional[User]
cache.forget("key");
```

- `new InMemoryCache()` -- creates an empty in-memory cache.
- `cache.put(key, value, ttl)` -- stores with TTL. Expiration is tracked in UTC milliseconds via `Clock.systemUTC()`.
- `cache.get(key)` -- returns the value if present and not expired.
- `cache.get(key, Class<T>)` -- converts a JSON-backed value to the requested type.
- `cache.forget(key)` -- removes the entry. `Cache` has no `close()`; discard the instance or replace the container binding instead.

## CacheServiceProvider

`CacheServiceProvider` binds the cache into the container.

```java
CacheServiceProvider provider = new CacheServiceProvider();
provider.register(app);
```

- `provider.register(app)` -- creates an `InMemoryCache` and registers it as `Cache` singleton.

```java
// After provider registration:
Cache cache = app.make(Cache.class);
cache.put("started_at", Instant.now().toString(), Duration.ofHours(1));
```

The static facade in `io.javelin.caches.Cache` uses the same active binding:

```java
import io.javelin.caches.Cache;

Cache.put("greeting", "hello", Duration.ofMinutes(10));
Optional<Object> greeting = Cache.get("greeting");
Cache.active();                 // the currently bound io.javelin.cache.Cache
Cache.use(new InMemoryCache());  // explicit override, usually done by a provider
Cache.forget("greeting");
```

## Notes

- Use it for cheap, explicit application caching (database query results, API responses, computed values).
- Swap implementations through the container and service providers — implement `Cache` and bind it.
- The in-memory implementation is suitable for single-instance applications.
- For distributed caching, use the [Valkey adapter](cache-valkey.md). Generated projects start Valkey in `docker-compose.yml` and list `ValkeyCacheServiceProvider`; set `cache.driver: valkey` (the Compose environment does this) to activate it.
