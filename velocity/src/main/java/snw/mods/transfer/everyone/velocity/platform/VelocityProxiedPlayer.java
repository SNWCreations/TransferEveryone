package snw.mods.transfer.everyone.velocity.platform;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class VelocityProxiedPlayer extends VelocityCommandSender implements IProxiedPlayer {
    private final Player handle;

    public VelocityProxiedPlayer(Player handle) {
        super(handle);
        this.handle = handle;
    }

    @Override
    public IServer getConnectedServer() {
        return handle.getCurrentServer().map(ServerConnection::getServer).map(VelocityServer::new).orElse(null);
    }

    @Override
    public CompletableFuture<Boolean> connect(IServerInfo serverInfo) {
        if (!handle.isActive()) {
            return CompletableFuture.completedFuture(false);
        }
        RegisteredServer target = ((VelocityServer) serverInfo).handle;
        return handle.createConnectionRequest(target).connectWithIndication();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VelocityProxiedPlayer that)) return false;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }

    @Override
    public String toString() {
        return "VelocityProxiedPlayer{" +
                "handle=" + handle +
                '}';
    }
}
