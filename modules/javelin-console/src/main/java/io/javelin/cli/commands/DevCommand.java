package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import picocli.CommandLine;

@CommandLine.Command(name = "dev", description = "Print development mode guidance (no file watcher yet)")
public final class DevCommand extends AbstractCommand {
    public DevCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        context.output().info("Development mode: file watching is not implemented yet.");
        context.output().info("Rebuild with `javelin build` and restart `javelin serve` after changes.");
    }
}
