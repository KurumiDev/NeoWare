package dev.revenant.client.util;

public final class AnimationClock {
    private long startNanos = System.nanoTime();

    public void restart() {
        startNanos = System.nanoTime();
    }

    public float progress(long durationMillis) {
        long elapsed = System.nanoTime() - startNanos;
        return Math.clamp(elapsed / (durationMillis * 1_000_000.0F), 0.0F, 1.0F);
    }
}
