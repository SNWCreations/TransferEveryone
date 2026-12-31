package snw.mods.transfer.everyone.bungee.platform;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import snw.mods.transfer.everyone.abc.ICommandSender;
import snw.mods.transfer.everyone.util.Messages;

import java.util.Locale;
import java.util.Objects;

public class BungeeCommandSender implements ICommandSender {
    private final CommandSender handle;

    protected BungeeCommandSender(CommandSender handle) {
        this.handle = handle;
    }

    public static BungeeCommandSender of(CommandSender handle) {
        if (handle instanceof ProxiedPlayer) {
            ProxiedPlayer player = (ProxiedPlayer) handle;
            return new BungeeProxiedPlayer(player);
        } else {
            return new BungeeCommandSender(handle);
        }
    }

    @Override
    public void sendLocalizedMessage(String key, Object... arguments) {
        Locale locale = handle instanceof ProxiedPlayer ? ((ProxiedPlayer) handle).getLocale() : null;
        handle.sendMessage(new TextComponent(Messages.format(locale, key, arguments)));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BungeeCommandSender that = (BungeeCommandSender) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }

    @Override
    public String toString() {
        return "BungeeCommandSender{" +
                "handle=" + handle +
                '}';
    }
}
