package dev.revenant.client.ui.clickgui;

import dev.revenant.client.RevenantClient;
import dev.revenant.client.render.Geometry;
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
    private static final List<CategoryColumn> COLUMNS = List.of(
            new CategoryColumn("Combat", "◆", List.of(
                    module("AutoSwap", false, "Quick inventory swap slot"),
                    module("AutoTotem", false, "Totem management placeholder"),
                    module("BowSpammer", false, "Combat module slot"),
                    module("HitBox", false, "Entity hitbox module slot"),
                    module("HitSound", true, "Audio feedback placeholder"),
                    module("MaceTarget", false, "Targeting module slot"),
                    module("NoFriendDamage", false, "Friend protection placeholder"),
                    module("ProjectileHelper", false, "Projectile helper slot"),
                    module("Velocity", false, "Knockback module slot")
            )),
            new CategoryColumn("Movement", "▣", List.of(
                    module("ElytraTarget", false, "Flight target helper slot"),
                    module("Fly", false, "Movement module slot"),
                    module("InventoryMove", true, "Input bridge placeholder"),
                    module("Jesus", false, "Liquid movement slot"),
                    module("LongJump", false, "Movement module slot"),
                    module("NoSlow", false, "Slowdown control slot"),
                    module("Speed", false, "Speed module slot"),
                    module("Spider", false, "Climb movement slot"),
                    module("WaterSpeed", false, "Water movement slot")
            )),
            new CategoryColumn("Render", "✣", List.of(
                    module("FreeLook", false, "Camera helper slot"),
                    module("FullBright", false, "Lighting module slot"),
                    module("GlassHands", false, "Hand render slot"),
                    module("Hud", true, "HUD element system entry"),
                    module("ItemPhysic", true, "Item rendering placeholder"),
                    module("NoRender", true, "Render filter slot"),
                    module("Particles", true, "Particle controls slot"),
                    module("TargetEsp", true, "ESP render layer slot"),
                    module("ViewModel", false, "Viewmodel slot")
            )),
            new CategoryColumn("Player", "●", List.of(
                    module("AntiPush", false, "Collision control slot"),
                    module("AutoPotion", false, "Potion helper placeholder"),
                    module("AutoRespawn", false, "Respawn helper slot"),
                    module("AutoTool", false, "Tool selection slot"),
                    module("ChestStealer", false, "Inventory automation slot"),
                    module("ItemScroller", true, "Inventory UX placeholder"),
                    module("NameProtect", false, "Privacy render slot"),
                    module("NoDelay", true, "Input delay slot"),
                    module("NoFallDamage", false, "Movement safety slot")
            )),
            new CategoryColumn("Util", "✜", List.of(
                    module("Auto Buy", false, "Utility module slot"),
                    module("AutoDuel", false, "Queue helper slot"),
                    module("AutoLeave", false, "Safety utility slot"),
                    module("AutoPilot", false, "Navigation placeholder"),
                    module("AutoTpAccept", false, "Teleport utility slot"),
                    module("ClickFriend", false, "Friend interaction slot"),
                    module("ClientSounds", true, "Sound feedback placeholder"),
                    module("ItemReplacer", true, "Inventory utility slot"),
                    module("UseTracker", true, "Use tracking placeholder")
            )),
            new CategoryColumn("PVE", "♙", List.of(
                    module("AutoPotionBrewer", false, "Potion automation slot"),
                    module("AutoWarden", false, "Warden utility placeholder"),
                    module("WardenHelper", true, "Отслеживает сундуки с таймерами в режиме Warden"),
                    module("Server Assist", false, "Server helper slot")
            ))
    );

    private final RevenantClient revenant;
    private final AnimationClock animation = new AnimationClock();
    private int selectedColumn = 5;
    private int selectedModule = 2;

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
        float appear = Easing.outCubic(animation.progress(360));

        renderer.fill(context, 0, 0, width, height, ColorUtil.rgba(0, 0, 0, Math.round(128 * appear)));
        drawTopStatus(context, renderer, theme);

        int gap = 8;
        int columnWidth = Math.min(114, Math.max(86, (width - 60 - gap * (COLUMNS.size() - 1)) / COLUMNS.size()));
        int totalWidth = columnWidth * COLUMNS.size() + gap * (COLUMNS.size() - 1);
        int columnHeight = Math.min(286, height - 142);
        int startX = (width - totalWidth) / 2;
        int startY = Math.max(76, (height - columnHeight) / 2 + 24 + Math.round((1.0F - appear) * 10.0F));

        HoveredModule hovered = null;
        for (int i = 0; i < COLUMNS.size(); i++) {
            HoveredModule current = drawColumn(context, renderer, theme, COLUMNS.get(i), i, startX + i * (columnWidth + gap), startY, columnWidth, columnHeight, mouseX, mouseY);
            if (current != null) {
                hovered = current;
            }
        }

        ModuleEntry focused = hovered == null ? selectedEntry() : hovered.entry();
        drawTooltip(context, renderer, theme, focused, startY - 52);
        drawSearch(context, renderer, theme, startY + columnHeight + 20);
    }

    private HoveredModule drawColumn(DrawContext context, RenderService renderer, RevenantTheme theme, CategoryColumn column, int columnIndex, int x, int y, int width, int height, int mouseX, int mouseY) {
        renderer.roundedRect(context, x + 1, y + 2, width, height, 9, ColorUtil.rgba(0, 0, 0, 56));
        renderer.roundedRect(context, x, y, width, height, 9, theme.surface());
        renderer.border(context, x, y, width, height, theme.border());
        renderer.text(context, column.title(), x + 10, y + 10, theme.textPrimary());
        renderer.text(context, column.icon(), x + width - 17, y + 10, theme.accent());
        renderer.fill(context, x, y + 31, width, 1, theme.border());

        HoveredModule hovered = null;
        int rowY = y + 37;
        int rowHeight = 20;
        for (int i = 0; i < column.modules().size() && rowY + rowHeight < y + height - 4; i++) {
            ModuleEntry module = column.modules().get(i);
            Geometry bounds = new Geometry(x + 5, rowY - 2, width - 10, rowHeight);
            boolean selected = columnIndex == selectedColumn && i == selectedModule;
            boolean over = bounds.contains(mouseX, mouseY);
            if (over || selected) {
                renderer.roundedRect(context, bounds.x(), bounds.y(), bounds.width(), bounds.height(), 5, over ? theme.surfaceHover() : ColorUtil.rgba(255, 255, 255, 12));
            }
            if (module.enabled()) {
                renderer.accentLine(context, x + 5, rowY + 1, 13);
            }
            renderer.text(context, module.name(), x + 12, rowY + 3, selected ? theme.textPrimary() : module.enabled() ? ColorUtil.rgba(214, 220, 226, 255) : theme.textSecondary());
            renderer.text(context, "···", x + width - 20, rowY + 3, ColorUtil.rgba(128, 135, 146, 190));
            if (over) {
                hovered = new HoveredModule(columnIndex, i, module);
            }
            rowY += rowHeight;
        }
        return hovered;
    }

    private void drawTopStatus(DrawContext context, RenderService renderer, RevenantTheme theme) {
        String name = RevenantClient.NAME;
        int pillWidth = renderer.textWidth(name) + 44;
        int x = (width - pillWidth) / 2;
        renderer.roundedRect(context, x, 12, pillWidth, 22, 10, ColorUtil.rgba(12, 14, 18, 210));
        renderer.border(context, x, 12, pillWidth, 22, theme.border());
        renderer.roundedRect(context, x + 10, 19, 8, 8, 4, theme.accent());
        renderer.text(context, name, x + 24, 19, theme.textPrimary());
        renderer.text(context, "22:12", x - 38, 19, ColorUtil.rgba(230, 232, 236, 230));
        renderer.text(context, "▂▅█", x + pillWidth + 12, 19, ColorUtil.rgba(230, 232, 236, 215));
    }

    private void drawTooltip(DrawContext context, RenderService renderer, RevenantTheme theme, ModuleEntry module, int y) {
        String title = module.name();
        String description = module.description();
        int boxWidth = Math.max(renderer.textWidth(title), renderer.textWidth(description)) + 30;
        int x = (width - boxWidth) / 2;
        renderer.roundedRect(context, x + 1, y + 2, boxWidth, 39, 8, ColorUtil.rgba(0, 0, 0, 58));
        renderer.roundedRect(context, x, y, boxWidth, 39, 8, ColorUtil.rgba(18, 20, 27, 226));
        renderer.border(context, x, y, boxWidth, 39, theme.border());
        renderer.centeredText(context, title, width / 2, y + 8, theme.textPrimary());
        renderer.centeredText(context, description, width / 2, y + 23, theme.textSecondary());
    }

    private void drawSearch(DrawContext context, RenderService renderer, RevenantTheme theme, int y) {
        int searchWidth = Math.min(170, width - 40);
        int x = (width - searchWidth) / 2;
        renderer.roundedRect(context, x, y, searchWidth, 24, 8, ColorUtil.rgba(18, 20, 27, 226));
        renderer.border(context, x, y, searchWidth, 24, theme.border());
        renderer.text(context, "⌕", x + 12, y + 8, theme.textSecondary());
        renderer.text(context, "Поиск...", x + 31, y + 8, theme.textSecondary());
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubleClick) {
        int gap = 8;
        int columnWidth = Math.min(114, Math.max(86, (width - 60 - gap * (COLUMNS.size() - 1)) / COLUMNS.size()));
        int totalWidth = columnWidth * COLUMNS.size() + gap * (COLUMNS.size() - 1);
        int columnHeight = Math.min(286, height - 142);
        int startX = (width - totalWidth) / 2;
        int startY = Math.max(76, (height - columnHeight) / 2 + 24);

        if (click.button() == 0) {
            for (int columnIndex = 0; columnIndex < COLUMNS.size(); columnIndex++) {
                int x = startX + columnIndex * (columnWidth + gap);
                int rowY = startY + 37;
                for (int moduleIndex = 0; moduleIndex < COLUMNS.get(columnIndex).modules().size(); moduleIndex++) {
                    Geometry bounds = new Geometry(x + 5, rowY - 2, columnWidth - 10, 20);
                    if (bounds.contains(click.x(), click.y())) {
                        selectedColumn = columnIndex;
                        selectedModule = moduleIndex;
                        return true;
                    }
                    rowY += 20;
                }
            }
        }

        return super.mouseClicked(click, doubleClick);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private ModuleEntry selectedEntry() {
        return COLUMNS.get(selectedColumn).modules().get(selectedModule);
    }

    private static ModuleEntry module(String name, boolean enabled, String description) {
        return new ModuleEntry(name, enabled, description);
    }

    private record CategoryColumn(String title, String icon, List<ModuleEntry> modules) {
    }

    private record ModuleEntry(String name, boolean enabled, String description) {
    }

    private record HoveredModule(int column, int index, ModuleEntry entry) {
    }
}
