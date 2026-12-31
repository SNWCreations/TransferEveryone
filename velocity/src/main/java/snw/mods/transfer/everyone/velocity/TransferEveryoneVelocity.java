package snw.mods.transfer.everyone.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.plugin.Plugin;
import org.slf4j.Logger;

@Plugin(
    id = "transfereveryone",
    name = "TransferEveryone",
    version = "1.0",
    description = "One command, move everyone to somewhere else.",
    url = "https://github.com/SNWCreations",
    authors = {"SNWCreations"}
)
public class TransferEveryoneVelocity {

    @Inject private Logger logger;

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
    }
}
