package dev.revenant.client.ui.clickgui;

import dev.revenant.client.RevenantClient;
import dev.revenant.client.hud.HudElement;
import dev.revenant.client.render.RenderService;
import dev.revenant.client.ui.RevenantTheme;
import dev.revenant.client.util.AnimationClock;
import dev.revenant.client.util.ColorUtil;
import dev.revenant.client.util.Easing;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {
    private static final List<String> CATEGORIES = List.of("Combat", "Movement", "Render", "Player", "World", "Client");

    private final RevenantClient revenant;
    private final AnimationClock animation = new AnimationClock();
    private int selectedCategory;

    public ClickGuiScreen(RevenantClient revenant) {
        super(Text.literal("Revenant Click GUI"));
        this.revenant = revenant;
    }

    @Override
    protected void init() {
        animation.restart();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        RenderService renderer = revenant.renderer();
        RevenantTheme theme = revenant.theme();
        float appear = Easing.outCubic(animation.progress(420));

        renderer.fill(context, 0, 0, width, height, ColorUtil.rgba(0, 0, 0, Math.round(138 * appear)));

        int guiWidth = Math.min(650, width - 36);
        int guiHeight = Math.min(420, height - 36);
        int x = (width - guiWidth) / 2;
        int y = (height - guiHeight) / 2 + Math.round((1.0F - appear) * 12.0F);
        int sidebarWidth = 142;

        renderer.roundedRect(context, x, y, guiWidth, guiHeight, 15, theme.surface());
        renderer.border(context, x, y, guiWidth, guiHeight, theme.border());
        renderer.fill(context, x + sidebarWidth, y, 1, guiHeight, theme.border());
        renderer.text(context, "Revenant", x + 18, y + 17, theme.textPrimary());
        renderer.text(context, "foundation", x + 18, y + 32, theme.textSecondary());

        int categoryY = y + 66;
        for (int i = 0; i < CATEGORIES.size(); i++) {
            int rowY = categoryY + i * 32;
            boolean selected = i == selectedCategory;
            boolean hovered = mouseX >= x + 12 && mouseX <= x + sidebarWidth - 12 && mouseY >= rowY && mouseY <= rowY + 25;
            int color = selected ? theme.accentSoft() : hovered ? theme.surfaceElevated() : 0;
            if (color != 0) {
                renderer.roundedRect(context, x + 12, rowY, sidebarWidth - 24, 25, 7, color);
            }
            renderer.text(context, CATEGORIES.get(i), x + 24, rowY + 8, selected ? theme.accent() : theme.textSecondary());
        }

        int contentX = x + sidebarWidth + 20;
        int contentY = y + 20;
        renderer.text(context, CATEGORIES.get(selectedCategory), contentX, contentY, theme.textPrimary());
        renderer.text(context, "Module registry is intentionally empty. UI infrastructure is ready.", contentX, contentY + 16, theme.textSecondary());

        drawModulePlaceholder(context, renderer, theme, contentX, contentY + 48, guiWidth - sidebarWidth - 40);
        drawHudPreview(context, renderer, theme, contentX, contentY + 164, guiWidth - sidebarWidth - 40);
    }

    private void drawModulePlaceholder(DrawContext context, RenderService renderer, RevenantTheme theme, int x, int y, int width) {
        renderer.roundedRect(context, x, y, width, 92, 12, theme.surfaceElevated());
        renderer.text(context, "Modules", x + 14, y + 13, theme.textPrimary());
        renderer.text(context, "No modules are registered yet — this layer is reserved for future features.", x + 14, y + 31, theme.textSecondary());
        renderer.roundedRect(context, x + 14, y + 58, 112, 20, 6, theme.accentSoft());
        renderer.text(context, "registry-ready", x + 23, y + 64, theme.accent());
    }

    private void drawHudPreview(DrawContext context, RenderService renderer, RevenantTheme theme, int x, int y, int width) {
        renderer.roundedRect(context, x, y, width, 138, 12, theme.surfaceElevated());
        renderer.text(context, "HUD elements", x + 14, y + 13, theme.textPrimary());
        renderer.text(context, "Registered elements are listed here for future drag/config support.", x + 14, y + 31, theme.textSecondary());

        int rowY = y + 58;
        for (HudElement element : revenant.hud().elements()) {
            renderer.roundedRect(context, x + 14, rowY, width - 28, 26, 7, theme.surface());
            renderer.text(context, element.name(), x + 25, rowY + 9, theme.textPrimary());
            renderer.text(context, element.visible() ? "visible" : "hidden", x + width - 77, rowY + 9, element.visible() ? theme.accent() : theme.textSecondary());
            rowY += 32;
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubleClick) {
        int guiWidth = Math.min(650, width - 36);
        int guiHeight = Math.min(420, height - 36);
        int x = (width - guiWidth) / 2;
        int y = (height - guiHeight) / 2;
        int categoryY = y + 66;

        if (click.button() == 0) {
            for (int i = 0; i < CATEGORIES.size(); i++) {
                int rowY = categoryY + i * 32;
                if (click.x() >= x + 12 && click.x() <= x + 130 && click.y() >= rowY && click.y() <= rowY + 25) {
                    selectedCategory = i;
                    return true;
                }
            }
        }

        return super.mouseClicked(click, doubleClick);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
