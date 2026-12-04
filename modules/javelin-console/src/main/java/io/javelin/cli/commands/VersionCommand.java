package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import picocli.CommandLine;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@CommandLine.Command(name = "version", description = "Show CLI version")
public final class VersionCommand extends AbstractCommand {
    public VersionCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        context.output().line(version());
    }

    public static String version() {
        String value = resourceVersion();
        if (value == null) {
            Package pkg = VersionCommand.class.getPackage();
            value = pkg == null ? null : pkg.getImplementationVersion();
        }
        if (value == null || value.isBlank()) {
            value = "0.1.0-SNAPSHOT";
        }
        return "Javelin CLI " + value.trim();
    }

    private static String resourceVersion() {
        try (InputStream stream = VersionCommand.class.getResourceAsStream("/io/javelin/cli/version.properties")) {
            if (stream == null) {
                return null;
            }
            Properties properties = new Properties();
            properties.load(stream);
            String value = properties.getProperty("version");
            return value == null || value.isBlank() || value.contains("${") ? null : value.trim();
        } catch (IOException exception) {
            return null;
        }
    }

    public static final class Provider implements CommandLine.IVersionProvider {
        @Override
        public String[] getVersion() {
            return new String[]{version()};
        }
    }
}
