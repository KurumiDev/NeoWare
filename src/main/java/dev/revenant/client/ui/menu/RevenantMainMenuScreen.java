package dev.revenant.client.ui.menu;

import dev.revenant.client.RevenantClient;
import dev.revenant.client.render.Geometry;
import dev.revenant.client.render.RenderService;
import dev.revenant.client.ui.RevenantTheme;
import dev.revenant.client.util.AnimationClock;
import dev.revenant.client.util.ColorUtil;
import dev.revenant.client.util.Easing;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;

public final class RevenantMainMenuScreen extends Screen {
    private final AnimationClock intro = new AnimationClock();
    private final List<MenuEntry> entries = new ArrayList<>();

    public RevenantMainMenuScreen() {
        super(Text.literal(RevenantClient.NAME));
    }

    @Override
    protected void init() {
        intro.restart();
        entries.clear();
        entries.add(new MenuEntry("Singleplayer", "Continue your world", () -> client.setScreen(new SelectWorldScreen(this))));
        entries.add(new MenuEntry("Multiplayer", "Connect with friends", () -> client.setScreen(new MultiplayerScreen(this))));
        entries.add(new MenuEntry("Settings", "Tune the client", () -> client.setScreen(new OptionsScreen(this, client.options))));
        entries.add(new MenuEntry("Quit", "Close Minecraft", () -> client.scheduleStop()));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        RevenantClient revenant = RevenantClient.getInstance();
        RenderService renderer = revenant.renderer();
        RevenantTheme theme = revenant.theme();
        float appear = Easing.outCubic(intro.progress(520));

        renderer.verticalGradient(context, 0, 0, width, height, theme.backgroundDeep(), theme.background());
        drawAmbientGrid(context, renderer, theme, appear);

        int panelWidth = Math.min(360, width - 40);
        int panelHeight = 276;
        int panelX = (width - panelWidth) / 2;
        int panelY = (height - panelHeight) / 2 + Math.round((1.0F - appear) * 14.0F);

        renderer.roundedRect(context, panelX, panelY, panelWidth, panelHeight, 16, theme.surface());
        renderer.border(context, panelX, panelY, panelWidth, panelHeight, theme.border());
        renderer.roundedRect(context, panelX + 18, panelY + 18, 34, 34, 11, theme.accentSoft());
        renderer.centeredText(context, "R", panelX + 35, panelY + 31, theme.accent());
        renderer.text(context, "Revenant", panelX + 64, panelY + 21, theme.textPrimary());
        renderer.text(context, "minimal client foundation", panelX + 64, panelY + 36, theme.textSecondary());

        int buttonX = panelX + 18;
        int buttonY = panelY + 74;
        int buttonWidth = panelWidth - 36;
        for (int i = 0; i < entries.size(); i++) {
            MenuEntry entry = entries.get(i);
            int y = buttonY + i * 45;
            entry.bounds = new Geometry(buttonX, y, buttonWidth, 37);
            boolean hovered = entry.bounds.contains(mouseX, mouseY);
            int color = hovered ? theme.surfaceHover() : theme.surfaceElevated();
            renderer.roundedRect(context, buttonX, y, buttonWidth, 37, 9, color);
            if (hovered) {
                renderer.roundedRect(context, buttonX, y, 3, 37, 2, theme.accent());
            }
            renderer.text(context, entry.title, buttonX + 13, y + 7, theme.textPrimary());
            renderer.text(context, entry.subtitle, buttonX + 13, y + 20, theme.textSecondary());
        }

        renderer.text(context, "1.21.11 Fabric · architecture-first", panelX + 18, panelY + panelHeight - 24, ColorUtil.alpha(theme.textSecondary(), 185));
    }

    private void drawAmbientGrid(DrawContext context, RenderService renderer, RevenantTheme theme, float appear) {
        int lineColor = ColorUtil.alpha(theme.accent(), Math.round(10 * appear));
        for (int x = width / 2 % 42; x < width; x += 42) {
            renderer.fill(context, x, 0, 1, height, lineColor);
        }
        for (int y = height / 2 % 42; y < height; y += 42) {
            renderer.fill(context, 0, y, width, 1, lineColor);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubleClick) {
        if (click.button() == 0) {
            for (MenuEntry entry : entries) {
                if (entry.bounds != null && entry.bounds.contains(click.x(), click.y())) {
                    entry.action.run();
                    return true;
                }
            }
        }
        return super.mouseClicked(click, doubleClick);
    }

    private static final class MenuEntry {
        private final String title;
        private final String subtitle;
        private final Runnable action;
        private Geometry bounds;

        private MenuEntry(String title, String subtitle, Runnable action) {
            this.title = title;
            this.subtitle = subtitle;
            this.action = action;
        }
    }
}
