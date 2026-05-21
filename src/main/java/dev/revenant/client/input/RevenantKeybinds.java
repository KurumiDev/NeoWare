package dev.revenant.client.input;

import dev.revenant.client.RevenantClient;
import dev.revenant.client.ui.clickgui.ClickGuiScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class RevenantKeybinds {
    private static KeyBinding clickGui;

    private RevenantKeybinds() {
    }

    public static void initialize(RevenantClient client) {
        clickGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.revenant.click_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Identifier.of(RevenantClient.MOD_ID, "client"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> {
            while (clickGui.wasPressed()) {
                minecraft.setScreen(new ClickGuiScreen(client));
            }
        });
    }
}
