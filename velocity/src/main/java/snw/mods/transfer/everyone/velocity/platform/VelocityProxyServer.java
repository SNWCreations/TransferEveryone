package snw.mods.transfer.everyone.velocity.platform;

import com.google.common.collect.Collections2;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;
import snw.mods.transfer.everyone.abc.ILogger;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IProxyServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Collection;
import java.util.Objects;

public final class VelocityProxyServer implements IProxyServer {
    private final ProxyServer handle;
    private final Logger logger;

    public VelocityProxyServer(ProxyServer handle, Logger logger) {
        this.handle = handle;
        this.logger = logger;
    }

    @Override
    public IServerInfo getServerInfo(String name) {
        return handle.getServer(name).map(VelocityServer::new).orElse(null);
    }

    @Override
    public Collection<? extends IServerInfo> getRegisteredServers() {
        return handle.getAllServers().stream().map(VelocityServer::new).toList();
    }

    @Override
    public Collection<? extends IProxiedPlayer> getPlayers() {
        return Collections2.transform(handle.getAllPlayers(), VelocityProxiedPlayer::new);
    }

    @Override
    public ILogger getLogger() {
        return logger::info;
    }

    @Override
    public String getImplementationName() {
        return handle.getVersion().getName();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VelocityProxyServer that)) return false;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
