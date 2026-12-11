package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoSwim extends Module {
    public AutoSwim() {
        super("AutoSwim", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.currentScreen != null) return;
        if (mc.player.isTouchingWater() || mc.player.isSubmergedInWater()) {
            mc.player.setSprinting(true);
            mc.options.jumpKey.setPressed(true);
        }
    }
}
