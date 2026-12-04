package io.javelin.cli.modules;

import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.cli.commands.VersionCommand;
import io.javelin.cli.modules.ModuleCatalog.ModuleInfo;
import io.javelin.cli.runtime.ProcessTasks;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Edits Maven dependencies and provider registration for a module, with rollback on failure. */
public final class ModuleManager {
    private static final Pattern VERSION = Pattern.compile("<javelin\\.version>([^<]+)</javelin\\.version>");
    private final CommandContext context;

    public ModuleManager(CommandContext context) {
        this.context = context;
    }

    public List<ModuleInfo> installed() {
        String pom = read(pom());
        Set<String> artifacts = new LinkedHashSet<>();
        Matcher matcher = Pattern.compile("<artifactId>([^<]+)</artifactId>").matcher(pom);
        while (matcher.find()) {
            artifacts.add(matcher.group(1).trim());
        }
        List<ModuleInfo> result = new ArrayList<>();
        for (ModuleInfo info : ModuleCatalog.officialModules().values()) {
            if (artifacts.contains(info.artifact())) {
                result.add(info);
            }
        }
        return result;
    }

    public void list() {
        Set<String> artifacts = new LinkedHashSet<>();
        Matcher matcher = Pattern.compile("<artifactId>([^<]+)</artifactId>").matcher(read(pom()));
        while (matcher.find()) {
            artifacts.add(matcher.group(1).trim());
        }
        context.output().line("Official modules (" + ModuleCatalog.officialModules().size() + "):");
        for (ModuleInfo info : ModuleCatalog.officialModules().values()) {
            String status = artifacts.contains(info.artifact()) ? "installed" : "available";
            context.output().line("  " + info.name() + " [" + status + "] " + info.description());
        }
        context.output().info("Install: javelin module:add <name|group:artifact[:version]>");
    }

    public void add(String token, String version, boolean resolve) {
        ModuleInfo info = ModuleCatalog.required(token);
        String artifactVersion = version == null || version.isBlank() ? projectVersion() : version;
        validateVersion(artifactVersion, info);
        String pom = read(pom());
        if (dependency(pom, info.artifact()) != null) {
            context.output().info("Module already installed: " + info.artifact());
            if (info.providerClass() != null) {
                registerProvider(info.providerClass());
            }
            return;
        }
        List<String> lines = new ArrayList<>(List.of(
                "        <dependency>",
                "            <groupId>" + info.group() + "</groupId>",
                "            <artifactId>" + info.artifact() + "</artifactId>"));
        if (!bomManaged(pom)) {
            lines.add("            <version>" + artifactVersion + "</version>");
        }
        lines.add("        </dependency>");
        String dependency = String.join(System.lineSeparator(), lines);
        mutate(pom.replace("</dependencies>", dependency + System.lineSeparator() + "    </dependencies>"),
                info.providerClass(), true);
        context.output().success("Module added: " + info.artifact() + ":" + artifactVersion);
        if (resolve) {
            resolveDependencies();
        }
        context.output().info("Next: javelin build");
    }

    public void remove(String token) {
        ModuleInfo info = ModuleCatalog.required(token);
        String pom = read(pom());
        String block = dependency(pom, info.artifact());
        if (block == null) {
            context.output().info("Module is not installed: " + info.artifact());
            return;
        }
        mutate(pom.replace(block, ""), info.providerClass(), false);
        context.output().success("Module removed: " + info.artifact());
    }

    public void update(String token, String version) {
        ModuleInfo info = ModuleCatalog.required(token);
        String target = version == null || version.isBlank() ? projectVersion() : version;
        validateVersion(target, info);
        String pom = read(pom());
        String block = dependency(pom, info.artifact());
        if (block == null) {
            throw new CliException("Module is not installed: " + info.artifact(),
                    "Run javelin module:add " + token + " first.");
        }
        String updated;
        if (block.contains("<version>")) {
            updated = block.replaceFirst("<version>[^<]+</version>",
                    Matcher.quoteReplacement("<version>" + target + "</version>"));
        } else {
            updated = block.replace("        </dependency>",
                    "            <version>" + target + "</version>" + System.lineSeparator()
                            + "        </dependency>");
        }
        mutate(pom.replace(block, updated), info.providerClass(), true);
        context.output().success("Module updated: " + info.artifact() + ":" + target);
    }

