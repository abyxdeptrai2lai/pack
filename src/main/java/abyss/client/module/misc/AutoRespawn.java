package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import net.minecraft.client.gui.screen.DeathScreen;
import org.lwjgl.glfw.GLFW;

public class AutoRespawn extends Module {
    public AutoRespawn() {
        super("AutoRespawn", Category.MISC, GLFW.GLFW_KEY_R);
    }

    @Override
    public void onUpdate() {
        if (mc.player != null && mc.currentScreen instanceof DeathScreen) {
            mc.player.requestRespawn();
            mc.setScreen(null);
        }
    }
}
