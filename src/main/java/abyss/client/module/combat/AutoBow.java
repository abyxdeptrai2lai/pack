package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;

public class AutoBow extends Module {
    public final NumberSetting charge = new NumberSetting("Charge", 0.85, 0.2, 1.0, 0.05);

    public AutoBow() {
        super("AutoBow", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(charge);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        ItemStack active = mc.player.getActiveItem();
        if (active.isOf(Items.BOW)) {
            float pull = BowItem.getPullProgress(mc.player.getItemUseTime());
            if (pull >= charge.value) {
                mc.interactionManager.stopUsingItem(mc.player);
            }
        }
    }
}
