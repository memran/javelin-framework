package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import io.javelin.cli.modules.ModuleManager;
import picocli.CommandLine;

@CommandLine.Command(name = "module:remove", description = "Remove a module dependency and its provider")
public final class ModuleRemoveCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "Module name or group:artifact")
    String module;

    public ModuleRemoveCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        new ModuleManager(context).remove(module);
    }
}
