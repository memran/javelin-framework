package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CommandContext;
import io.javelin.cli.modules.ModuleManager;
import picocli.CommandLine;

@CommandLine.Command(name = "module:add", description = "Add a module dependency and register its provider")
public final class ModuleAddCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", description = "Module name or group:artifact[:version]")
    String module;
    @CommandLine.Option(names = "--version", description = "Artifact version (defaults to javelin.version)")
    String version;
    @CommandLine.Option(names = "--no-resolve", description = "Skip Maven dependency resolution")
    boolean noResolve;

    public ModuleAddCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        new ModuleManager(context).add(module, version, !noResolve);
    }
}
