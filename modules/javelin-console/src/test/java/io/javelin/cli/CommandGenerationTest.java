package io.javelin.cli;

import io.javelin.cli.output.ConsoleOutput;
import io.javelin.core.Application;
import io.javelin.core.Config;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class CommandGenerationTest {
    @Test
    void createsProviderAndMiddlewareFromTemplates() throws Exception {
        Path root = Files.createTempDirectory("javelin-provider-cli");
        CommandContext context = new CommandContext(null, root,
                new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));
        ConsoleKernel kernel = new ConsoleKernel(context);

        assertEquals(0, kernel.run(new String[]{"make:provider", "Billing"}));
        assertEquals(0, kernel.run(new String[]{"make:middleware", "Audit"}));

        Path provider = root.resolve("app/providers/BillingProvider.java");
        Path manifest = root.resolve("modules/billing/provider.json");
        Path middleware = root.resolve("app/middleware/AuditMiddleware.java");
        assertTrue(Files.exists(provider));
        assertTrue(Files.exists(middleware));
        assertTrue(Files.readString(manifest).contains("app.providers.BillingProvider"));
        assertTrue(Files.readString(manifest).contains("\"name\": \"billing\""));
    }

    @Test
    void createsDeploymentArtifacts() throws Exception {
        Path root = Files.createTempDirectory("javelin-deploy-cli");
        CommandContext context = new CommandContext(null, root,
                new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));
        ConsoleKernel kernel = new ConsoleKernel(context);

        assertEquals(0, kernel.run(new String[]{"deploy:service"}));
        assertEquals(0, kernel.run(new String[]{"deploy:native-config",
                "--class", "app.providers.BillingProvider", "--resource", "errors/.*"}));

        assertTrue(Files.readString(root.resolve("deploy/javelin.service")).contains("Restart=on-failure"));
        Path reflect = root.resolve("resources/META-INF/native-image/javelin/reflect-config.json");
        Path resources = root.resolve("resources/META-INF/native-image/javelin/resource-config.json");
        assertTrue(Files.exists(reflect));
        assertTrue(Files.exists(resources));
        assertTrue(Files.readString(reflect).contains("app.providers.BillingProvider"));
        assertTrue(Files.readString(resources).contains("errors/.*"));
    }

    @Test
    void routeListAliasIsAvailable() throws Exception {
        Path root = Files.createTempDirectory("javelin-route-alias");
        Config config = new Config() {
            @Override public Optional<String> getString(String key) { return Optional.empty(); }
            @Override public Optional<Integer> getInt(String key) { return Optional.empty(); }
            @Override public Optional<Boolean> getBoolean(String key) { return Optional.empty(); }
            @Override public List<String> getStringList(String key) { return List.of(); }
        };
        CommandContext context = new CommandContext(new Application(config, key -> Optional.empty()), root,
                new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));
        assertEquals(0, new ConsoleKernel(context).run(new String[]{"route:list"}));
    }

    @Test
    void createsControllerFromTemplate() throws Exception {
        Path root = Files.createTempDirectory("javelin-cli");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:controller", "User"});

        assertEquals(0, exit);
        Path controller = root.resolve("app/controllers/UserController.java");
        assertTrue(Files.exists(controller));
        assertTrue(Files.readString(controller).contains("final class UserController"));
        assertTrue(output.toString().contains("Controller created"));
    }

    @Test
    void createsModelFromTemplate() throws Exception {
        Path root = Files.createTempDirectory("javelin-model");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:model", "User"});

        assertEquals(0, exit);
        Path model = root.resolve("app/models/User.java");
        assertTrue(Files.exists(model));
        assertTrue(Files.readString(model).contains("extends Model"));
        assertTrue(Files.readString(model).contains("public User(Database database)"));
        assertTrue(output.toString().contains("Model created"));
    }

    @Test
    void createsCreateTableYamlMigrationFromTemplate() throws Exception {
        Path root = Files.createTempDirectory("javelin-migration");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:migration", "create_users_table", "--table", "users"});

        assertEquals(0, exit);
        Path migrations = root.resolve("database/migrations");
        try (Stream<Path> files = Files.list(migrations)) {
            Path migration = files.findFirst().orElseThrow();
            assertTrue(migration.getFileName().toString().endsWith(".yml"));
            String contents = Files.readString(migration);
            assertTrue(contents.contains("name: create_users_table"));
            assertTrue(contents.contains("type: create-table"));
            assertTrue(contents.contains("table: users"));
            assertTrue(contents.contains("create table users"));
            assertTrue(contents.contains("up:"));
            assertTrue(contents.contains("down:"));
        }
        assertTrue(output.toString().contains("Migration created"));
    }

    @Test
    void createsAddColumnYamlMigrationFromTemplate() throws Exception {
        Path root = Files.createTempDirectory("javelin-migration-add-column");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:migration", "add_avatar_to_users", "--type", "add-column", "--table", "users", "--column", "avatar_path", "--datatype", "varchar(512)"});

        assertEquals(0, exit);
        try (Stream<Path> files = Files.list(root.resolve("database/migrations"))) {
            Path migration = files.findFirst().orElseThrow();
            String contents = Files.readString(migration);
            assertTrue(contents.contains("type: add-column"));
            assertTrue(contents.contains("table: users"));
            assertTrue(contents.contains("column: avatar_path"));
            assertTrue(contents.contains("alter table users add column avatar_path varchar(512)"));
            assertTrue(contents.contains("alter table users drop column avatar_path"));
        }
    }

    @Test
    void createsSeedYamlMigrationFromTemplate() throws Exception {
        Path root = Files.createTempDirectory("javelin-migration-seed");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:migration", "seed_users", "--type", "seed", "--table", "users"});

        assertEquals(0, exit);
        try (Stream<Path> files = Files.list(root.resolve("database/migrations"))) {
            Path migration = files.findFirst().orElseThrow();
            String contents = Files.readString(migration);
            assertTrue(contents.contains("type: seed"));
            assertTrue(contents.contains("table: users"));
            assertTrue(contents.contains("insert into users (name)"));
            assertTrue(contents.contains("delete from users where name = 'Example row'"));
        }
    }

    @Test
    void createsProjectSkeleton() throws Exception {
        Path root = Files.createTempDirectory("javelin-new");
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"new", "crm-app"});

        assertEquals(0, exit);
        Path project = root.resolve("crm-app");
        assertTrue(Files.exists(project.resolve("pom.xml")));
        assertTrue(Files.exists(project.resolve("README.md")));
        assertTrue(Files.readString(project.resolve("README.md")).contains("docs/agent-guide.md"));
        assertTrue(Files.exists(project.resolve("AGENTS.md")));
        assertTrue(Files.readString(project.resolve("AGENTS.md")).contains("single source of truth"));
        assertTrue(Files.exists(project.resolve(".env")));
        assertTrue(Files.exists(project.resolve("Main.java")));
        assertTrue(Files.exists(project.resolve("install.sh")));
        assertTrue(Files.exists(project.resolve("install.ps1")));
        assertTrue(Files.readString(project.resolve("install.sh")).contains("mvn package"));
        assertTrue(Files.readString(project.resolve("install.ps1")).contains("mvn package"));
        assertTrue(Files.readString(project.resolve("README.md")).contains("javelin serve"));
        assertTrue(Files.exists(project.resolve("app/controllers/HomeController.java")));
        assertTrue(Files.exists(project.resolve("app/validation/AdultAgeRule.java")));
        assertTrue(Files.exists(project.resolve("app/views")));
        assertTrue(Files.exists(project.resolve("config/app.yaml")));
        assertTrue(Files.exists(project.resolve("config/view.yml")));
        assertTrue(Files.exists(project.resolve("config/native-image.txt")));
        assertTrue(Files.exists(project.resolve("otel-collector-config.yml")));
        assertTrue(Files.exists(project.resolve("routes/web.java")));
        assertTrue(Files.exists(project.resolve("database/migrations")));
        assertTrue(Files.exists(project.resolve("modules")));
        assertTrue(Files.readString(project.resolve(".gitignore")).contains(".env"));
        String nativeImage = Files.readString(project.resolve("config/native-image.txt"));
        assertTrue(nativeImage.contains("class: app.providers.AppServiceProvider"));
        assertTrue(nativeImage.contains("class: app.controllers.HomeController"));
        assertFalse(nativeImage.contains("InvoiceJob"), "stale class entry");
        // Pebble variables survive generation; only {{ project }}/{{ docsRef }}/etc. are baked in.
        assertTrue(Files.readString(project.resolve("resources/views/welcome.peb")).contains("{{ name }}"));
    }

    @Test
    void backendTemplateDocumentsBuildBeforeServe() throws Exception {
        Path root = Files.createTempDirectory("javelin-new-api");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"new", "billing", "--template", "api"});

        assertEquals(0, exit);
        String readme = Files.readString(root.resolve("billing/README.md"));
        assertTrue(readme.contains("javelin build"));
        assertTrue(output.toString().contains("javelin build"));
    }

    @Test
    void missingBuildOutputReportsBuildCommand() throws Exception {
        Path project = Files.createTempDirectory("javelin-no-target");
        Files.writeString(project.resolve("pom.xml"), """
                <project>
                    <artifactId>demo</artifactId>
                </project>
                """);

        CliException exception = assertThrows(CliException.class,
                () -> ProjectLauncher.run(new ProjectLauncher.Invocation(project, new String[]{"serve"})));

        assertTrue(exception.getMessage().contains("Build output not found"));
        assertTrue(exception.fix().contains("javelin build"));
    }

    @Test
    void createsDockerAndFrontendScaffoldForEveryNewProject() throws Exception {
        Path root = Files.createTempDirectory("javelin-new-frontend");
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"new", "crm-app"});

        assertEquals(0, exit);
        Path project = root.resolve("crm-app");

        String compose = Files.readString(project.resolve("docker-compose.yml"));
        assertTrue(compose.contains("services:"));
        assertTrue(compose.contains("postgres:16-alpine"));
        assertTrue(compose.contains("DATABASE_NAME: crm-app"));
        assertTrue(compose.contains("depends_on:"));
        assertTrue(compose.contains("valkey/valkey:8-alpine"));
        assertTrue(compose.contains("VALKEY_URL: redis://valkey:6379"));
        assertTrue(compose.contains("image: nats:2-alpine"));
        assertTrue(compose.contains("NATS_URL: nats://nats:4222"));
        assertTrue(compose.contains("\"-js\""));
        assertTrue(compose.contains("NATS_STREAM: JAVELIN"));
        assertFalse(compose.contains("NATS_JETSTREAM"));
        assertTrue(compose.contains("otel-collector:"));
        assertTrue(compose.contains("OTEL_EXPORTER_OTLP_ENDPOINT: http://otel-collector:4317"));
        assertTrue(Files.exists(project.resolve("otel-collector-config.yml")));
        assertTrue(compose.contains("profiles: [\"nginx\"]"));
        assertTrue(compose.contains("profiles: [\"caddy\"]"));
        assertTrue(compose.contains("./nginx.conf:/etc/nginx/conf.d/default.conf:ro"));
        assertTrue(Files.exists(project.resolve("nginx.conf")));
        assertTrue(Files.exists(project.resolve("Caddyfile")));

        String dockerfile = Files.readString(project.resolve("Dockerfile"));
        assertTrue(dockerfile.contains("FROM node:22-alpine AS assets"));
        assertTrue(dockerfile.contains("RUN sh build.sh assets"));
        assertTrue(dockerfile.contains("RUN sh build.sh java"));
        assertTrue(dockerfile.contains("COPY resources/views ./resources/views"));
        assertTrue(dockerfile.contains("COPY app/views ./app/views"));
        assertTrue(dockerfile.contains("maven:3.9-eclipse-temurin-25"));
        assertTrue(dockerfile.contains("eclipse-temurin:25-jre"));
        assertTrue(dockerfile.contains("crm-app-*.jar"));
        assertTrue(Files.exists(project.resolve(".dockerignore")));

        String packageJson = Files.readString(project.resolve("package.json"));
        assertTrue(packageJson.contains("\"tailwindcss\""));
        assertTrue(packageJson.contains("\"alpinejs\""));
        assertTrue(packageJson.contains("\"esbuild\""));
        assertTrue(packageJson.contains("\"dev\": \"node scripts/dev.mjs\""));
        assertTrue(packageJson.contains("\"dev:bun\": \"bun scripts/dev.mjs\""));

        String welcome = Files.readString(project.resolve("resources/views/welcome.peb"));
        String layout = Files.readString(project.resolve("resources/views/layouts/app.peb"));
        assertTrue(layout.contains("href=\"/css/app.css\""));
        assertTrue(layout.contains("src=\"/js/app.js\""));
        assertTrue(welcome.contains("x-data"));
        assertTrue(welcome.contains("docs/tutorials/secure-web-app.md"));
        assertFalse(welcome.contains("cdn.tailwindcss.com"));
        assertTrue(Files.readString(project.resolve("app/controllers/HomeController.java"))
                .contains("View.render(\"welcome\""));
        assertTrue(Files.readString(project.resolve("resources/views/welcome.peb"))
                .contains("{% extends \"layouts/app\" %}"));
        assertTrue(Files.readString(project.resolve("resources/views/layouts/app.peb"))
                .contains("{% block content %}"));
        assertTrue(Files.readString(project.resolve("resources/views/components/alert.peb"))
                .contains("{% macro alert(message) %}"));

        assertTrue(Files.readString(project.resolve("resources/assets/app.css")).contains("@import \"tailwindcss\";"));
        assertTrue(Files.readString(project.resolve("resources/assets/app.js")).contains("Alpine.start()"));
        assertTrue(Files.readString(project.resolve("scripts/dev.mjs")).contains("--watch"));

        String appYaml = Files.readString(project.resolve("config/app.yaml"));
        assertTrue(appYaml.contains("default: primary"));
        assertTrue(appYaml.contains("connections:"));
        assertTrue(appYaml.contains("host: ${DATABASE_HOST:localhost}"));
        assertTrue(appYaml.contains("database: ${DATABASE_NAME:crm-app}"));
        assertTrue(appYaml.contains("max_pool_size: 10"));
        assertTrue(appYaml.contains("slow_ms: 100"));
        assertTrue(appYaml.contains("static_cache_seconds: 3600"));
        assertTrue(appYaml.contains("static_after_routes: false"));
        assertTrue(Files.readString(project.resolve("config/native-image.txt"))
                .contains("class: app.providers.AppServiceProvider"));
        assertTrue(appYaml.contains("request_timeout_seconds: 30"));
        assertTrue(appYaml.contains("idle_timeout_seconds: 60"));
        assertTrue(appYaml.contains("172.16.0.0/12"));
        assertTrue(appYaml.contains("http-driver: netty"));
        assertTrue(appYaml.contains("driver: ${CACHE_DRIVER:memory}"));
        assertTrue(appYaml.contains("url: ${VALKEY_URL:}"));
        assertTrue(appYaml.contains("url: ${NATS_URL:nats://localhost:4222}"));
        assertFalse(appYaml.contains("jetstream:"));
        assertTrue(appYaml.contains("ValkeyCacheServiceProvider"));
        assertTrue(appYaml.contains("NatsQueueServiceProvider"));
        assertTrue(appYaml.contains("ExceptionHandlerServiceProvider"));
        assertTrue(appYaml.contains("JacksonJsonServiceProvider"));
        assertTrue(appYaml.contains("SessionServiceProvider"));
        assertTrue(appYaml.contains("cookie_name: javelin_session"));
        assertTrue(appYaml.contains("indent_output: false"));
        assertTrue(appYaml.contains("CorsServiceProvider"));
        assertTrue(appYaml.contains("SessionAuthServiceProvider"));
        assertTrue(appYaml.contains("JwtAuthServiceProvider"));
        assertTrue(appYaml.contains("ValidationServiceProvider"));
        assertTrue(appYaml.contains("SecretsServiceProvider"));
        assertTrue(appYaml.contains("bcrypt_cost: 12"));
        assertTrue(appYaml.contains("maximum_size: 10000"));
        assertTrue(appYaml.contains("disks:"));
        assertTrue(appYaml.contains("StorageServiceProvider"));
        assertTrue(appYaml.contains("CaffeineCacheServiceProvider"));
        assertTrue(appYaml.contains("driver: ${QUEUE_DRIVER:file}"));
        assertTrue(appYaml.contains("worker:"));
        assertTrue(appYaml.contains("backoff: exponential"));
        assertTrue(appYaml.contains("QueueServiceProvider"));
        assertTrue(appYaml.contains("SchedulerServiceProvider"));
        assertTrue(appYaml.contains("EventServiceProvider"));
        assertTrue(appYaml.contains("poll_interval_ms: 1000"));
        assertTrue(appYaml.contains("MailServiceProvider"));
        assertTrue(appYaml.contains("driver: test"));
        assertTrue(appYaml.replace("\r\n", "\n").contains("provider:\n  directory: modules"));
        assertTrue(appYaml.contains("ProviderRegistryServiceProvider"));
        assertTrue(appYaml.contains("metrics_path: /metrics"));
        assertTrue(appYaml.contains("ObservabilityServiceProvider"));
        assertTrue(Files.exists(project.resolve("resources/views/emails/welcome.peb")));
        assertEquals(1, appYaml.split("(?m)^storage:", -1).length - 1);
        assertTrue(appYaml.contains("request_logging: true"));
        assertTrue(appYaml.contains("correlation_id_header: X-Correlation-ID"));
        assertTrue(appYaml.contains("redact_keys:"));
        assertTrue(appYaml.contains("dromara:"));
        assertTrue(appYaml.contains("storage: WARN"));

        String generatedPom = Files.readString(project.resolve("pom.xml"));
        assertTrue(generatedPom.contains("javelin-bom"));
        assertFalse(generatedPom.contains("{{"));
        assertTrue(generatedPom.contains("maven-shade-plugin"));
        assertTrue(generatedPom.contains("javelin-http-netty"));
        assertTrue(generatedPom.contains("javelin-cache-valkey"));
        assertTrue(generatedPom.contains("javelin-queue-nats"));
        assertTrue(generatedPom.contains("javelin-exception"));
        assertTrue(generatedPom.contains("javelin-db-migration"));
        assertTrue(generatedPom.contains("javelin-json-jackson"));
        assertTrue(generatedPom.contains("javelin-validation"));
        assertTrue(generatedPom.contains("javelin-cache-caffeine"));
        assertTrue(generatedPom.contains("javelin-storage"));
        assertTrue(generatedPom.contains("META-INF/*.SF"));
        assertTrue(generatedPom.contains("javelin-queue"));
        assertTrue(generatedPom.contains("javelin-queue-file"));
        assertTrue(generatedPom.contains("javelin-scheduler"));
        assertTrue(generatedPom.contains("javelin-events"));
        assertTrue(generatedPom.contains("javelin-mail"));
        assertTrue(generatedPom.contains("javelin-provider-loader"));
        assertTrue(generatedPom.contains("javelin-observability"));
        assertTrue(generatedPom.contains("javelin-deployment"));
        assertTrue(generatedPom.contains("<include>errors/**</include>"));
        String logback = Files.readString(project.resolve("logback.xml"));
        String logbackProd = Files.readString(project.resolve("logback-prod.xml"));
        assertTrue(logback.contains("<charset>${stdout.encoding:-UTF-8}</charset>"));
        assertTrue(logback.contains("org.dromara.x.file.storage"));
        assertTrue(logbackProd.contains("org.dromara.x.file.storage"));
        assertTrue(logbackProd.contains("io.javelin.log.slf4j.JsonLogEncoder"));
        assertTrue(Files.exists(project.resolve("errors/500.html")));
        assertTrue(Files.readString(project.resolve("Dockerfile")).contains("COPY errors ./errors"));
        String buildScript = Files.readString(project.resolve("build.sh"));
        assertTrue(buildScript.contains("command -v bun"));
        assertTrue(buildScript.contains("mvn -B -q -DskipTests package"));
        assertTrue(Files.exists(project.resolve("build.ps1")));
        assertTrue(Files.readString(project.resolve("README.md")).contains("docker compose up --build"));
    }

    @Test
    void generatedAndDemoConfigsKeepDocumentedDefaults() throws Exception {
        Path root = Files.createTempDirectory("javelin-config-defaults");
        CommandContext context = new CommandContext(null, root,
                new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));

        assertEquals(0, new ConsoleKernel(context).run(new String[]{"new", "crm-app"}));

        String generated = Files.readString(root.resolve("crm-app/config/app.yaml"));
        Path demoConfig = Path.of("..", "..", "demo-app", "config", "app.yaml").toAbsolutePath().normalize();
        assertTrue(Files.exists(demoConfig), "demo-app config should be present in the repository");
        String demo = Files.readString(demoConfig);

        for (String expected : List.of(
                "driver: ${CACHE_DRIVER:memory}",
                "driver: ${QUEUE_DRIVER:file}",
                "url: ${NATS_URL:nats://localhost:4222}",
                "stream: ${NATS_STREAM:JAVELIN}",
                "uri: ${RABBITMQ_URI:amqp://guest:guest@localhost:5672/%2F}",
                "poll_interval_ms: 500",
                "lease_seconds: 60",
                "backoff: exponential",
                "health_path: /health",
                "ready_path: /ready",
                "metrics_path: /metrics",
                "driver: test",
                "directory: modules")) {
            assertTrue(generated.contains(expected), "generated config missing: " + expected);
        }
        for (String expected : List.of(
                "history: memory",
                "lock: memory",
                "health_path: /health",
                "ready_path: /ready",
                "metrics_path: /metrics",
                "driver: test",
                "directory: modules")) {
            assertTrue(demo.contains(expected), "demo config missing: " + expected);
        }
    }

    @Test
    void createsProjectSkeletonWithCustomValidationRule() throws Exception {
        Path root = Files.createTempDirectory("javelin-new-custom-rule");
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"new", "--validation-rule", "TeenAge", "crm-app"});

        assertEquals(0, exit);
        Path project = root.resolve("crm-app");
        Path rule = project.resolve("app/validation/TeenAgeRule.java");
        assertTrue(Files.exists(rule));
        assertTrue(Files.readString(rule).contains("class TeenAgeRule"));
        assertTrue(Files.readString(rule).contains("return \"teen-age\";"));
    }

    @Test
    void createsModulesInFlatLayoutWithoutSrcDirectory() throws Exception {
        Path root = Files.createTempDirectory("javelin-module");
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(new StringWriter(), true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:module", "Payment"});

        assertEquals(0, exit);
        Path moduleDir = root.resolve("modules/PaymentModule");
        Path provider = moduleDir.resolve("PaymentModule.java");
        assertTrue(Files.exists(provider));
        assertFalse(Files.exists(moduleDir.resolve("src")));
        String contents = Files.readString(provider);
        assertTrue(contents.contains("package modules.paymentmodule;"));
        assertTrue(contents.contains("class PaymentModule implements ServiceProvider"));
    }

    @Test
    void refusesToOverwriteGeneratedFiles() throws Exception {
        Path root = Files.createTempDirectory("javelin-overwrite");
        Files.createDirectories(root.resolve("app/controllers"));
        Files.writeString(root.resolve("app/controllers/UserController.java"), "existing");
        StringWriter output = new StringWriter();
        CommandContext context = new CommandContext(null, root, new ConsoleOutput(new PrintWriter(output, true), false));

        int exit = new ConsoleKernel(context).run(new String[]{"make:controller", "User"});

        assertEquals(1, exit);
        assertTrue(Files.readString(root.resolve("app/controllers/UserController.java")).contains("existing"));
        assertTrue(output.toString().contains("Refusing to overwrite"));
    }
}
