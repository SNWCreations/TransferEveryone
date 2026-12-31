package snw.mods.transfer.everyone.abc;

import java.util.Collection;

public interface IProxyServer {
    IServerInfo getServerInfo(String name);

    Collection<? extends IServerInfo> getRegisteredServers();

    Collection<? extends IProxiedPlayer> getPlayers();

    ILogger getLogger();

    String getImplementationName();
}
