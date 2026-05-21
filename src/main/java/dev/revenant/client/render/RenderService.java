package dev.revenant.client.render;

import dev.revenant.client.ui.RevenantTheme;
import dev.revenant.client.util.ColorUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public final class RenderService {
    private final RevenantTheme theme;

    public RenderService(RevenantTheme theme) {
        this.theme = theme;
    }

    public RevenantTheme theme() {
        return theme;
    }

    public void fill(DrawContext context, int x, int y, int width, int height, int color) {
        context.fill(x, y, x + width, y + height, color);
    }

    public void verticalGradient(DrawContext context, int x, int y, int width, int height, int top, int bottom) {
        for (int row = 0; row < height; row++) {
            float progress = height <= 1 ? 1.0F : row / (float) (height - 1);
            context.fill(x, y + row, x + width, y + row + 1, ColorUtil.lerp(top, bottom, progress));
        }
    }

    public void panel(DrawContext context, int x, int y, int width, int height) {
        roundedRect(context, x, y, width, height, 9, theme.surface());
        roundedBorder(context, x, y, width, height, 9, theme.border());
    }

    public void rect(DrawContext context, int x, int y, int width, int height, int color) {
        context.fill(x, y, x + width, y + height, color);
    }

    public void roundedRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        int r = Math.min(radius, Math.min(width, height) / 2);
        context.fill(x + r, y, x + width - r, y + height, color);
        context.fill(x, y + r, x + width, y + height - r, color);

        for (int i = 0; i < r; i++) {
            int inset = r - (int) Math.sqrt(r * r - (r - i) * (r - i));
            context.fill(x + inset, y + i, x + width - inset, y + i + 1, color);
            context.fill(x + inset, y + height - i - 1, x + width - inset, y + height - i, color);
        }
    }

    public void roundedBorder(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        border(context, x, y, width, height, color);
    }

    public void softPanel(DrawContext context, int x, int y, int width, int height, int radius) {
        roundedRect(context, x + 1, y + 2, width, height, radius, ColorUtil.rgba(0, 0, 0, 64));
        roundedRect(context, x, y, width, height, radius, theme.surface());
        border(context, x, y, width, height, theme.border());
    }

    public void accentLine(DrawContext context, int x, int y, int height) {
        roundedRect(context, x, y, 3, height, 2, theme.accent());
    }

    public void border(DrawContext context, int x, int y, int width, int height, int color) {
        context.fill(x, y, x + width, y + 1, color);
        context.fill(x, y + height - 1, x + width, y + height, color);
        context.fill(x, y, x + 1, y + height, color);
        context.fill(x + width - 1, y, x + width, y + height, color);
    }

    public void text(DrawContext context, String text, int x, int y, int color) {
        TextRenderer renderer = MinecraftClient.getInstance().textRenderer;
        context.drawTextWithShadow(renderer, Text.literal(text), x, y, color);
    }

    public void text(DrawContext context, Text text, int x, int y, int color) {
        TextRenderer renderer = MinecraftClient.getInstance().textRenderer;
        context.drawTextWithShadow(renderer, text, x, y, color);
    }

    public int textWidth(String text) {
        return MinecraftClient.getInstance().textRenderer.getWidth(text);
    }

    public void centeredText(DrawContext context, String text, int centerX, int y, int color) {
        TextRenderer renderer = MinecraftClient.getInstance().textRenderer;
        int x = centerX - renderer.getWidth(text) / 2;
        context.drawTextWithShadow(renderer, Text.literal(text), x, y, color);
    }
}
