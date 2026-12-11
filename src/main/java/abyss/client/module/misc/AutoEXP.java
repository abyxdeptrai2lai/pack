package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AutoEXP extends Module {
    public final NumberSetting delay = new NumberSetting("Delay", 0.08, 0.02, 1.0, 0.02);
    private long lastThrow = 0L;

    public AutoEXP() {
        super("AutoEXP", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(delay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null || mc.currentScreen != null) return;
        long now = System.currentTimeMillis();
        if (now - lastThrow < (long) (delay.value * 1000L)) return;

        int expSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.EXPERIENCE_BOTTLE)) {
                expSlot = i;
                break;
            }
        }
        if (expSlot != -1) {
            int oldSlot = mc.player.getInventory().selectedSlot;
            mc.player.getInventory().selectedSlot = expSlot;
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = oldSlot;
            lastThrow = now;
        }
    }
}
