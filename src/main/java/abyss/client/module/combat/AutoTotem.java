package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class AutoTotem extends Module {
    public NumberSetting delay = new NumberSetting("Delay", 0.05, 0.0, 1.0, 0.01);
    public NumberSetting healthThreshold = new NumberSetting("Health", 10.0, 1.0, 20.0, 1.0);
    private long lastSwap = 0;

    public AutoTotem() {
        super("AutoTotem", Category.COMBAT, GLFW.GLFW_KEY_T);
        settings.add(delay);
        settings.add(healthThreshold);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING) {
            long delayMs = (long) (delay.value * 1000L);
            if (System.currentTimeMillis() - lastSwap >= delayMs) {
                for (int i = 0; i < 45; i++) {
                    if (mc.player.getInventory().getStack(i).getItem() == Items.TOTEM_OF_UNDYING) {
                        int slot = i < 9 ? i + 36 : i;
                        mc.interactionManager.clickSlot(0, slot, 0, SlotActionType.PICKUP, mc.player);
                        mc.interactionManager.clickSlot(0, 45, 0, SlotActionType.PICKUP, mc.player);
                        mc.interactionManager.clickSlot(0, slot, 0, SlotActionType.PICKUP, mc.player);
                        lastSwap = System.currentTimeMillis();
                        break;
                    }
                }
            }
        }
    }
}
