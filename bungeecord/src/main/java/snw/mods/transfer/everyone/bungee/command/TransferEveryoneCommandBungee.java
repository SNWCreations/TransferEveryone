package snw.mods.transfer.everyone.bungee.command;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;
import snw.mods.transfer.everyone.bungee.platform.BungeeCommandSender;
import snw.mods.transfer.everyone.command.TransferEveryoneCommand;

public class TransferEveryoneCommandBungee extends Command implements TabExecutor {

    public TransferEveryoneCommandBungee() {
        super("transfereveryone", "transfereveryone.use");
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (args.length == 0) {
            return;
        }
        String serverName = args[0];
        TransferEveryoneCommand.execute(new BungeeCommandSender(sender), serverName);
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        return TransferEveryoneCommand.tabComplete(new BungeeCommandSender(sender), args.length == 0 ? "" : args[args.length - 1]);
    }
}
