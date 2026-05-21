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
        String text = context.client().getCurrentFps() + " FPS";
        int width = context.client().textRenderer.getWidth(text) + 29;
        int rightX = context.width() - width - 10;
        context.renderer().roundedRect(context.draw(), rightX, y, width, 20, 7, theme.surface());
        context.renderer().border(context.draw(), rightX, y, width, 20, theme.border());
        context.renderer().roundedRect(context.draw(), rightX + 9, y + 7, 6, 6, 3, theme.accent());
        context.renderer().text(context.draw(), text, rightX + 20, y + 6, theme.textSecondary());
    }
}
