package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.cli.runtime.ProcessTasks;
import picocli.CommandLine;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Delegates Docker operations to the docker CLI; never reimplements Compose. */
@CommandLine.Command(name = "docker", description = "Build and manage the Docker Compose stack")
public final class DockerCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "Action: build, up or down")
    String action;
    @CommandLine.Option(names = "--profile", description = "Compose profile (nginx or caddy)")
    String profile;
    @CommandLine.Unmatched
    List<String> extra = List.of();

    public DockerCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        Path compose = context.workingDirectory().resolve("docker-compose.yml");
        if (!Files.isRegularFile(compose)) {
            throw new CliException("No docker-compose.yml in " + context.workingDirectory(),
                    "Run javelin new first, or start from the project root.");
        }
        List<String> command = new java.util.ArrayList<>(List.of("docker", "compose"));
        if (profile != null && !profile.isBlank()) {
            command.add("--profile");
            command.add(profile);
        }
        switch (action == null ? "" : action.toLowerCase(java.util.Locale.ROOT)) {
            case "build" -> {
                command.add("build");
                ProcessTasks.run(context, "Docker build", command);
            }
            case "up" -> {
                command.add("up");
                command.add("-d");
                ProcessTasks.run(context, "Docker up", command);
            }
            case "down" -> {
                command.add("down");
                ProcessTasks.run(context, "Docker down", command);
            }
            default -> throw new CliException("Unknown docker action: " + action,
                    "Use javelin docker build, javelin docker up or javelin docker down.");
        }
        context.output().success("docker " + action + " completed");
    }
}
