package de.wesi.afk;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Client entry point. Tracks local play-session state only; it never generates input or network activity. */
public final class WesiAfkClient implements ClientModInitializer {
    public static final String MOD_ID = "wesi_afk_client";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private final SessionTracker sessionTracker = new SessionTracker();

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> sessionTracker.tick(client));
        LOGGER.info("WESI AFK CLIENT initialized. Session tracking is local and passive.");
    }

    public SessionTracker getSessionTracker() {
        return sessionTracker;
    }

    public static final class SessionTracker {
        private long sessionStartedAtMillis;
        private String currentServer = "Singleplayer";
        private boolean active;

        private void tick(Minecraft client) {
            boolean hasWorld = client.player != null && client.level != null;
            if (hasWorld && !active) {
                active = true;
                sessionStartedAtMillis = System.currentTimeMillis();
                currentServer = client.getCurrentServer() == null
                        ? "Singleplayer"
                        : client.getCurrentServer().ip;
                LOGGER.info("Local play session started: {}", currentServer);
            } else if (!hasWorld && active) {
                finish();
            }
        }

        private void finish() {
            long duration = getElapsedMillis();
            LOGGER.info("Local play session ended after {} ms", duration);
            active = false;
            sessionStartedAtMillis = 0L;
            currentServer = "Singleplayer";
        }

        public boolean isActive() { return active; }
        public String getCurrentServer() { return currentServer; }
        public long getElapsedMillis() {
            return active ? Math.max(0L, System.currentTimeMillis() - sessionStartedAtMillis) : 0L;
        }
    }
}
