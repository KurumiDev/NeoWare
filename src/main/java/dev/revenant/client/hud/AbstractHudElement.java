package dev.revenant.client.hud;

public abstract class AbstractHudElement implements HudElement {
    private final String id;
    private final String name;
    private boolean visible = true;
    protected int x;
    protected int y;

    protected AbstractHudElement(String id, String name, int x, int y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    @Override
    public String id() {
        return id;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public boolean visible() {
        return visible;
    }

    @Override
    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}
