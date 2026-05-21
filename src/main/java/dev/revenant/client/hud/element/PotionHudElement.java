package dev.revenant.client.hud.element;

import dev.revenant.client.hud.AbstractHudElement;
import dev.revenant.client.hud.HudRenderContext;
import dev.revenant.client.ui.RevenantTheme;

public final class PotionHudElement extends AbstractHudElement {
    public PotionHudElement() {
        super("potions", "Potions", 10, 122);
    }

    @Override
    public void render(HudRenderContext context) {
        RevenantTheme theme = context.renderer().theme();
        context.renderer().roundedRect(context.draw(), x, y, 156, 51, 8, theme.surface());
        context.renderer().border(context.draw(), x, y, 156, 51, theme.border());
        context.renderer().text(context.draw(), "Potions", x + 10, y + 9, theme.textPrimary());
        context.renderer().roundedRect(context.draw(), x + 133, y + 8, 15, 17, 5, theme.surfaceElevated());
        context.renderer().text(context.draw(), "♙", x + 138, y + 13, theme.accent());
        context.renderer().text(context.draw(), "◉", x + 13, y + 34, theme.accent());
        context.renderer().text(context.draw(), "Invisibility 2", x + 28, y + 34, theme.textSecondary());
        context.renderer().roundedRect(context.draw(), x + 115, y + 30, 31, 15, 5, theme.surfaceElevated());
        context.renderer().text(context.draw(), "4:04", x + 124, y + 35, theme.accent());
    }
}
