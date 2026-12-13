# Support Module

Artifact: `io.github.memran:javelin-support`

`javelin-support` provides small, strict helper facades for common collection, pagination, number, retry, string, array, csv, file, image, HTTP client, AI client, object, validation, HTML, and security tasks. All helpers are stateless and JDK-only.

## Collection

`Collection<T>` is an immutable, iterable wrapper around a list of values with fluent transformation methods.

### Creating collections

```java
Collection<String> names = Collection.of("Alice", "Bob", "Charlie");
Collection<String> fromList = Collection.from(List.of("a", "b"));
Collection<String> empty = Collection.empty();
```

### Querying

```java
Collection<String> c = Collection.of("a", "b", "c");

int size = c.size();       // 3
int count = c.count();     // 3
boolean empty = c.isEmpty();
String first = c.first();  // "a"
String last = c.last();    // "c"
boolean hasA = c.contains("a");
boolean hasAny = c.containsAny("a", "z"); // true
boolean hasAll = c.containsAll("a", "b");  // true
List<String> values = c.values();
```

### Transformation (all return new collections)

```java
Collection<Integer> numbers = Collection.of(1, null, 2, null, 3);

Collection<Integer> compacted = numbers.compact(); // [1, 2, 3]

Collection<String> mapped = numbers.map(n -> "n:" + n); // ["n:1", "n:null", ...]

Collection<Integer> flatMapped = Collection.of(List.of(1, 2), List.of(3))
    .flatMap(List::stream); // [1, 2, 3]

Collection<Integer> filtered = numbers.filter(n -> n != null && n > 1); // [2, 3]
Collection<Integer> rejected = numbers.reject(n -> n == null);          // [1, 2, 3]
Collection<Integer> uniqued = Collection.of(1, 1, 2, 2).unique();       // [1, 2]

Collection<Integer> reversed = Collection.of(1, 2, 3).reverse();        // [3, 2, 1]

Collection<Integer> taken = Collection.of(1, 2, 3, 4).take(2);          // [1, 2]
Collection<Integer> skipped = Collection.of(1, 2, 3, 4).skip(2);         // [3, 4]

Collection<Integer> chunked = Collection.of(1, 2, 3, 4, 5).chunk(2);
// [[1, 2], [3, 4], [5]]

Collection<Integer> sorted = Collection.of(3, 1, 2).sort(Comparator.naturalOrder()); // [1, 2, 3]
Collection<String> sortedBy = Collection.of("aaa", "a", "bb")
    .sortBy(String::length); // ["a", "bb", "aaa"]

Collection<Integer> merged = Collection.of(1, 2).concat(Collection.of(3, 4)); // [1, 2, 3, 4]
```

### Zipping

```java
Collection<String> pairs = Collection.of(1, 2, 3)
    .zip(List.of("a", "b"), (number, letter) -> number + letter);
// ["1a", "2b"] — stops at the shorter collection
```

### Reduction

```java
Collection<Integer> nums = Collection.of(1, 2, 3, 4, 5);

double sum = nums.sum();                         // 15.0
double sumMapped = nums.sum(n -> n * 2);         // 30.0
OptionalDouble avg = nums.average();              // 3.0
OptionalDouble avgMapped = nums.average(n -> n * 2); // 6.0

Optional<Integer> min = nums.min(); // Optional[1]
Optional<Integer> max = nums.max(); // Optional[5]

String joined = Collection.of("a", "b", "c").join(", "); // "a, b, c"

Integer reduced = nums.reduce(0, (acc, n) -> acc + n); // 15
Optional<Integer> reduced2 = nums.reduce((a, b) -> a + b); // Optional[15]

// Exact decimal totals (0.1 + 0.2 == 0.3, where double sum drifts):
BigDecimal exact = Collection.of(new BigDecimal("0.10"), new BigDecimal("0.20")).sumBigDecimal();
BigDecimal mapped = Collection.of("0.10", "0.20").sumBigDecimal(BigDecimal::new);
BigDecimal zero = Collection.empty().sumBigDecimal(); // BigDecimal.ZERO
```

### Plucking and grouping

