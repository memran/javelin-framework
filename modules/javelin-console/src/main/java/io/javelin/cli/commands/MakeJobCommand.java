package io.javelin.cli.commands;

import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import picocli.CommandLine;

import java.nio.file.Path;

@CommandLine.Command(name = "make:job", description = "Create a queued job definition")
public final class MakeJobCommand extends GenerateCommandSupport {
    @CommandLine.Parameters(index = "0", description = "Job name, for example SendEmail")
    String name;
    @CommandLine.Option(names = "--force", description = "Overwrite an existing job")
    boolean overwrite;

    public MakeJobCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        if (name == null || name.isBlank()) {
            throw new CliException("A job name is required.");
        }
        this.force = overwrite;
        Path path = generate(name, "Job", "app.jobs", context.workingDirectory().resolve("app"), "job.stub");
        context.output().success("Job created: " + context.workingDirectory().relativize(path));
        context.output().info("Register a handler for " + io.javelin.cli.generator.Names.snake(name)
                + " with JobHandlerRegistry during boot.");
    }
}
