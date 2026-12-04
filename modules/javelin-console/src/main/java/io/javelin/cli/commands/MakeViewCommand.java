package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.cli.generator.FileGenerator;
import io.javelin.cli.generator.Names;
import io.javelin.cli.generator.TemplateEngine;
import picocli.CommandLine;

import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

@CommandLine.Command(name = "make:view", description = "Create a Pebble view")
public final class MakeViewCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "View path, for example users/index")
    String view;
    @CommandLine.Option(names = "--force", description = "Overwrite an existing view")
    boolean overwrite;
    @CommandLine.Option(names = "--layout", description = "Parent layout", defaultValue = "layouts/app")
    String layout;

    public MakeViewCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        String path = view.replace('\\', '/').replaceFirst("^/+", "").replaceAll("\\.peb$", "");
        if (path.isBlank() || path.contains("..")) {
            throw new CliException("Invalid view path: " + view,
                    "Use a relative path such as users/index without '..' segments.");
        }
        Path views = context.workingDirectory().resolve("resources/views").normalize();
        Path target = views.resolve(path + ".peb").normalize();
        if (!target.startsWith(views)) {
            throw new CliException("View path escapes the views directory: " + view);
        }
        StringBuilder title = new StringBuilder();
        for (String segment : path.split("/")) {
            String word = Names.className(segment, "").replaceAll("([a-z])([A-Z])", "$1 $2");
            if (title.length() > 0) {
                title.append(' ');
            }
            title.append(word.substring(0, 1).toUpperCase(Locale.ROOT)).append(word.substring(1));
        }
        new FileGenerator(new TemplateEngine()).write(target, "view.stub",
                Map.of("title", title.toString(), "layout", layout), overwrite);
        context.output().success("View created: " + context.workingDirectory().relativize(target));
    }
}