```java
Collection<Map<String, Object>> users = Collection.of(
    Map.of("id", 1, "name", "Alice"),
    Map.of("id", 2, "name", "Bob")
);

Collection<Object> names = users.pluck(u -> u.get("name")); // ["Alice", "Bob"]

// pluckPath for nested data:
Collection<Map<String, Object>> data = Collection.of(
    Map.of("user", Map.of("name", "Alice")),
    Map.of("user", Map.of("name", "Bob"))
);
Collection<Object> plucked = data.pluckPath("user.name"); // ["Alice", "Bob"]

// Group by key:
Collection<Collection.Group<Integer, String>> byLength =
    Collection.of("a", "bb", "cc", "ddd")
        .groupBy(String::length);
// Group(key=1, values=["a"]), Group(key=2, values=["bb", "cc"]), Group(key=3, values=["ddd"])

// Key by:
Collection<Collection.Keyed<Integer, String>> keyed =
    Collection.of("Alice", "Bob")
        .keyBy(s -> s.length());
// Keyed(key=5, value="Alice"), Keyed(key=3, value="Bob")
```

### Partition

```java
Collection.Partition<Integer> partition =
    Collection.of(1, 2, 3, 4, 5).partition(n -> n > 3);

Collection<Integer> matching = partition.matching();       // [4, 5]
Collection<Integer> rejected = partition.rejected();        // [1, 2, 3]
```

### Converting to Map

```java
Collection<String> items = Collection.of("a", "bb", "ccc");

Map<Integer, String> byLength = items.toMap(String::length);
// {1="a", 2="bb", 3="ccc"}

Map<Integer, Integer> withValues = items.toMap(String::length, String::length);
// {1=1, 2=2, 3=3}

// Predicate and collection overloads
Collection<Integer> evens = Collection.of(1, 2, 3, 4).only(n -> n % 2 == 0);
Collection<Integer> odds = Collection.of(1, 2, 3, 4).except(n -> n % 2 == 0);
Collection<Integer> merged = Collection.of(1, 2).concat(List.of(3, 4));
```

### Conditional chaining and debugging

```java
Collection<Integer> result = Collection.of(1, 2, 3)
    .tap(c -> System.out.println("Before filter: " + c.join(",")))
    .filter(n -> n > 1)
    .tap(c -> System.out.println("After filter: " + c.join(",")));

Collection<Integer> conditional = Collection.of(1, 2, 3, 4, 5)
    .when(true, c -> c.filter(n -> n > 3))   // applies: [4, 5]
    .unless(false, c -> c.filter(n -> n > 2)); // does not apply

String firstMatch = Collection.of("x", "y", "z").firstWhere(s -> s.equals("y")); // "y"
String withFallback = Collection.of("x", "z").firstWhere(s -> s.equals("y"), "default"); // "default"
```

### Flatten

```java
Collection<Object> nested = Collection.of(
    List.of(1, 2),
    Collection.of(3, 4),
    5
);
Collection<Object> flat = nested.flatten(); // [1, 2, 3, 4, 5]
```

### Record types

```java
Collection.Group<String, Integer> group = new Collection.Group<>("even", Collection.of(2, 4));
group.key();    // "even"
group.values(); // Collection[2, 4]

Collection.Keyed<Integer, String> keyed = new Collection.Keyed<>(3, "Bob");
keyed.key();   // 3
keyed.value(); // "Bob"

Collection.Partition<Integer> p = new Collection.Partition<>(
    Collection.of(4, 5), Collection.of(1, 2, 3)
);
p.matching(); // [4, 5]
p.rejected(); // [1, 2, 3]
```

## Page

`Page<T>` is a single page of results: the items plus the totals needed to render pagination. Pair it with `Collection.forPage` for in-memory lists, or with `QueryBuilder.limit(...).offset(...)` for databases.

