package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.cli.generator.FileGenerator;
import io.javelin.cli.generator.Names;
import io.javelin.cli.generator.ProjectTemplate;
import io.javelin.cli.generator.ProviderRegistration;
import io.javelin.cli.generator.TemplateEngine;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;

@CommandLine.Command(name = "new", description = "Create a new Javelin application")
public final class NewCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "Project directory name")
    String name;
    @CommandLine.Option(names = "--template", description = "Project template: web, api, minimal or saas",
            defaultValue = "web")
    String templateOption;
    @CommandLine.Option(names = "--force", description = "Allow writing into an existing empty directory")
    boolean force;
    @CommandLine.Option(names = "--validation-rule", description = "Starter validation rule class name",
            defaultValue = "AdultAgeRule")
    String validationRule;

    public NewCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        ProjectTemplate template = ProjectTemplate.parse(templateOption);
        Path root = context.workingDirectory().resolve(name).normalize();
        if (Files.exists(root) && !force) {
            throw new CliException("Project directory already exists: " + root,
                    "Choose another name or pass --force for an existing empty directory.");
        }
        FileGenerator files = new FileGenerator(new TemplateEngine());
        directories(files, root, template);
        String validationClass = Names.className(validationRule, "Rule");
        String version = VersionCommand.version().replace("Javelin CLI ", "");
        Map<String, String> values = Map.of(
                "project", name,
                "class", Names.className(name, ""),
                "javelinVersion", version,
                "docsRef", version.endsWith("-SNAPSHOT") ? "main" : "v" + version,
                "appKey", randomAppKey(),
                "validationRuleClass", validationClass,
                "validationRuleName", validationRuleName(validationClass)
        );
        common(files, root, values, template);
        if (template.includesFrontend()) {
            frontend(files, root, values);
        }
        if (template.isSaas()) {
            saas(files, root, values);
        }
        context.output().success("Project created: " + context.workingDirectory().relativize(root)
                + " (" + template.label() + " template)");
        if (template.includesFrontend()) {
            context.output().info("Next: cd " + name + " && npm install && npm run build");
        } else {
            context.output().info("Next: cd " + name + " && javelin build");
            context.output().info("Then: javelin serve");
        }
        context.output().info("Run 'javelin doctor' to verify the local environment.");
    }

    private void directories(FileGenerator files, Path root, ProjectTemplate template) {
        List<String> paths = new ArrayList<>(List.of(
                "app/controllers", "app/providers", "app/validation", "config", "routes",
                "storage/logs", "public", "database/migrations", "database/seeders", "tests", "modules"));
        if (template.includesFrontend()) {
            paths.addAll(List.of("app/views", "resources/views/layouts", "resources/views/components",
                    "resources/views/emails", "resources/assets", "scripts", "errors"));
        }
        paths.forEach(path -> files.directory(root.resolve(path)));
    }

    private void common(FileGenerator files, Path root, Map<String, String> values, ProjectTemplate template) {
        files.write(root.resolve("pom.xml"), "project-pom.stub", values, force);
        files.write(root.resolve("README.md"), template.readmeStub(), values, force);
        files.write(root.resolve("AGENTS.md"), "agents-md.stub", values, force);
        files.write(root.resolve(".gitignore"), "gitignore.stub", values, force);
        files.write(root.resolve(".env"), "env.stub", values, force);
        files.write(root.resolve("Main.java"), "main.stub", values, force);
        Path config = files.write(root.resolve("config/app.yaml"), "app-yaml.stub", values, force);
        files.write(root.resolve("config/native-image.txt"), "native-image-config.stub", values, force);
        files.write(root.resolve("logback.xml"), "logback-xml.stub", values, force);
        files.write(root.resolve("logback-prod.xml"), "logback-prod-xml.stub", values, force);
        files.write(root.resolve("install.ps1"), "install.ps1.stub", values, force);
        files.write(root.resolve("install.sh"), "install.sh.stub", values, force);
        files.write(root.resolve("app/controllers/HomeController.java"),
                template.controllerStub(), values, force);
        files.write(root.resolve("app/providers/AppServiceProvider.java"), "app-provider.stub", values, force);
        files.write(root.resolve("app/validation/" + values.get("validationRuleClass") + ".java"),
                "validation-rule.stub", values, force);
        files.write(root.resolve("routes/web.java"), template.routesStub(), values, force);
        if (template.includesFrontend()) {
            writeConfig(config, ProviderRegistration.update(readConfig(config),
                    "app.providers.AppServiceProvider", true));
        }
    }

    private void frontend(FileGenerator files, Path root, Map<String, String> values) {
        files.write(root.resolve("config/view.yml"), "view-yml.stub", values, force);
        files.write(root.resolve("errors/500.html"), "error-500-html.stub", values, force);
        files.write(root.resolve("build.sh"), "build-sh.stub", values, force);
        files.write(root.resolve("build.ps1"), "build-ps1.stub", values, force);
        files.write(root.resolve("docker-compose.yml"), "docker-compose.yml.stub", values, force);
        files.write(root.resolve("otel-collector-config.yml"), "otel-collector-config.stub", values, force);
        files.write(root.resolve("nginx.conf"), "nginx-conf.stub", values, force);
        files.write(root.resolve("Caddyfile"), "caddyfile.stub", values, force);
        files.write(root.resolve("Dockerfile"), "dockerfile.stub", values, force);
        files.write(root.resolve(".dockerignore"), "dockerignore.stub", values, force);
        files.write(root.resolve("package.json"), "package-json.stub", values, force);
        files.write(root.resolve("resources/views/welcome.peb"), "welcome-peb.stub", values, force);
        files.write(root.resolve("resources/views/layouts/app.peb"), "layout-peb.stub", values, force);
        files.write(root.resolve("resources/views/components/alert.peb"), "component-peb.stub", values, force);
        files.write(root.resolve("resources/views/emails/welcome.peb"), "mail-welcome-peb.stub", values, force);
        files.write(root.resolve("resources/assets/app.css"), "tailwind-css.stub", values, force);
        files.write(root.resolve("resources/assets/app.js"), "alpine-js.stub", values, force);
        files.write(root.resolve("scripts/dev.mjs"), "dev-assets-js.stub", values, force);
    }

    private void saas(FileGenerator files, Path root, Map<String, String> values) {
        files.write(root.resolve("app/providers/BillingProvider.java"), "billing-provider.stub", values, force);
        files.write(root.resolve("app/controllers/DashboardController.java"),
                "dashboard-controller.stub", values, force);
        files.write(root.resolve("resources/views/dashboard.peb"), "dashboard-peb.stub", values, force);
        Path config = root.resolve("config/app.yaml");
        writeConfig(config, ProviderRegistration.update(readConfig(config),
                "app.providers.BillingProvider", true));
    }

    private String readConfig(Path path) {
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new CliException("Unable to read generated config: " + path);
        }
    }

    private void writeConfig(Path path, String text) {
        try {
            Files.writeString(path, text, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new CliException("Unable to update generated config: " + path);
        }
    }

    private String validationRuleName(String validationClass) {
        String base = validationClass.endsWith("Rule")
                ? validationClass.substring(0, validationClass.length() - 4)
                : validationClass;
        return Names.snake(base).replace('_', '-');
    }

    private static String randomAppKey() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }
}
