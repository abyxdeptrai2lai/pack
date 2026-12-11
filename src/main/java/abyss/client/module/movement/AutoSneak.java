package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoSneak extends Module {
    public AutoSneak() {
        super("AutoSneak", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.currentScreen != null) return;
        mc.options.sneakKey.setPressed(true);
    }

    @Override
    public void onDisable() {
        if (mc.options != null) {
            mc.options.sneakKey.setPressed(false);
        }
    }
}
