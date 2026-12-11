package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class AutoTotem extends Module {
    public final NumberSetting delay = new NumberSetting("Delay", 0.05, 0.0, 1.0, 0.01);
    public final NumberSetting healthThreshold = new NumberSetting("Health", 14.0, 1.0, 20.0, 0.5);
    private long lastSwap = 0L;

    public AutoTotem() {
        super("AutoTotem", Category.COMBAT, GLFW.GLFW_KEY_T);
        settings.add(delay);
        settings.add(healthThreshold);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        boolean needTotem = mc.player.getOffHandStack().isEmpty() || mc.player.getHealth() <= healthThreshold.value;
        if (!needTotem || mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        long now = System.currentTimeMillis();
        if (now - lastSwap < (long) (delay.value * 1000L)) return;

        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                int containerSlot = i < 9 ? i + 36 : i;
                int syncId = mc.player.playerScreenHandler.syncId;
                mc.interactionManager.clickSlot(syncId, containerSlot, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, mc.player);
                if (!mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
                    mc.interactionManager.clickSlot(syncId, containerSlot, 0, SlotActionType.PICKUP, mc.player);
                }
                lastSwap = now;
                break;
            }
        }
    }
}
