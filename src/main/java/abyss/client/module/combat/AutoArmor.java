package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class AutoArmor extends Module {
    private long lastEquip = 0L;

    public AutoArmor() {
        super("AutoArmor", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        long now = System.currentTimeMillis();
        if (now - lastEquip < 120L) return;

        EquipmentSlot[] slots = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
        };

        for (EquipmentSlot slot : slots) {
            ItemStack current = mc.player.getEquippedStack(slot);
            if (!current.isEmpty()) continue;

            int bestInvSlot = -1;
            int bestProtection = -1;

            for (int i = 0; i < 36; i++) {
                ItemStack stack = mc.player.getInventory().getStack(i);
                if (stack.getItem() instanceof ArmorItem armor && armor.getSlotType() == slot) {
                    int prot = armor.getProtection();
                    if (prot > bestProtection) {
                        bestProtection = prot;
                        bestInvSlot = i;
                    }
                }
            }

            if (bestInvSlot != -1) {
                int containerSlot = bestInvSlot < 9 ? bestInvSlot + 36 : bestInvSlot;
                int syncId = mc.player.playerScreenHandler.syncId;
                mc.interactionManager.clickSlot(syncId, containerSlot, 0, SlotActionType.QUICK_MOVE, mc.player);
                lastEquip = now;
                break;
            }
        }
    }
}
