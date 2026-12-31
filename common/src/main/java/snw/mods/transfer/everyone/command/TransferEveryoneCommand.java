package snw.mods.transfer.everyone.command;

import snw.mods.transfer.everyone.TransferEveryone;
import snw.mods.transfer.everyone.abc.*;

import java.util.List;
import java.util.stream.Collectors;

public class TransferEveryoneCommand {
    public static boolean execute(ICommandSender sender, String destServerName) {
        IProxyServer proxy = TransferEveryone.INSTANCE.getServer();
        IServerInfo serverInfo = proxy.getServerInfo(destServerName);
        ILogger logger = proxy.getLogger();
        if (serverInfo != null) {
            logger.info("User " + sender + " begins a everyone-scoped transfer to " + destServerName);
            for (IProxiedPlayer player : proxy.getPlayers()) {
                String connectedServerName = player.getConnectedServer().getInfo().getName();
                if (!serverInfo.getName().equals(connectedServerName)) {
                    player.connect(serverInfo);
                }
            }
            return true;
        } else {
            logger.info("User " + sender + " attempted to begin a everyone-scoped transfer to " + destServerName + " but the server does not exist");
            sender.sendLocalizedMessage("command.serverNotFound", destServerName);
            return false;
        }
    }

    public static List<String> tabComplete(ICommandSender sender, String argOrEmpty) {
        IProxyServer proxy = TransferEveryone.INSTANCE.getServer();
        String trimmed = argOrEmpty.trim();
        if (trimmed.isEmpty()) {
            return proxy.getRegisteredServers().stream().map(IServerInfo::getName).collect(Collectors.toList());
        }
        return proxy.getRegisteredServers().stream().map(IServerInfo::getName).filter(it -> it.startsWith(trimmed)).collect(Collectors.toList());
    }
}
