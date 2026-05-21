package dev.revenant.client.hud;

import dev.revenant.client.render.RenderService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public record HudRenderContext(
        DrawContext draw,
        MinecraftClient client,
        RenderService renderer,
        float tickDelta,
        int width,
        int height
) {
}
