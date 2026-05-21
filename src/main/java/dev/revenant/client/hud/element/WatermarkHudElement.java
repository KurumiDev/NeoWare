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
        context.renderer().roundedRect(context.draw(), x, y, 91, 23, 7, theme.surface());
        context.renderer().border(context.draw(), x, y, 91, 23, theme.border());
        context.renderer().text(context.draw(), RevenantClient.NAME, x + 9, y + 7, theme.textPrimary());
        context.renderer().text(context.draw(), "alpha", x + 61, y + 7, theme.accent());
    }
}
