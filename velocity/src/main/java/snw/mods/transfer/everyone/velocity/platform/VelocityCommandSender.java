package snw.mods.transfer.everyone.velocity.platform;

import com.velocitypowered.api.command.CommandSource;
import snw.mods.transfer.everyone.abc.ICommandSender;

import java.util.Objects;

public class VelocityCommandSender implements ICommandSender {
    final CommandSource handle;

    public VelocityCommandSender(CommandSource handle) {
        this.handle = handle;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof VelocityCommandSender that)) return false;
        return Objects.equals(handle, that.handle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(handle);
    }
}
