package dev.revenant.client.util;

public final class Easing {
    private Easing() {
    }

    public static float outCubic(float value) {
        float x = 1.0F - Math.clamp(value, 0.0F, 1.0F);
        return 1.0F - x * x * x;
    }

    public static float smooth(float value) {
        float x = Math.clamp(value, 0.0F, 1.0F);
        return x * x * (3.0F - 2.0F * x);
    }
}
