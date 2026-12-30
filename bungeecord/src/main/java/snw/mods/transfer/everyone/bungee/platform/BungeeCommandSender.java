package snw.mods.transfer.everyone.bungee.platform;

import net.md_5.bungee.api.CommandSender;
import snw.mods.transfer.everyone.abc.ICommandSender;

import java.util.Objects;

public class BungeeCommandSender implements ICommandSender {
    final CommandSender handle;

    public BungeeCommandSender(CommandSender handle) {
        this.handle = handle;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BungeeCommandSender)) return false;
        BungeeCommandSender that = (BungeeCommandSender) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