```java
Page<String> page = new Page<>(List.of("c", "d"), 5, 2, 2);

page.items();       // ["c", "d"]
page.total();       // 5
page.page();        // 2
page.perPage();     // 2
page.totalPages();  // 3
page.hasMore();     // true (page 2 of 3)
page.hasPrevious(); // true
page.offset();      // 2 — feed straight into .offset(page.offset())

Page<String> empty = Page.empty(1, 10); // zero-result page

// Map items (entities to DTOs) while keeping the totals:
Page<Integer> lengths = page.map(String::length); // items [1, 1], total still 5

// In-memory slicing (1-based pages; past the end returns empty):
Collection<String> slice = Collection.of("a", "b", "c", "d", "e").forPage(2, 2);
// ["c", "d"]
```

## Input

`Input` wraps user input from requests with sanitization methods.

### Creating input

```java
Input input = Input.from(Map.of(
    "name", "  Alice  ",
    "email", "<b>alice@example.com</b>",
    "file", "../../etc/passwd",
    "tags", "java,clojure,scala",
    "age", "25",
    "active", "true"
));
Input empty = Input.empty();
```

### Reading values

```java
Map<String, String> allValues = input.values();
Optional<String> raw = input.raw("name");          // "  Alice  "

// Sanitized helpers:
Optional<String> text = input.text("name");         // "Alice" (trimmed, no HTML)
String withDefault = input.text("name", "Guest");   // "Alice" or "Guest"

// File paths:
Optional<String> filename = input.filename("file"); // "passwd" (last path segment, sanitized)
String namedFile = input.file("file", "default");   // alias for filename with a fallback
String fileSafe = input.file("file", "default.txt");

// Arrays:
Collection<String> tags = input.array("tags"); // Collection["java", "clojure", "scala"]

// Typed:
Optional<Integer> age = input.integer("age");
int age = input.integer("age", 0);
Optional<Long> count = input.longValue("count");
long count = input.longValue("count", 0L);
Optional<Double> price = input.decimal("price");
double price = input.decimal("price", 0.0);
Optional<Boolean> active = input.bool("active");
boolean active = input.bool("active", false);
```

### Transformation

```java
Input merged = input.merge(Map.of("role", "admin"));
Input subset = input.only("name", "email");
Input without = input.except("file");

Input tapped = input.tap(in -> System.out.println("Values: " + in.values()));
```

### Validation

```java
Validation validation = input.validate(); // uses default validation rules
// or with custom registry:
ValidationRuleRegistry registry = app.make(ValidationRuleRegistry.class);
Validation validation = input.validate(registry);
Validation explicit = Validation.of(input, registry);
```

## Validation

`Validation` provides a fluent validation chain.

```java
Validation v = Validation.of(Input.from(Map.of(
    "name", "Al",
    "email", "not-an-email",
    "age", "150",
    "role", "superadmin"
)));

try {
    v.required("name")
        .required("email")
        .minLength("name", 3)
        .email("email")
        .integer("age")
        .between("age", 18, 120)
        .oneOf("role", List.of("admin", "user", "moderator"))
        .validate(); // throws if any validation fails
} catch (ValidationException e) {
    Map<String, List<String>> errors = e.errors();
    // errors: {email=[...], age=[...], role=[...]}
}
```

### Validation methods (all return `Validation` for chaining)

```java
Validation.of(input)
    .required("name")                                   // field must not be blank
    .requiredIf("tax_id", true)                         // required conditionally
    .minLength("password", 8)                           // minimum string length
    .maxLength("bio", 500)                              // maximum string length
    .length("username", 3, 20)                         // exact length range
    .integer("age")                                     // must be parseable as integer
    .between("age", 18, 120)                            // integer within range
    .matches("color", Pattern.compile("#[0-9a-fA-F]{6}")) // regex match
    .email("email")                                     // RFC-like email pattern
    .url("website")                                     // http(s) URL
    .uuid("token")                                      // canonical UUID hex form
    .date("birthdate")                                  // valid YYYY-MM-DD date
    .before("birthdate", LocalDate.of(2020, 1, 1))      // date strictly before
    .after("signed_at", LocalDate.of(2024, 1, 1))       // date strictly after
    .confirmed("password")                              // equals password_confirmation
    .unique("email", email -> users.existsByEmail(email)) // repository exists-check
    .oneOf("role", List.of("admin", "user"))            // must be in allowed set
    .pathExists("upload_dir")                           // filesystem path exists
    .fileExists("config_path")                          // file exists
    .directoryExists("output_dir")                      // directory exists
    .readableFile("log_path")                           // file is readable
    .writableFile("cache_path")                         // file is writable
    .hasExtension("avatar", "jpg", "png")               // file extension check
    .maxBytes("upload", 5_242_880)                      // max file size
    .rule(customRule1, customRule2)                     // custom composed rules
    .custom(myRule)                                     // single custom rule
    .rule("adult_age")                                  // registry-loaded rule by name
    .validate();                                        // run validation (throws or returns Input)
```

