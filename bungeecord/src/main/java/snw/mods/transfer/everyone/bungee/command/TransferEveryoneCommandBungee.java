package snw.mods.transfer.everyone.bungee.command;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;
import snw.mods.transfer.everyone.bungee.platform.BungeeCommandSender;
import snw.mods.transfer.everyone.command.TransferEveryoneCommand;

public class TransferEveryoneCommandBungee extends Command {

    public TransferEveryoneCommandBungee() {
        super("transfereveryone");
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        String serverName = args[0];
        TransferEveryoneCommand.execute(new BungeeCommandSender(sender), serverName);
    }
}
