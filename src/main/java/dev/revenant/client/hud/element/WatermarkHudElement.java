package dev.revenant.client.hud.element;

import dev.revenant.client.RevenantClient;
import dev.revenant.client.hud.AbstractHudElement;
import dev.revenant.client.hud.HudRenderContext;
import dev.revenant.client.ui.RevenantTheme;

public final class WatermarkHudElement extends AbstractHudElement {
    public WatermarkHudElement() {
        super("watermark", "Watermark", 10, 10);
    }

    @Override
    public void render(HudRenderContext context) {
        RevenantTheme theme = context.renderer().theme();
        int width = context.renderer().textWidth(RevenantClient.NAME) + 44;
        int centerX = (context.width() - width) / 2;
        context.renderer().roundedRect(context.draw(), centerX, y, width, 22, 10, theme.surface());
        context.renderer().border(context.draw(), centerX, y, width, 22, theme.border());
        context.renderer().roundedRect(context.draw(), centerX + 10, y + 7, 8, 8, 4, theme.accent());
        context.renderer().text(context.draw(), RevenantClient.NAME, centerX + 24, y + 7, theme.textPrimary());
    }
}