### Getting errors without exception

```java
Validation v = Validation.of(input)
    .required("email")
    .email("email");

Map<String, List<String>> errors = v.errors(); // empty if valid, populated if not
Input validated = v.validate(); // throws if invalid
```

## ValidationRule

`ValidationRule` is the abstract base for reusable validation rules.

```java
// Custom rule as a subclass:
public final class AdultAgeRule extends ValidationRule {
    public String name() { return "adult_age"; }
    public String key()  { return "age"; }

    protected boolean passes(Input input) {
        return input.integer("age").map(a -> a >= 18).orElse(false);
    }

    protected String message() {
        return "You must be at least 18 years old";
    }
}

// Using the rule:
ValidationRule rule = new AdultAgeRule();
Optional<String> error = rule.validate(input); // Optional.empty() if passes, else error message
```

### Ad-hoc rules

```java
ValidationRule evenRule = ValidationRule.of(
    "even", "number",
    input -> input.integer("number").map(n -> n % 2 == 0).orElse(false),
    "Number must be even"
);
```

### Rule composition

```java
ValidationRule combined = rule1.and(rule2);  // passes only if both pass
ValidationRule either = rule1.or(rule2);     // passes if either passes
ValidationRule not = rule1.negate("Must not be adult");  // inverts
ValidationRule named = rule1.named("custom_name");       // override name
ValidationRule rekeyed = rule1.onKey("other_field");      // override field key
```

## ValidationRuleRegistry

`ValidationRuleRegistry` stores rules for lookup by name.

```java
ValidationRuleRegistry registry = new ValidationRuleRegistry();

registry.register(new AdultAgeRule());
registry.register(ValidationRule.of("strong_password", "password",
    input -> input.text("password").map(p -> p.length() >= 8).orElse(false),
    "Password must be at least 8 characters"
));

Optional<ValidationRule> rule = registry.find("adult_age");
List<ValidationRule> allRules = registry.all();
```

## Str

String utility methods.

```java
Str.isBlank(null);           // true
Str.isBlank("");             // true
Str.isBlank("  ");           // true
Str.isNotBlank("hello");     // true

Str.trimToNull("  ");        // null
Str.trimToNull(" hi ");      // "hi"
Str.defaultIfBlank("", "default");   // "default"
Str.defaultIfBlank("hello", "default"); // "hello"

Str.toSlug("Hello World!");         // "hello-world"
Str.toSnakeCase("userName");        // "user_name"
Str.toCamelCase("user_name");       // "userName"
Str.capitalize("hello");            // "Hello"
Str.repeat("ab", 3);                // "ababab"

Str.random(16); // e.g. "k7QaZ9mP2xRtY4wWs" — [A-Za-z0-9], for non-secret identifiers
// For tokens that guard access, use Security.randomToken instead (Base64URL).

Str.mask("alice@example.com", 2, 4, '*');
// "al***********.com" — first 2 and last 4 chars kept, 11 chars masked
// when prefix + suffix >= length, the original value is returned unchanged
```

## Arr

Array utility methods.

```java
String[] arr = {"a", "b", null, "c"};

Arr.isEmpty(arr);              // false
Arr.isNotEmpty(arr);           // true
Arr.first(arr);                // "a"
Arr.last(arr);                 // "c"
Arr.contains(arr, "b");        // true

List<String> list = Arr.toList(arr);     // ["a", "b", null, "c"]
List<String> compact = Arr.compact(arr); // ["a", "b", "c"]

List<List<String>> chunks = Arr.chunk(arr, 2);
// [["a", "b"], [null, "c"]]

List<String> listChunk = Arr.chunk(List.of("a", "b", "c", "d"), 2);
// [["a", "b"], ["c", "d"]]
```

