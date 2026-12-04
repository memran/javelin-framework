package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

@CommandLine.Command(name = "logs", description = "Print recent application log lines")
public final class LogsCommand extends AbstractCommand {
    @CommandLine.Option(names = "--lines", description = "Number of lines to print", defaultValue = "50")
    int lines;
    @CommandLine.Option(names = "--path", description = "Log file (defaults to storage/logs/app.log)")
    String path;

    public LogsCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        if (lines < 0) {
            throw new CliException("--lines must not be negative.");
        }
        Path file = context.workingDirectory().resolve(path == null ? "storage/logs/app.log" : path).normalize();
        if (!Files.isRegularFile(file)) {
            throw new CliException("Log file not found: " + file,
                    "Start the app with javelin serve or pass --path to another log file.");
        }
        try {
            Deque<String> tail = new ArrayDeque<>();
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                tail.addLast(line);
                if (tail.size() > lines) {
                    tail.removeFirst();
                }
            }
            List<String> output = List.copyOf(tail);
            output.forEach(context.output()::line);
            if (output.isEmpty()) {
                context.output().info("Log file is empty: " + file);
            }
        } catch (IOException exception) {
            throw new CliException("Unable to read log file: " + file);
        }
    }
}
