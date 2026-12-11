package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AutoEat extends Module {
    public final NumberSetting hungerThreshold = new NumberSetting("Hunger", 14.0, 2.0, 20.0, 1.0);
    private int previousSlot = -1;

    public AutoEat() {
        super("AutoEat", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(hungerThreshold);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;

        if (mc.player.getHungerManager().getFoodLevel() <= hungerThreshold.value) {
            int foodSlot = -1;
            for (int i = 0; i < 9; i++) {
                ItemStack stack = mc.player.getInventory().getStack(i);
                if (stack.contains(DataComponentTypes.FOOD)) {
                    foodSlot = i;
                    break;
                }
            }
            if (foodSlot != -1) {
                if (previousSlot == -1) {
                    previousSlot = mc.player.getInventory().selectedSlot;
                }
                mc.player.getInventory().selectedSlot = foodSlot;
                if (!mc.player.isUsingItem()) {
                    mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                }
                return;
            }
        }

        if (previousSlot != -1 && !mc.player.isUsingItem()) {
            mc.player.getInventory().selectedSlot = previousSlot;
            previousSlot = -1;
        }
    }
}
