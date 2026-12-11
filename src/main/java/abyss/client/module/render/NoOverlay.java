package abyss.client.module.render;

import abyss.client.Category;
import abyss.client.module.Module;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;

public class NoOverlay extends Module {
    public NoOverlay() {
        super("NoOverlay", Category.RENDER, GLFW.GLFW_KEY_N);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;
        if (mc.player.hasStatusEffect(StatusEffects.NAUSEA)) {
            mc.player.removeStatusEffect(StatusEffects.NAUSEA);
        }
        if (mc.player.hasStatusEffect(StatusEffects.BLINDNESS)) {
            mc.player.removeStatusEffect(StatusEffects.BLINDNESS);
        }
    }
}
