package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class AutoShield extends Module {
    public final NumberSetting range = new NumberSetting("Range", 5.5, 2.0, 10.0, 0.5);

    public AutoShield() {
        super("AutoShield", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(range);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null) return;
        boolean hasShieldMain = mc.player.getMainHandStack().isOf(Items.SHIELD);
        boolean hasShieldOff = mc.player.getOffHandStack().isOf(Items.SHIELD);
        if (!hasShieldMain && !hasShieldOff) return;

        PlayerEntity nearby = CombatUtils.getBestTarget(range.value, "Distance");
        if (nearby != null && !mc.player.isUsingItem()) {
            Hand hand = hasShieldOff ? Hand.OFF_HAND : Hand.MAIN_HAND;
            mc.interactionManager.interactItem(mc.player, hand);
        }
    }
}