    private void mutate(String newPom, String providerClass, boolean enableProvider) {
        Path pomFile = pom();
        Path configFile = config();
        String oldPom = Files.exists(pomFile) ? read(pomFile) : null;
        String oldConfig = Files.exists(configFile) ? read(configFile) : null;
        try {
            write(pomFile, newPom);
            if (providerClass != null && Files.exists(configFile)) {
                write(configFile, providers(oldConfig, providerClass, enableProvider));
            }
        } catch (RuntimeException failure) {
            if (oldPom != null) {
                write(pomFile, oldPom);
            }
            if (oldConfig != null) {
                write(configFile, oldConfig);
            }
            throw failure;
        }
    }

    private void registerProvider(String providerClass) {
        Path configFile = config();
        if (Files.exists(configFile)) {
            write(configFile, providers(read(configFile), providerClass, true));
        }
    }

    private String providers(String yaml, String providerClass, boolean add) {
        try {
            return io.javelin.cli.generator.ProviderRegistration.update(yaml, providerClass, add);
        } catch (CliException exception) {
            throw new CliException(exception.getMessage(),
                    "Add 'providers:' to " + configFileName() + " before managing modules.");
        }
    }

    private void resolveDependencies() {
        String executable = Files.exists(root().resolve("mvnw")) ? "./mvnw" : "mvn";
        ProcessTasks.run(context, "Resolve dependencies",
                List.of(executable, "-B", "-q", "dependency:resolve"));
    }

    private void validateVersion(String candidate, ModuleInfo info) {
        if (!info.official() || candidate.endsWith("-SNAPSHOT")) {
            return;
        }
        String cli = VersionCommand.version().replace("Javelin CLI ", "");
        if (cli.endsWith("-SNAPSHOT")) {
            return;
        }
        String[] left = candidate.split("\\.");
        String[] right = cli.split("\\.");
        if (left.length > 1 && right.length > 1
                && !(left[0].equals(right[0]) && left[1].equals(right[1]))) {
            throw new CliException("Module " + info.artifact() + ":" + candidate
                    + " is incompatible with CLI " + cli,
                    "Use a " + right[0] + "." + right[1] + ".x release or pass an explicit version.");
        }
    }

    private String projectVersion() {
        Matcher matcher = VERSION.matcher(read(pom()));
        return matcher.find() ? matcher.group(1).trim() : cliVersion();
    }

    private String cliVersion() {
        return VersionCommand.version().replace("Javelin CLI ", "");
    }

    private boolean bomManaged(String pom) {
        return pom.contains("<artifactId>javelin-bom</artifactId>")
                && pom.contains("<scope>import</scope>");
    }

    private String dependency(String pom, String artifact) {
        Matcher matcher = Pattern.compile("(?s)        <dependency>.*?</dependency>").matcher(pom);
        while (matcher.find()) {
            if (matcher.group().contains("<artifactId>" + artifact + "</artifactId>")) {
                return matcher.group();
            }
        }
        return null;
    }

    private Path root() {
        return context.workingDirectory();
    }

    private Path pom() {
        return root().resolve("pom.xml");
    }

    private Path config() {
        return root().resolve("config/app.yaml");
    }

    private String configFileName() {
        return "config/app.yaml";
    }

    private String read(Path path) {
        if (!Files.isRegularFile(path)) {
            throw new CliException("Missing required file: " + path,
                    "Run javelin commands from the project root.");
        }
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new CliException("Unable to read " + path);
        }
    }

    private void write(Path path, String text) {
        try {
            Files.writeString(path, text, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new CliException("Unable to update " + path);
        }
    }
}
