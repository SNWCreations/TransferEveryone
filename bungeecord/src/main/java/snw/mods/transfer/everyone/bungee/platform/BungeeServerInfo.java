package snw.mods.transfer.everyone.bungee.platform;

import net.md_5.bungee.api.config.ServerInfo;
import snw.mods.transfer.everyone.abc.IServerInfo;

import java.util.Objects;

public class BungeeServerInfo implements IServerInfo {
    final ServerInfo handle;

    public BungeeServerInfo(ServerInfo handle) {
        this.handle = handle;
    }

    @Override
    public String getName() {
        return handle.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BungeeServerInfo)) return false;
        BungeeServerInfo that = (BungeeServerInfo) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
