package abyss.client.mixin;

import abyss.client.module.Module;
import abyss.client.module.ModuleManager;
import abyss.client.ui.ClickGUI;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.Keyboard.class)
public class KeyboardHandler {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void onKey(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (action == GLFW.GLFW_PRESS && mc.currentScreen == null) {
            if (key == GLFW.GLFW_KEY_P) {
                mc.setScreen(new ClickGUI());
            } else {
                for (Module m : ModuleManager.modules) {
                    if (m.getKey() == key) {
                        m.toggle();
                    }
                }
            }
        }
    }
}
