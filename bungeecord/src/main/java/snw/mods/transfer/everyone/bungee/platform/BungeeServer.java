package snw.mods.transfer.everyone.bungee.platform;

import com.google.common.base.Suppliers;
import net.md_5.bungee.api.connection.Server;
import snw.mods.transfer.everyone.abc.IServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Objects;
import java.util.function.Supplier;

public class BungeeServer implements IServer {
    private final Server handle;
    private final Supplier<BungeeServerInfo> infoSupplier;

    public BungeeServer(Server handle) {
        this.handle = handle;
        this.infoSupplier = Suppliers.memoize(() -> new BungeeServerInfo(this.handle.getInfo()));
    }

    @Override
    public IServerInfo getInfo() {
        return infoSupplier.get();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BungeeServer)) return false;
        BungeeServer that = (BungeeServer) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
