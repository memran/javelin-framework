package io.javelin.cli.modules;

import io.javelin.cli.CliException;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/** Explicit catalog of official modules; unknown Maven coordinates are allowed as third-party modules. */
public final class ModuleCatalog {
    private static final String GROUP = "io.github.memran.javelin";
    private static final Map<String, ModuleInfo> OFFICIAL = official();

    private ModuleCatalog() {
    }

    public record ModuleInfo(String name, String group, String artifact, String providerClass,
                             String description, boolean official) {
    }

    public static Map<String, ModuleInfo> officialModules() {
        return OFFICIAL;
    }

    public static Optional<ModuleInfo> find(String token) {
        String key = token == null ? "" : token.toLowerCase(Locale.ROOT);
        if (key.contains(":")) {
            String[] parts = key.split(":", 3);
            if (parts.length < 2 || parts[0].isBlank() || parts[1].isBlank()) {
                return Optional.empty();
            }
            return Optional.of(new ModuleInfo(parts[1], parts[0], parts[1], null,
                    "Third-party Maven artifact", false));
        }
        return Optional.ofNullable(OFFICIAL.get(key));
    }

    public static ModuleInfo required(String token) {
        return find(token).orElseThrow(() -> new CliException("Unknown module: " + token,
                "Use module:list to see official names or pass group:artifact[:version]."));
    }

    private static Map<String, ModuleInfo> official() {
        Map<String, ModuleInfo> modules = new LinkedHashMap<>();
        add(modules, "core", "javelin-core", null, "Contracts, container, routing and kernel");
        add(modules, "config", "javelin-config", null, "YAML and environment configuration");
        add(modules, "starter", "javelin-starter", null, "Default runtime wiring");
        add(modules, "http-jdk", "javelin-http-jdk", null, "JDK HTTP server adapter");
        add(modules, "http-netty", "javelin-http-netty", null, "Netty HTTP adapter");
        add(modules, "http-undertow", "javelin-http-undertow", null, "Undertow HTTP adapter");
        add(modules, "json-jackson", "javelin-json-jackson",
                "io.javelin.json.jackson.JacksonJsonServiceProvider", "Jackson JSON mapping");
        add(modules, "view-pebble", "javelin-view-pebble",
                "io.javelin.view.pebble.PebbleViewServiceProvider", "Pebble templates");
        add(modules, "security", "javelin-security", "io.javelin.security.SessionAuthServiceProvider",
                "Sessions, authentication, CORS and secure headers");
        add(modules, "validation", "javelin-validation",
                "io.javelin.validation.ValidationServiceProvider", "Validation primitives");
        add(modules, "exception", "javelin-exception",
                "io.javelin.exception.ExceptionHandlerServiceProvider", "Error handling and redaction");
        add(modules, "support", "javelin-support", null, "Small shared helpers");
        add(modules, "db-jdbc", "javelin-db-jdbc", null, "JDBC databases");
        add(modules, "db-migration", "javelin-db-migration", null, "YAML migration runner");
        add(modules, "cache-caffeine", "javelin-cache-caffeine",
                "io.javelin.cache.caffeine.CaffeineCacheServiceProvider", "Local cache");
        add(modules, "cache-valkey", "javelin-cache-valkey",
                "io.javelin.cache.valkey.ValkeyCacheServiceProvider", "Valkey cache");
        add(modules, "storage", "javelin-storage",
                "io.javelin.storage.StorageServiceProvider", "XFile-based file storage");
        add(modules, "queue", "javelin-queue", "io.javelin.queue.QueueServiceProvider", "Queue contracts");
        add(modules, "queue-file", "javelin-queue-file",
                "io.javelin.queue.file.FileQueueServiceProvider", "Broker-free file queue");
        add(modules, "queue-database", "javelin-queue-database",
                "io.javelin.queue.database.DatabaseQueueServiceProvider", "Database queue");
        add(modules, "queue-valkey", "javelin-queue-valkey",
                "io.javelin.queue.valkey.ValkeyQueueServiceProvider", "Valkey queue");
        add(modules, "queue-rabbitmq", "javelin-queue-rabbitmq",
                "io.javelin.queue.rabbitmq.RabbitMqQueueServiceProvider", "RabbitMQ queue");
        add(modules, "queue-nats", "javelin-queue-nats",
                "io.javelin.queue.nats.NatsQueueServiceProvider", "NATS JetStream queue");
        add(modules, "events", "javelin-events", "io.javelin.events.EventServiceProvider", "Event dispatcher");
        add(modules, "scheduler", "javelin-scheduler",
                "io.javelin.scheduler.SchedulerServiceProvider", "Task scheduler");
        add(modules, "mail", "javelin-mail", "io.javelin.mail.MailServiceProvider", "SMTP and test mail");
        add(modules, "provider-loader", "javelin-provider-loader",
                "io.javelin.providers.ProviderRegistryServiceProvider", "Provider manifests and conflicts");
        add(modules, "observability", "javelin-observability",
                "io.javelin.observability.ObservabilityServiceProvider", "Health, metrics and tracing");
        add(modules, "deployment", "javelin-deployment", null, "Production validation and benchmarks");
        return Map.copyOf(modules);
    }

    private static void add(Map<String, ModuleInfo> modules, String name, String artifact,
                            String providerClass, String description) {
        modules.put(name, new ModuleInfo(name, GROUP, artifact, providerClass, description, true));
    }
}
