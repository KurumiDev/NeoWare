package dev.revenant.client.hud.element;

import dev.revenant.client.hud.AbstractHudElement;
import dev.revenant.client.hud.HudRenderContext;
import dev.revenant.client.ui.RevenantTheme;

public final class FpsHudElement extends AbstractHudElement {
    public FpsHudElement() {
        super("fps", "FPS", 10, 38);
    }

    @Override
    public void render(HudRenderContext context) {
        RevenantTheme theme = context.renderer().theme();
        String text = context.client().getCurrentFps() + " fps";
        int width = context.client().textRenderer.getWidth(text) + 18;
        context.renderer().roundedRect(context.draw(), x, y, width, 20, 6, theme.surface());
        context.renderer().text(context.draw(), text, x + 9, y + 6, theme.textSecondary());
    }
}
