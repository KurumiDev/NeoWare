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
                ColorUtil.rgba(20, 23, 31, 230),
                ColorUtil.rgba(31, 35, 45, 238),
                ColorUtil.rgba(45, 50, 62, 245),
                ColorUtil.rgba(241, 244, 248, 255),
                ColorUtil.rgba(143, 151, 164, 255),
                ColorUtil.rgba(176, 145, 255, 255),
                ColorUtil.rgba(176, 145, 255, 46),
                ColorUtil.rgba(255, 255, 255, 22)
        );
    }
}
