package snw.mods.transfer.everyone.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;
import snw.mods.transfer.everyone.TransferEveryone;
import snw.mods.transfer.everyone.velocity.command.TransferEveryoneCommandVelocity;
import snw.mods.transfer.everyone.velocity.platform.VelocityProxyServer;

@Plugin(
    id = "transfereveryone",
    name = "TransferEveryone",
    version = "1.0",
    description = "One command, move everyone to another downstream server.",
    url = "https://github.com/SNWCreations",
    authors = {"SNWCreations"}
)
public class TransferEveryoneVelocity {
    @Inject private ProxyServer server;
    @Inject private Logger logger;

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        TransferEveryone.INSTANCE.onEnable(new VelocityProxyServer(server, logger));
        CommandManager commands = server.getCommandManager();
        BrigadierCommand command = TransferEveryoneCommandVelocity.create();
        CommandMeta meta = commands.metaBuilder(command).plugin(this).build();
        commands.register(meta, command);
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        TransferEveryone.INSTANCE.onDisable();
    }
}
