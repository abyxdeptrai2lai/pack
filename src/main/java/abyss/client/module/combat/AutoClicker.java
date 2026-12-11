package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.ModeSetting;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AutoClicker extends Module {
    public final NumberSetting cps = new NumberSetting("CPS", 12.0, 1.0, 25.0, 1.0);
    public final ModeSetting button = new ModeSetting("Button", "Left", "Left", "Right");
    private long lastClick = 0L;

    public AutoClicker() {
        super("AutoClicker", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(cps);
        settings.add(button);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null || mc.currentScreen != null) return;
        long intervalMs = Math.max(25L, (long) (1000.0 / Math.max(1.0, cps.value)));
        long now = System.currentTimeMillis();
        if (now - lastClick < intervalMs) return;

        if ("Left".equals(button.getMode())) {
            if (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS) {
                mc.player.swingHand(Hand.MAIN_HAND);
                lastClick = now;
            }
        } else {
            if (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS) {
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                lastClick = now;
            }
        }
    }
}
