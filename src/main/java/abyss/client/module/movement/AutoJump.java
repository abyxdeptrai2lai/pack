package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoJump extends Module {
    public AutoJump() {
        super("AutoJump", Category.MOVEMENT, GLFW.GLFW_KEY_J);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.currentScreen != null) return;
        boolean moving = mc.player.input.movementForward != 0 || mc.player.input.movementSideways != 0;
        if (moving && mc.player.isOnGround() && !mc.player.isSneaking() && !mc.player.isTouchingWater()) {
            mc.player.jump();
        }
    }
}
