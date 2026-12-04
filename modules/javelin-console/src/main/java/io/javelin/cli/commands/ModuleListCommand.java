package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import io.javelin.cli.modules.ModuleManager;
import picocli.CommandLine;

@CommandLine.Command(name = "module:list", description = "List official modules and their install status")
public final class ModuleListCommand extends AbstractCommand {
    public ModuleListCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        new ModuleManager(context).list();
    }
}
