package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import io.javelin.cli.modules.ModuleManager;
import picocli.CommandLine;

@CommandLine.Command(name = "module:update", description = "Change an installed module's version")
public final class ModuleUpdateCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "Module name or group:artifact")
    String module;
    @CommandLine.Option(names = "--version", required = true, description = "Target artifact version")
    String version;

    public ModuleUpdateCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        new ModuleManager(context).update(module, version);
    }
}
