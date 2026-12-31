package snw.mods.transfer.everyone.bungee.platform;

import com.google.common.collect.Collections2;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ServerInfo;
import snw.mods.transfer.everyone.abc.ILogger;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IProxyServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Collection;

public enum BungeeProxyServer implements IProxyServer {
    INSTANCE;

    @Override
    public BungeeServerInfo getServerInfo(String name) {
        ProxyServer serverHandle = ProxyServer.getInstance();
        ServerInfo handle = serverHandle.getServerInfo(name);
        return handle == null ? null : new BungeeServerInfo(handle);
    }

    @Override
    public Collection<? extends IServerInfo> getRegisteredServers() {
        ProxyServer serverHandle = ProxyServer.getInstance();
        return Collections2.transform(serverHandle.getServers().values(), BungeeServerInfo::new);
    }

    @Override
    public Collection<? extends IProxiedPlayer> getPlayers() {
        return Collections2.transform(ProxyServer.getInstance().getPlayers(), BungeeProxiedPlayer::new);
    }

    @Override
    public ILogger getLogger() {
        return ProxyServer.getInstance().getLogger()::info;
    }

    @Override
    public String getImplementationName() {
        return ProxyServer.getInstance().getName();
    }
}
