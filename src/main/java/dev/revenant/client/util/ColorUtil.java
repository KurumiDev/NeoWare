package dev.revenant.client.util;

public final class ColorUtil {
    private ColorUtil() {
    }

    public static int rgba(int red, int green, int blue, int alpha) {
        return (alpha & 255) << 24 | (red & 255) << 16 | (green & 255) << 8 | blue & 255;
    }

    public static int alpha(int color, int alpha) {
        return (alpha & 255) << 24 | color & 0x00FFFFFF;
    }

    public static int lerp(int from, int to, float progress) {
        float clamped = Math.clamp(progress, 0.0F, 1.0F);
        int a = Math.round(channel(from, 24) + (channel(to, 24) - channel(from, 24)) * clamped);
        int r = Math.round(channel(from, 16) + (channel(to, 16) - channel(from, 16)) * clamped);
        int g = Math.round(channel(from, 8) + (channel(to, 8) - channel(from, 8)) * clamped);
        int b = Math.round(channel(from, 0) + (channel(to, 0) - channel(from, 0)) * clamped);
        return rgba(r, g, b, a);
    }

    private static int channel(int color, int shift) {
        return color >> shift & 255;
    }
}
