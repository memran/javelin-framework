package io.javelin.cli;

import io.javelin.cli.output.ConsoleOutput;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class DeveloperWorkflowTest {
    @Test
    void scaffoldsApiMinimalAndSaasTemplates() throws Exception {
        Path root = Files.createTempDirectory("javelin-templates");
        ConsoleKernel kernel = kernel(root, new StringWriter());
        String pom = """
                <project><properties><javelin.version>0.1.0-SNAPSHOT</javelin.version></properties>
                <dependencies></dependencies></project>
                """;
        Files.writeString(root.resolve("pom.xml"), pom);

        assertEquals(0, kernel.run(new String[]{"new", "api-app", "--template=api"}));
        assertEquals(0, kernel.run(new String[]{"new", "small-app", "--template=minimal"}));
        assertEquals(0, kernel.run(new String[]{"new", "saas-app", "--template=saas"}));

        Path api = root.resolve("api-app");
        assertTrue(Files.exists(api.resolve("app/controllers/HomeController.java")));
        assertTrue(Files.readString(api.resolve("app/controllers/HomeController.java")).contains("Json.ok"));
        String cliVersion = io.javelin.cli.commands.VersionCommand.version().replace("Javelin CLI ", "");
        assertTrue(Files.readString(api.resolve("pom.xml"))
                .contains("<javelin.version>" + cliVersion + "</javelin.version>"));
        assertFalse(Files.exists(api.resolve("package.json")));
        assertFalse(Files.exists(api.resolve("Dockerfile")));
        assertTrue(Files.exists(api.resolve("routes/web.java")));

        Path minimal = root.resolve("small-app");
        assertTrue(Files.exists(minimal.resolve("config/app.yaml")));
        assertFalse(Files.exists(minimal.resolve("resources/views/welcome.peb")));

        Path saas = root.resolve("saas-app");
        assertTrue(Files.exists(saas.resolve("resources/views/dashboard.peb")));
        assertTrue(Files.exists(saas.resolve("app/providers/BillingProvider.java")));
        assertTrue(Files.readString(saas.resolve("config/app.yaml"))
                .contains("  - app.providers.BillingProvider"));
        assertTrue(Files.readString(saas.resolve("routes/web.java")).contains("/dashboard"));
    }

    @Test
    void generatesViewAndJob() throws Exception {
        Path root = Files.createTempDirectory("javelin-view-job");
        ConsoleKernel kernel = kernel(root, new StringWriter());

        assertEquals(0, kernel.run(new String[]{"make:view", "users/index"}));
        assertEquals(0, kernel.run(new String[]{"make:job", "SendEmail"}));

        String view = Files.readString(root.resolve("resources/views/users/index.peb"));
        assertTrue(view.contains("{% extends \"layouts/app\" %}"));
        assertTrue(view.contains("Users Index"));
        Path job = root.resolve("app/jobs/SendEmailJob.java");
        assertTrue(Files.readString(job).contains("SUBJECT = \"send_email\""));
    }

    @Test
    void managesModulesWithDuplicatePreventionAndRollback() throws Exception {
        Path root = Files.createTempDirectory("javelin-modules");
        String pom = """
                <project>
                    <properties><javelin.version>0.1.0-SNAPSHOT</javelin.version></properties>
                    <dependencies>
                        <dependency>
                            <groupId>io.github.memran.javelin</groupId>
                            <artifactId>javelin-starter</artifactId>
                            <version>${javelin.version}</version>
                        </dependency>
                    </dependencies>
                </project>
                """;
        Files.writeString(root.resolve("pom.xml"), pom);
        Files.createDirectories(root.resolve("config"));
        Files.writeString(root.resolve("config/app.yaml"), """
                providers:
                  - app.providers.AppServiceProvider
                """);

        ConsoleKernel kernel = kernel(root, new StringWriter());
        assertEquals(0, kernel.run(new String[]{"module:list"}));
        assertEquals(0, kernel.run(new String[]{"module:add", "mail", "--no-resolve"}));
        String afterAdd = Files.readString(root.resolve("pom.xml"));
        assertEquals(1, count(afterAdd, "<artifactId>javelin-mail</artifactId>"));
        assertTrue(Files.readString(root.resolve("config/app.yaml"))
                .contains("  - io.javelin.mail.MailServiceProvider"));

        assertEquals(0, kernel.run(new String[]{"module:add", "mail", "--no-resolve"}));
        assertEquals(1, count(Files.readString(root.resolve("pom.xml")),
                "<artifactId>javelin-mail</artifactId>"));

        assertEquals(0, kernel.run(new String[]{"module:update", "mail", "--version", "0.1.0-SNAPSHOT"}));
        assertEquals(0, kernel.run(new String[]{"module:remove", "mail"}));
        assertFalse(Files.readString(root.resolve("pom.xml")).contains("javelin-mail"));
        assertFalse(Files.readString(root.resolve("config/app.yaml")).contains("MailServiceProvider"));
    }

    @Test
    void logsPrintsTheRequestedTail() throws Exception {
        Path root = Files.createTempDirectory("javelin-logs");
        Files.createDirectories(root.resolve("storage/logs"));
        Files.writeString(root.resolve("storage/logs/app.log"),
                "first\nsecond\nthird\nfourth\n");
        StringWriter output = new StringWriter();

        assertEquals(0, kernel(root, output).run(new String[]{"logs", "--lines", "2"}));

        String text = output.toString();
        assertTrue(text.contains("third"));
        assertTrue(text.contains("fourth"));
        assertFalse(text.contains("second"));
    }

    @Test
    void reportsVersionFromThePackagedResource() {
        String version = io.javelin.cli.commands.VersionCommand.version();
        assertTrue(version.startsWith("Javelin CLI "));
        assertFalse(version.contains("${"));
    }

    @Test
    void parsesReleaseTagWithoutNetworkAccess() {
        assertEquals("v1.2.3", io.javelin.cli.commands.UpdateCommand.parseLatest(
                "{\"tag_name\": \"v1.2.3\", \"name\": \"Release\"}"));
        assertEquals("", io.javelin.cli.commands.UpdateCommand.parseLatest("{}"));
    }

    @Test
    void updateCommandUsesPinnedTagWithoutNetworkAccess() throws Exception {
        Path root = Files.createTempDirectory("javelin-update");
        StringWriter output = new StringWriter();
        assertEquals(0, kernel(root, output).run(new String[]{"update", "--tag", "v9.9.9"}));
        assertTrue(output.toString().contains("v9.9.9"));
    }

    @Test
    void dockerRejectsUnknownActionsWithoutRunningDocker() throws Exception {
        Path root = Files.createTempDirectory("javelin-docker");
        Files.writeString(root.resolve("docker-compose.yml"), "services: {}\n");
        assertEquals(1, kernel(root, new StringWriter()).run(new String[]{"docker", "restart"}));
    }

    private ConsoleKernel kernel(Path root, StringWriter output) {
        return new ConsoleKernel(new CommandContext(null, root,
                new ConsoleOutput(new PrintWriter(output, true), false)));
    }

    private int count(String text, String needle) {
        int total = 0;
        int index = text.indexOf(needle);
        while (index >= 0) {
            total++;
            index = text.indexOf(needle, index + needle.length());
        }
        return total;
    }
}
