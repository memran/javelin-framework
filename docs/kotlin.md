# Using Kotlin in your app

Javelin itself stays Java — no `kotlin-stdlib` in any `javelin-*` artifact — but apps can be written in Kotlin today with no framework fork. The framework's explicit style (provider registration, SAM handler interfaces, no annotation processing) maps cleanly onto Kotlin. For the full API reference see [Core](modules/core.md) and the [Agent Guide](agent-guide.md).

## 1. Requirements

* Run on **JDK 25** (the framework targets `release 25`, so its bytecode needs a 25+ runtime).
* Use **Kotlin 2.2+**. Set `jvmTarget` to `21` if your Kotlin version does not offer a `25` target yet — older bytecode runs fine on JDK 25, since only the runtime version must be >= the library's.

## 2. Add Kotlin to a generated app

In the app's `pom.xml` (`javelin new my-app` output), add the standard Kotlin pieces alongside the existing compiler plugin. Ordering matters: `kotlin-maven-plugin` must run before `maven-compiler-plugin` so mixed sources compile together.

```xml
<properties>
    <kotlin.version>2.2.0</kotlin.version>
</properties>
<dependencies>
    <dependency>
        <groupId>org.jetbrains.kotlin</groupId>
        <artifactId>kotlin-stdlib</artifactId>
        <version>${kotlin.version}</version>
    </dependency>
</dependencies>
<build>
    <plugins>
        <plugin>
            <groupId>org.jetbrains.kotlin</groupId>
            <artifactId>kotlin-maven-plugin</artifactId>
            <version>${kotlin.version}</version>
            <executions>
                <execution>
                    <id>compile</id>
                    <phase>process-sources</phase>
                    <goals><goal>compile</goal></goals>
                    <configuration>
                        <sourceDirs>
                            <sourceDir>${project.basedir}/src/main/kotlin</sourceDir>
                            <sourceDir>${project.basedir}/src/main/java</sourceDir>
                        </sourceDirs>
                        <jvmTarget>21</jvmTarget>
                    </configuration>
                </execution>
            </executions>
        </plugin>
    </plugins>
</build>
```

Put Kotlin sources under `src/main/kotlin`; Java and Kotlin can coexist in the same app.

## 3. Routes and middleware are just lambdas

`RouteHandler` and `Middleware` are Java SAM interfaces, so Kotlin lambdas work directly. The `throws Exception` on the Java side needs no handling on yours:

```kotlin
import io.javelin.core.Response

router.get("/hello") { _ -> Response.ok("hi") }
router.post("/users").middleware(AuthMiddleware()) { req ->
    Response.json(mapOf("name" to req.input("name")))
}
```

## 4. Providers are plain classes

No annotations, no scanning — implement the interface and register it like any Java provider:

```kotlin
import io.javelin.core.Application
import io.javelin.core.ServiceProvider

class BillingProvider : ServiceProvider {
    override fun register(app: Application) {
        app.container().singleton(BillingService::class.java) {
            BillingService(app.make(Config::class.java))
        }
    }
}
```

## 5. Container auto-wiring and default arguments

The container auto-resolves constructors by picking the widest one. Kotlin classes with default arguments compile to an extra synthetic `(..., int, DefaultConstructorMarker)` overload that is *wider* than the real primary constructor, so unguarded auto-wiring would try to resolve `int` and fail. The container skips synthetic constructors and `DefaultConstructorMarker` overloads (locked by `ContainerTest.ignoresKotlinDefaultArgumentMarkerOverloads`), so this works:

```kotlin
class GreetingService(val dep: Dependency, val name: String = "world")

// Resolves via the real (Dependency, String) constructor... only if `String`
// is bound. It usually isn't, so prefer the explicit style below.
```

In practice, prefer explicit bindings — it matches the framework's explicit-wiring philosophy and never depends on constructor heuristics:

```kotlin
app.container().singleton(GreetingService::class.java) {
    GreetingService(app.make(Dependency::class.java))
}
```

One caveat to know: skipping the synthetic overload means the container does **not** honor Kotlin default values. Auto-wiring `GreetingService` above would resolve `name` through the container (a `String` auto-constructs to `""`) instead of using `"world"`. If you want the declared default, pass it explicitly in the binding. Explicit binding is required (not just preferred) whenever a parameter has no meaningful binding, e.g. config strings and primitives.

## 6. Nullability

Core APIs (`Request`, `Response`, `Container`) carry no nullability annotations yet, so Kotlin sees platform types. Treat them as non-null where the docs say so, and avoid `!!` — use explicit checks at trust boundaries (request input, headers).

## 7. Test it

Unit-test Kotlin handlers and providers with plain JUnit 5 + `kotlin-test` (or plain JUnit assertions); route tests run in-process exactly as in [Testing your app](tutorials/testing.md):

```kotlin
@Test
fun `hello returns 200`() {
    val response = helloHandler.handle(testRequest())
    assertEquals(200, response.status())
}
```

## Not yet supported

* `make:*` generators and `javelin new` emit Java stubs only — create `.kt` files by hand or convert the stubs.
* There is no Gradle example; the supported path is Maven as above.
* No `javelin-kotlin` DSL module (reified `make<T>()`, route builders). If the boilerplate ever hurts enough to justify one, it will arrive as an opt-in adapter, not core.