## Csv

Strict RFC-4180 parsing and rendering: quoted fields, escaped quotes (`""`), commas and line breaks inside quotes, CRLF or LF endings. Malformed input throws instead of guessing. Blank lines parse as a single empty field — filter them when importing user files.

```java
List<List<String>> rows = Csv.parse("name,age\r\nAlice,30\n\"Bob \"\"B\"\"\",25");
// [["name", "age"], ["Alice", "30"], ["Bob \"B\"", "25"]]

// First row as headers; short rows get "" for missing columns,
// extra values and duplicate headers throw (usually a misaligned file):
List<Map<String, String>> users = Csv.parseWithHeader("email,age\nann@x.io,30\n");
// [{email=ann@x.io, age=30}]

List<List<String>> fromFile = Csv.read(Path.of("import/users.csv"));
List<Map<String, String>> mapped = Csv.readWithHeader(Path.of("import/users.csv"));

// Rendering (LF endings, trailing newline, null renders as empty):
String out = Csv.render(List.of(List.of("email", "note"), List.of("a@x.io", "says \"hi\"")));
Csv.write(Path.of("export/users.csv"), rows); // creates parent dirs
// Round-trips: Csv.parse(Csv.render(rows)) returns the input (nulls as "").
```

## File

File system utilities.

```java
Path dir = File.ensureDirectory(Path.of("storage/logs"));
Path parent = File.ensureParentDirectory(Path.of("storage/logs/app.log"));

String content = File.readString(Path.of("config/app.yaml"));
File.writeString(Path.of("output.txt"), "Hello World");

String ext = File.extension(Path.of("document.pdf"));  // "pdf"
String base = File.baseName(Path.of("/path/file.txt")); // "file"
boolean isPdf = File.hasExtension(Path.of("doc.pdf"), "pdf"); // true

Path safePath = File.safeResolve(Path.of("/base"), "sub", "file.txt");
// /base/sub/file.txt — prevents path traversal

// Traversal is rejected rather than silently rewritten:
// File.safeResolve(Path.of("/base"), "../../etc/passwd")
//   throws IllegalArgumentException("Resolved path escapes base directory: ...")
```

## Image

Image inspection utilities.

```java
Path imagePath = Path.of("photo.jpg");

boolean isImage = Image.isImage(imagePath);
Optional<Image.Info> info = Image.info(imagePath);

if (info.isPresent()) {
    int w = info.get().width();
    int h = info.get().height();
    String fmt = info.get().format();  // "JPEG", "PNG", etc.
    Image.Dimensions dims = info.get().dimensions();
    int dw = dims.width();
    int dh = dims.height();
}

Image.Dimensions dims2 = Image.dimensions(imagePath);
BufferedImage buf = Image.read(imagePath);
```

### Fluent Image.Handle

```java
Image.Handle handle = Image.of(imagePath);

handle.exists();       // boolean
handle.isImage();      // boolean
handle.path();         // Path
handle.width();        // int
handle.height();       // int
handle.format();       // String ("jpeg", "png", ...)
handle.info();         // Optional<Image.Info>
handle.dimensions();   // Image.Dimensions
handle.read();         // BufferedImage
handle.resize(300, 200); // BufferedImage, exact dimensions
handle.thumbnail(Path.of("thumb.png"), 300, 300); // aspect-fit thumbnail file

Image.Handle checked = Image.of(imagePath)
    .when(isProduction, img -> img /* validate dimensions */)
    .unless(isProduction, img -> img /* skip check in dev */);
```

### Resizing and thumbnails

```java
// Exact dimensions, bicubic interpolation (pure Java2D, works headless):
BufferedImage scaled = Image.resize(Image.read(imagePath), 300, 200);

// Aspect-preserving fit inside a box; never upscales small images:
Image.Dimensions fitted = Image.fit(new Image.Dimensions(800, 400), 300, 300);
// Dimensions[width=300, height=150]

// Read, fit and write in one call. The format comes from the target
// extension ("thumb.webp"); an extensionless target writes PNG:
Path thumb = Image.thumbnail(imagePath, Path.of("thumb.png"), 300, 300);
Image.write(scaled, Path.of("exact.jpg"));
```

