package snw.mods.transfer.everyone.abc;

import java.util.concurrent.CompletableFuture;

public interface IProxiedPlayer extends ICommandSender {
    IServer getConnectedServer();

    CompletableFuture<Boolean> connect(IServerInfo serverInfo);
}
