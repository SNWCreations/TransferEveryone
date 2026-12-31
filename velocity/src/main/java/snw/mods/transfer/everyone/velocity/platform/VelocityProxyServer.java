package snw.mods.transfer.everyone.velocity.platform;

import com.google.common.collect.Collections2;
import com.velocitypowered.api.proxy.ProxyServer;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IProxyServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Collection;
import java.util.Objects;

public final class VelocityProxyServer implements IProxyServer {
    private final ProxyServer handle;

    public VelocityProxyServer(ProxyServer handle) {
        this.handle = handle;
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
    public boolean equals(Object o) {
        if (!(o instanceof VelocityProxyServer that)) return false;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
