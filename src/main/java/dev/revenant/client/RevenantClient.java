package dev.revenant.client;

import dev.revenant.client.hud.HudManager;
import dev.revenant.client.input.RevenantKeybinds;
import dev.revenant.client.render.RenderService;
import dev.revenant.client.ui.RevenantTheme;
import net.fabricmc.api.ClientModInitializer;

public final class RevenantClient implements ClientModInitializer {
    public static final String MOD_ID = "revenant";
    public static final String NAME = "Revenant";

    private static RevenantClient instance;

    private final RevenantTheme theme = RevenantTheme.createDefault();
    private final RenderService renderer = new RenderService(theme);
    private final HudManager hudManager = new HudManager(renderer);

    public static RevenantClient getInstance() {
        return instance;
    }

    public RevenantTheme theme() {
        return theme;
    }

    public RenderService renderer() {
        return renderer;
    }

    public HudManager hud() {
        return hudManager;
    }

    @Override
    public void onInitializeClient() {
        instance = this;
        hudManager.initialize();
        RevenantKeybinds.initialize(this);
    }
}
