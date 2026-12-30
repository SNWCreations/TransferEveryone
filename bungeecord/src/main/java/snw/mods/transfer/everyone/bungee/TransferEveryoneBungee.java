package snw.mods.transfer.everyone.bungee;

import net.md_5.bungee.api.plugin.Plugin;
import snw.mods.transfer.everyone.TransferEveryone;
import snw.mods.transfer.everyone.bungee.command.TransferEveryoneCommandBungee;
import snw.mods.transfer.everyone.bungee.platform.BungeeProxyServer;

public final class TransferEveryoneBungee extends Plugin {
    @Override
    public void onEnable() {
        TransferEveryone.INSTANCE.onEnable(BungeeProxyServer.INSTANCE);
        getProxy().getPluginManager().registerCommand(this, new TransferEveryoneCommandBungee());
    }

    @Override
    public void onDisable() {
        TransferEveryone.INSTANCE.onDisable();
    }
}
