package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AutoFirework extends Module {
    public final NumberSetting delay = new NumberSetting("Delay", 1.2, 0.3, 5.0, 0.1);
    private long lastUse = 0L;

    public AutoFirework() {
        super("AutoFirework", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(delay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (!mc.player.isFallFlying()) return;

        long now = System.currentTimeMillis();
        if (now - lastUse < (long) (delay.value * 1000L)) return;

        int slot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.FIREWORK_ROCKET)) {
                slot = i;
                break;
            }
        }
        if (slot != -1) {
            int old = mc.player.getInventory().selectedSlot;
            mc.player.getInventory().selectedSlot = slot;
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = old;
            lastUse = now;
        }
    }
}
