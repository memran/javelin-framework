package io.javelin.cli;

import io.javelin.cli.output.ConsoleOutput;
import io.javelin.core.Application;
import io.javelin.core.Config;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Locks the exact CLI output quoted in docs/cli-reference.md so the
 * reference cannot drift from the implementation unnoticed.
 */
final class CliOutputTest {
    @Test
    void bareRunPrintsCommandList() throws Exception {
        Path root = Files.createTempDirectory("javelin-bare-output");
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
        int exit;
        try {
            exit = kernel(null, root, new StringWriter()).run(new String[]{});
        } finally {
            System.setOut(original);
        }
        assertEquals(0, exit);
        String text = captured.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Commands:"));
        assertTrue(text.contains("routes:list"));
        assertTrue(text.contains("make:controller"));
        assertTrue(text.contains("deploy:native-config"));
        assertTrue(text.contains("ai:explain"));
    }

    @Test
    void helpListsEveryCommand() throws Exception {
        Path root = Files.createTempDirectory("javelin-help-output");
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
        int exit;
        try {
            exit = kernel(null, root, new StringWriter()).run(new String[]{"--help"});
        } finally {
            System.setOut(original);
        }
        assertEquals(0, exit);
        String text = captured.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Commands:"));
        for (String command : List.of("new", "serve", "dev", "routes:list", "route:list",
                "make:controller", "make:service", "make:model", "make:module", "make:migration",
                "make:provider", "make:middleware", "make:view", "make:job",
                "migrate", "migrate:rollback", "seed", "test", "build", "native",
                "queue:work", "queue:status", "queue:failed", "queue:retry", "schedule:run",
                "cache:clear", "config:cache", "doctor", "logs", "docker",
                "deploy:validate", "deploy:service", "deploy:native-config", "bench",
                "version", "update", "provider:install", "provider:list",
                "module:list", "module:add", "module:remove", "module:update",
                "ai:install", "ai:chat", "ai:generate", "ai:explain")) {
            assertTrue(text.contains(command), "missing from --help: " + command);
        }
    }

    @Test
    void devStatesNoWatcher() throws Exception {
        Path root = Files.createTempDirectory("javelin-dev-output");
        StringWriter output = new StringWriter();
        assertEquals(0, kernel(null, root, output).run(new String[]{"dev"}));
        String text = output.toString();
        assertTrue(text.contains("Development mode: file watching is not implemented yet."));
        assertTrue(text.contains("Rebuild with `javelin build` and restart `javelin serve` after changes."));
    }

    @Test
    void routesListPrintsMethodPathNameHeader() throws Exception {
        Path root = Files.createTempDirectory("javelin-routes-output");
        StringWriter output = new StringWriter();
        Config config = emptyConfig();
        CommandContext context = new CommandContext(
                new Application(config, key -> Optional.empty()), root,
                new ConsoleOutput(new PrintWriter(output, true), false));
        assertEquals(0, new ConsoleKernel(context).run(new String[]{"routes:list"}));
        String header = output.toString().lines().findFirst().orElseThrow();
        assertTrue(header.contains("Method"));
        assertTrue(header.contains("Path"));
        assertTrue(header.contains("Name"));
    }

    @Test
    void queueStatusWithoutQueueReportsNotConfigured() throws Exception {
        Path root = Files.createTempDirectory("javelin-queue-output");
        StringWriter output = new StringWriter();
        assertEquals(0, kernel(null, root, output).run(new String[]{"queue:status"}));
        String text = output.toString();
        assertTrue(text.contains("Queue: not configured"));
        assertTrue(text.contains("Pending: 0"));
        assertTrue(text.contains("Failed: 0"));
    }

    @Test
    void doctorReportsPresenceOfWorkspaceFiles() throws Exception {
        Path root = Files.createTempDirectory("javelin-doctor-output");
        Files.writeString(root.resolve("pom.xml"), "<project></project>");
        Files.createDirectories(root.resolve("config"));
        Files.writeString(root.resolve("config/app.yaml"), "providers: []\n");
        Files.writeString(root.resolve(".env"), "APP_ENV=dev\n");
        Files.createDirectories(root.resolve("storage"));
        StringWriter output = new StringWriter();
        assertEquals(0, kernel(null, root, output).run(new String[]{"doctor"}));
        String text = output.toString();
        assertTrue(text.contains("Java: " + Runtime.version()));
        assertTrue(text.contains("OK   pom.xml"));
        assertTrue(text.contains("OK   config/app.yaml"));
        assertTrue(text.contains("OK   .env"));
        assertTrue(text.contains("OK   storage"));
    }

    @Test
    void logsWithoutFileFailsWithFix() throws Exception {
        Path root = Files.createTempDirectory("javelin-logs-missing");
        StringWriter output = new StringWriter();
        assertEquals(1, kernel(null, root, output).run(new String[]{"logs"}));
        String text = output.toString();
        assertTrue(text.contains("Log file not found"));
        assertTrue(text.contains("Fix: "));
        assertTrue(text.contains("--path"));
    }

    @Test
    void configCacheWritesMarkerFile() throws Exception {
        Path root = Files.createTempDirectory("javelin-config-cache");
        StringWriter output = new StringWriter();
        assertEquals(0, kernel(null, root, output).run(new String[]{"config:cache"}));
        assertTrue(Files.exists(root.resolve("storage/cache/config.cache")));
        assertTrue(Files.readString(root.resolve("storage/cache/config.cache")).contains("generated=true"));
        assertTrue(output.toString().contains("Config cached"));
    }

    private ConsoleKernel kernel(Application app, Path root, StringWriter output) {
        return new ConsoleKernel(new CommandContext(app, root,
                new ConsoleOutput(new PrintWriter(output, true), false)));
    }

    private static Config emptyConfig() {
        return new Config() {
            @Override public Optional<String> getString(String key) { return Optional.empty(); }
            @Override public Optional<Integer> getInt(String key) { return Optional.empty(); }
            @Override public Optional<Boolean> getBoolean(String key) { return Optional.empty(); }
            @Override public List<String> getStringList(String key) { return List.of(); }
        };
    }
}
