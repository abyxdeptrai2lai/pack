package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class Sprint extends Module {
    public Sprint() {
        super("Sprint", Category.MOVEMENT, GLFW.GLFW_KEY_M);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;
        boolean movingForward = mc.player.input.movementForward > 0.0f && !mc.player.horizontalCollision;
        if (movingForward && !mc.player.isSneaking() && mc.player.getHungerManager().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }
}
