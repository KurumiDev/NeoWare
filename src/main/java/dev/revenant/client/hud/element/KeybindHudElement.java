package dev.revenant.client.hud.element;

import dev.revenant.client.hud.AbstractHudElement;
import dev.revenant.client.hud.HudRenderContext;
import dev.revenant.client.ui.RevenantTheme;

public final class KeybindHudElement extends AbstractHudElement {
    public KeybindHudElement() {
        super("keybinds", "Keybinds", 10, 58);
    }

    @Override
    public void render(HudRenderContext context) {
        RevenantTheme theme = context.renderer().theme();
        context.renderer().roundedRect(context.draw(), x, y, 148, 51, 8, theme.surface());
        context.renderer().border(context.draw(), x, y, 148, 51, theme.border());
        context.renderer().text(context.draw(), "Бинды", x + 10, y + 9, theme.textPrimary());
        context.renderer().text(context.draw(), "▦", x + 128, y + 9, theme.accent());
        context.renderer().accentLine(context.draw(), x + 11, y + 32, 12);
        context.renderer().text(context.draw(), "Пример Модуля", x + 21, y + 35, theme.textSecondary());
        context.renderer().roundedRect(context.draw(), x + 119, y + 30, 19, 14, 4, theme.surfaceElevated());
        context.renderer().text(context.draw(), "C", x + 126, y + 34, theme.textSecondary());
    }
}
