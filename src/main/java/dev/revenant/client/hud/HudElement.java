package dev.revenant.client.hud;

public interface HudElement {
    String id();

    String name();

    boolean visible();

    void setVisible(boolean visible);

    void render(HudRenderContext context);
}
