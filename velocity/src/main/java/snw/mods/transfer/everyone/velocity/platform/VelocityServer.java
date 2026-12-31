package snw.mods.transfer.everyone.velocity.platform;

import com.velocitypowered.api.proxy.server.RegisteredServer;
import snw.mods.transfer.everyone.abc.IServer;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Objects;

public class VelocityServer implements IServer, IServerInfo {
    final RegisteredServer handle;

    public VelocityServer(RegisteredServer handle) {
        this.handle = handle;
    }

    @Override
    public IServerInfo getInfo() {
        return this;
    }

    @Override
    public String getName() {
        return handle.getServerInfo().getName();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VelocityServer that)) return false;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
