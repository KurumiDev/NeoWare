package dev.revenant.client.hud;

import dev.revenant.client.hud.element.FpsHudElement;
import dev.revenant.client.hud.element.KeybindHudElement;
import dev.revenant.client.hud.element.NotificationHudElement;
import dev.revenant.client.hud.element.PotionHudElement;
import dev.revenant.client.hud.element.WatermarkHudElement;
import dev.revenant.client.render.RenderService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class HudManager {
    private final List<HudElement> elements = new ArrayList<>();
    private final RenderService renderer;

    public HudManager(RenderService renderer) {
        this.renderer = renderer;
    }

    public void initialize() {
        register(new WatermarkHudElement());
        register(new KeybindHudElement());
        register(new PotionHudElement());
        register(new NotificationHudElement());
        register(new FpsHudElement());
    }

    public void register(HudElement element) {
        elements.add(element);
    }

    public List<HudElement> elements() {
        return Collections.unmodifiableList(elements);
    }

    public void render(DrawContext context, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        HudRenderContext hudContext = new HudRenderContext(
                context,
                client,
                renderer,
                tickDelta,
                client.getWindow().getScaledWidth(),
                client.getWindow().getScaledHeight()
        );

        for (HudElement element : elements) {
            if (element.visible()) {
                element.render(hudContext);
            }
        }
    }
}