## Http

HTTP client utility using JDK `HttpClient`.

```java
Http.Handle client = Http.of("https://api.example.com");
Http.Handle fromUri = Http.of(URI.create("https://api.example.com"));
// or
Http.Handle client = Http.client().baseUrl("https://api.example.com");
Http.Handle uriBased = Http.client().baseUrl(URI.create("https://api.example.com")); // URI overload

// GET
Http.Response response = client.get("/users");
int status = response.status();
Map<String, List<String>> headers = response.headers();
byte[] body = response.body();
String text = response.bodyText();
boolean ok = response.successful(); // status 2xx
Optional<String> ct = response.contentType();
Optional<String> header = response.header("Content-Type");

// Encoded query parameters (repeat names keep every value)
Http.Response search = Http.of("https://api.example.com")
    .query("q", "hello world")
    .query("tag", "a")
    .query("tag", "b") // ?q=hello+world&tag=a&tag=b
    .get("/search");
Http.Response paged = client.query(Map.of("page", "2")).get("/users?sort=asc");
// merges with the query already in the path: /users?sort=asc&page=2

// Convenience methods
Http.Response json = client.getJson("/users/1");
Http.Response head = client.head("/resource");
Http.Response deleted = client.delete("/users/1");

// POST/PUT/PATCH with JSON body
Http.Response created = client.postJson("/users", "{\"name\":\"Alice\"}");
Http.Response updated = client.putJson("/users/1", "{\"name\":\"Bob\"}");
Http.Response patched = client.patchJson("/users/1", "{\"name\":\"Bob\"}");

// Form and text
Http.Response form = client.postForm("/login", Map.of("username", "alice", "password", "secret"));
Http.Response textResp = client.postText("/echo", "Hello");

// Download to file
Path saved = client.download("/files/report.pdf", Path.of("downloads/report.pdf"));

// Custom request
Http.Response custom = client.send("GET", "/path", null, null);

// Configuration
Http.Handle configured = Http.of("https://api.example.com")
    .timeout(Duration.ofSeconds(10))
    .connectTimeout(Duration.ofSeconds(5))
    .withHeader("Authorization", "Bearer token123")
    .withHeaders(Map.of("X-Custom", "value"))
    .when(useRetry, c -> c.timeout(Duration.ofSeconds(30)))
    .unless(debug, c -> c.withHeader("X-Debug", "off"));

// Resilience: retries + circuit breaker (opt-in, off by default)
Http.Handle resilient = Http.of("https://api.example.com")
    .connectTimeout(Duration.ofSeconds(5))
    .timeout(Duration.ofSeconds(10))       // per-attempt bound
    .retry(3, Duration.ofMillis(200))      // IO failures + 408/429/502/503/504
    .circuitBreaker(new CircuitBreaker(5, Duration.ofSeconds(30)));

// Unit tests: scripted fakes, no network. Responses serve in order;
// once exhausted, the last one repeats. Query and headers are
// accepted but ignored by the fake.
Http.Handle fake = Http.fake(List.of(
    new Http.Response(200, Map.of(), "one".getBytes()),
    new Http.Response(201, Map.of(), "two".getBytes())));
fake.get("/anything").bodyText(); // "one"
fake.get("/anything").bodyText(); // "two"
fake.get("/anything").bodyText(); // "two" (repeats)
```

