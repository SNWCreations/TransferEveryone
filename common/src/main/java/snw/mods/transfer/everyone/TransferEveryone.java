package snw.mods.transfer.everyone;

import snw.mods.transfer.everyone.abc.IProxyServer;

import java.util.Objects;

public enum TransferEveryone {
    INSTANCE;
    private boolean running;
    private IProxyServer server;

    public IProxyServer getServer() {
        return Objects.requireNonNull(server, "Plugin not enabled on a server implementation");
    }

    public void onEnable(IProxyServer server) {
        if (running) {
            throw new IllegalStateException("Plugin is already running");
        }
        this.server = server;
        this.running = true;
        server.getLogger().info("Plugin is running on " + this.server.getImplementationName() + " platform");
    }

    public void onDisable() {
        if (!running) {
            throw new IllegalStateException("Plugin is not running");
        }
        this.server = null;
        this.running = false;
    }
}
