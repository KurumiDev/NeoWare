package dev.revenant.client.hud.element;

import dev.revenant.client.hud.AbstractHudElement;
import dev.revenant.client.hud.HudRenderContext;
import dev.revenant.client.ui.RevenantTheme;

public final class NotificationHudElement extends AbstractHudElement {
    public NotificationHudElement() {
        super("notifications", "Notifications", 0, 0);
    }

    @Override
    public void render(HudRenderContext context) {
        RevenantTheme theme = context.renderer().theme();
        String title = "Notifications";
        int pillWidth = context.renderer().textWidth(title) + 57;
        int pillX = (context.width() - pillWidth) / 2;
        int pillY = context.height() - 84;
        context.renderer().roundedRect(context.draw(), pillX, pillY, pillWidth, 23, 9, theme.surface());
        context.renderer().border(context.draw(), pillX, pillY, pillWidth, 23, theme.border());
        context.renderer().roundedRect(context.draw(), pillX + 11, pillY + 8, 7, 7, 4, theme.accent());
        context.renderer().text(context.draw(), title, pillX + 25, pillY + 8, theme.textPrimary());
        context.renderer().text(context.draw(), "Drag Me", pillX + pillWidth - 43, pillY + 8, theme.textSecondary());
    }
}
