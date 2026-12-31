package snw.mods.transfer.everyone.velocity.platform;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;
import snw.mods.transfer.everyone.abc.ICommandSender;
import snw.mods.transfer.everyone.util.Messages;

import java.util.Locale;
import java.util.Objects;

public class VelocityCommandSender implements ICommandSender {
    private final CommandSource handle;

    protected VelocityCommandSender(CommandSource handle) {
        this.handle = handle;
    }

    public static VelocityCommandSender of(CommandSource handle) {
        if (handle instanceof Player player) {
            return new VelocityProxiedPlayer(player);
        } else {
            return new VelocityCommandSender(handle);
        }
    }

    @Override
    public void sendLocalizedMessage(String key, Object... arguments) {
        Locale locale = handle instanceof Player player ? player.getEffectiveLocale() : null;
        handle.sendMessage(Component.text(Messages.format(locale, key, arguments)));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VelocityCommandSender that = (VelocityCommandSender) o;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }

    @Override
    public String toString() {
        return "VelocityCommandSender{" +
                "handle=" + handle +
                '}';
    }
}
