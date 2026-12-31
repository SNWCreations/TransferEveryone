package snw.mods.transfer.everyone.bungee.platform;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import snw.mods.transfer.everyone.abc.IProxiedPlayer;
import snw.mods.transfer.everyone.abc.IServerInfo;
import snw.mods.transfer.everyone.util.MemoizedSupplier;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class BungeeProxiedPlayer extends BungeeCommandSender implements IProxiedPlayer {
    private final ProxiedPlayer handle;
    private final MemoizedSupplier<BungeeServer> serverSupplier;

    public BungeeProxiedPlayer(ProxiedPlayer handle) {
        super(handle);
        this.handle = handle;
        this.serverSupplier = MemoizedSupplier.of(() -> new BungeeServer(this.handle.getServer()));
    }

    @Override
    public BungeeServer getConnectedServer() {
        return serverSupplier.refreshAndGetIf(existing -> !existing.handle.equals(handle.getServer()));
    }

    @Override
    public CompletableFuture<Boolean> connect(IServerInfo serverInfo) {
        CompletableFuture<Boolean> future = new CompletableFuture<>();
        handle.connect(((BungeeServerInfo) serverInfo).handle, (result, error) -> {
            if (error != null) {
                future.completeExceptionally(error);
            } else {
                future.complete(result);
            }
        });
        return future;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BungeeProxiedPlayer)) return false;
        BungeeProxiedPlayer that = (BungeeProxiedPlayer) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }

    @Override
    public String toString() {
        return "BungeeProxiedPlayer{" +
                "handle=" + handle +
                '}';
    }
}
