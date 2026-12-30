package snw.mods.transfer.everyone.command;

import snw.mods.transfer.everyone.TransferEveryone;
import snw.mods.transfer.everyone.abc.ICommandSender;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IProxyServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

public class TransferEveryoneCommand {
    public static void execute(ICommandSender sender, String destServerName) {
        IProxyServer proxy = TransferEveryone.INSTANCE.getServer();
        IServerInfo serverInfo = proxy.getServerInfo(destServerName);
        if (serverInfo != null) {
            for (IProxiedPlayer player : proxy.getPlayers()) {
                String connectedServerName = player.getConnectedServer().getInfo().getName();
                if (!serverInfo.getName().equals(connectedServerName)) {
                    player.connect(serverInfo);
                }
            }
        } else {
            // todo failure message
        }
    }
}
