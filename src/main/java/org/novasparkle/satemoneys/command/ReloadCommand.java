package org.novasparkle.satemoneys.command;

import org.bukkit.command.CommandSender;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.annotations.Permissions;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import org.novasparkle.satemoneys.configuration.ConfigManager;

@SubCommand(appliedCommand = "satemoneys", commandIdentifiers = "reload")
@Permissions("#.reload")
public class ReloadCommand implements Invocation {
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        ConfigManager.reload();
        ConfigManager.sendMessage(commandSender, "reloaded");
    }
}