- `retry(maxAttempts, backoff)` retries IO failures and statuses `408/429/502/503/504` with a constant backoff; other statuses return immediately. The default is a single attempt, so existing callers are unaffected.
- `connectTimeout(duration)` bounds connection setup; `timeout(duration)` bounds each attempt.
- `circuitBreaker(breaker)` rejects calls while the breaker is open (`IllegalStateException`), counts IO failures and `5xx` against it, and resets on any other result. Share one `CircuitBreaker` per host; `breaker.state()` reports `CLOSED`, `OPEN` or `HALF_OPEN` (half-open admits one trial after the reset timeout).
- Delivery is still at-most-once per attempt set: use it together with [idempotency keys](security.md#idempotencymiddleware) for safe retries of mutating calls.

## Ai

AI client utility for OpenAI-compatible chat APIs.

```java
// From config file (generated by ai:install)
Ai.Handle ai = Ai.from(Path.of(".javelin/ai.properties"));

// Or configure manually
Ai.Handle ai = Ai.of("https://api.openai.com")
    .chatPath("/v1/chat/completions")
    .provider("openai")
    .model("gpt-4")
    .apiKey("sk-...")
    .system("You are a helpful assistant.")
    .temperature(0.7)
    .timeout(Duration.ofSeconds(60))
    .withHeader("X-Custom", "value")
    .withHeaders(Map.of("X-Tenant", "acme"));

String provider = ai.provider();
String model = ai.model();
String system = ai.system();
```

### Non-streaming chat

```java
Ai.Reply reply = ai.chat("What is Javelin?");

reply.provider();     // "openai"
reply.model();        // "gpt-4"
reply.text();         // "Javelin is a Java web framework..."
reply.rawPayload();   // raw JSON response
reply.streamed();     // false

// With message history
List<Ai.Message> messages = List.of(
    Ai.Message.system("You are a helpful assistant."),
    Ai.Message.user("What is Javelin?"),
    Ai.Message.assistant("Javelin is a Java web framework..."),
    Ai.Message.user("Show me an example")
);
Ai.Reply reply2 = ai.chat(messages);
```

### Streaming chat

```java
StringBuilder full = new StringBuilder();
Ai.Reply reply = ai.stream("Write a poem", token -> {
    full.append(token);
    System.out.print(token); // print tokens as they arrive
});
// full.toString() contains the complete response
reply.streamed(); // true

// Streaming with message history
Ai.Reply streamed = ai.stream(messages, System.out::print);
```

### Unit tests

```java
// Scripted fakes, no network: replies serve in order, then the last repeats.
// Streaming delivers the reply as a single token.
Ai.Handle fake = Ai.fake(List.of("hello", "world"));

fake.chat("hi").text();              // "hello"
fake.stream("hi", System.out::print) // prints "world", streamed() is true
    .text();                         // "world"
```

### Conditional configuration

```java
Ai.Handle handle = Ai.client()
    .baseUrl("https://api.openai.com")
    .model("gpt-4")
    .when(isStreaming, h -> h.temperature(0.8))
    .unless(useCache, h -> h.timeout(Duration.ofSeconds(5)));
```

## Date

Date utility methods (all UTC-based).

```java
LocalDate today = Date.today();
LocalDateTime now = Date.now();
Instant instant = Date.nowInstant();

// Parsing
Optional<LocalDate> parsed = Date.parseDate("2024-01-15");
Optional<LocalDate> eu = Date.parseDate("15/01/2024", "dd/MM/yyyy");
Optional<LocalDateTime> parsedDt = Date.parseDateTime("2024-01-15T10:30:00");
Optional<LocalDateTime> euDt = Date.parseDateTime("15-01-2024 10:30", "dd-MM-yyyy HH:mm");
Optional<Instant> parsedInstant = Date.parseInstant("2024-01-15T10:30:00Z");

LocalDate required = Date.requireDate("2024-01-15", "Invalid date");
LocalDateTime requiredDt = Date.requireDateTime("2024-01-15T10:30:00", "Invalid datetime");

// Formatting
String formatted = Date.format(LocalDate.now());       // "2024-01-15"
String formattedDt = Date.format(LocalDateTime.now()); // "2024-01-15T10:30:00"
String iso = Date.format(instant);                     // "2024-01-15T10:30:00Z"
String euFmt = Date.format(LocalDate.of(2024, 1, 15), "dd/MM/yyyy"); // "15/01/2024"

// Manipulation
LocalDate later = Date.addDays(today, 7);
LocalDate earlier = Date.subtractDays(today, 3);

// Comparison
boolean past = Date.isPast(today.minusDays(1));   // true
boolean future = Date.isFuture(today.plusDays(1)); // true
long days = Date.daysBetween(today, today.plusDays(10)); // 10
```

## Num

Number utility methods.

```java
Num.clamp(15, 1, 10);   // 10
Num.clamp(-5, 1, 10);   // 1
Num.clamp(99L, 1L, 10L); // 10
Num.clamp(9.9, 0.0, 5.0); // 5.0

Num.parseInt("42");       // Optional[42]
Num.parseInt("  42  ");   // Optional[42] (trimmed)
Num.parseInt("abc");      // Optional.empty() — no NumberFormatException tax
Num.parseInt(null);       // Optional.empty()
Num.parseInt("abc", 7);   // 7 (fallback)

Num.parseLong("1234567890123"); // Optional[1234567890123]
Num.parseLong("12.5");          // Optional.empty()
Num.parseDouble("2.5");         // Optional[2.5]
```

## Retry

Retries flaky operations with a constant backoff. For HTTP calls prefer `Http.Handle.retry(...)`, which also understands retryable statuses and circuit breakers; use this for everything else (queue handlers, file imports, ad-hoc remote calls).

```java
// Succeeds on the third attempt; throws the last failure when attempts run out.
String result = Retry.call(3, Duration.ofMillis(200), () -> remote.fetch());

// Retry only matching failures; anything else rethrows immediately.
String result = Retry.call(3, Duration.ofMillis(200),
    e -> e instanceof IOException,
    () -> remote.fetch());

// Void operations:
Retry.run(3, Duration.ofMillis(200), () -> importer.run());

// Interrupts are never retried: the thread flag is restored and the
// InterruptedException propagates as-is.
```

## Obj

Object utility methods.

```java
String value = Obj.coalesce(null, "default");           // "default"
String value2 = Obj.coalesce(null, () -> compute());    // lazy fallback

boolean anyMatch = Obj.equalsAny("b", "a", "b", "c");  // true

int hash = Obj.hash("a", 42, null);    // combined hash of all values

boolean isString = Obj.isType("hello", String.class);   // true
String casted = Obj.requireType(obj, String.class); // casts or throws
```

## Validator

Precondition checking utilities.

```java
Validator.require(age >= 18, "Must be adult");
Validator.requireState(isInitialized, "Not initialized");

String nonNull = Validator.requireNonNull(name, "name is required");
String nonBlank = Validator.requireNonBlank(input, "input must not be blank");
String exactLen = Validator.requireLength("abc", 1, 10, "length out of range");

int between = Validator.requireBetween(25, 18, 120, "age out of range");
long betweenL = Validator.requireBetween(1000L, 1L, 10000L, "value out of range");

String matching = Validator.requireMatches("abc123",
    Pattern.compile("\\w+"), "must be alphanumeric");

String choice = Validator.requireOneOf("admin",
    List.of("admin", "user"), "invalid role");

Collection<String> nonEmpty = Validator.requireNotEmpty(List.of("a"), "list is empty");
Map<String, String> nonEmptyMap = Validator.requireNotEmpty(Map.of("k", "v"), "map is empty");
```

## Html

HTML sanitization utilities.

```java
String escaped = Html.escape("<script>alert('xss')</script>");
// "&lt;script&gt;alert(&#x27;xss&#x27;)&lt;/script&gt;"

String stripped = Html.stripTags("<p>Hello <b>World</b></p>");
// "Hello World"
```

## Security

Security-oriented utility methods.

```java
boolean equal = Security.constantTimeEquals("token123", "token123"); // true
boolean notEqual = Security.constantTimeEquals("token123", "token456");

String hash = Security.sha256Hex("hello");
// "2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824"

String token = Security.randomToken(32); // 32 random bytes, Base64URL without padding = 43 chars

String safe = Security.sanitizeFilename("../../etc/passwd");
// "passwd" — keeps the last path segment and replaces other characters
```

## Notes

- All helpers are stateless and JDK-only.
- Use them when you want Laravel-style convenience without hidden framework behavior.
- `ValidationRule` subclasses placed in `app/validation/` are auto-loaded by the starter.
- `Collection`, `Input`, and `Validation` are designed for fluent chaining — each method returns a new instance.
