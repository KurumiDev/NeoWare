package dev.revenant.client.ui;

import dev.revenant.client.util.ColorUtil;

public record RevenantTheme(
        int background,
        int backgroundDeep,
        int surface,
        int surfaceElevated,
        int surfaceHover,
        int textPrimary,
        int textSecondary,
        int accent,
        int accentSoft,
        int border
) {
    public static RevenantTheme createDefault() {
        return new RevenantTheme(
                ColorUtil.rgba(8, 10, 14, 255),
                ColorUtil.rgba(3, 4, 7, 255),
                ColorUtil.rgba(13, 15, 20, 226),
                ColorUtil.rgba(22, 24, 31, 238),
                ColorUtil.rgba(38, 41, 50, 242),
                ColorUtil.rgba(244, 246, 249, 255),
                ColorUtil.rgba(158, 164, 174, 255),
                ColorUtil.rgba(88, 232, 218, 255),
                ColorUtil.rgba(88, 232, 218, 42),
                ColorUtil.rgba(255, 255, 255, 24)
        );
    }
}
