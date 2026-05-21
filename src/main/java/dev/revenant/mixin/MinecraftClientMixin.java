package dev.revenant.mixin;

import dev.revenant.client.ui.menu.RevenantMainMenuScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Unique
    private boolean revenant$replacingTitle;

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void revenant$replaceTitleScreen(Screen screen, CallbackInfo info) {
        if (screen instanceof TitleScreen && !(screen instanceof RevenantMainMenuScreen) && !revenant$replacingTitle) {
            revenant$replacingTitle = true;
            ((MinecraftClient) (Object) this).setScreen(new RevenantMainMenuScreen());
            revenant$replacingTitle = false;
            info.cancel();
        }
    }
}
