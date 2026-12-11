package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.PacketBypass;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public class TriggerBot extends Module {
    public final NumberSetting range = new NumberSetting("Range", 3.8, 2.0, 6.0, 0.1);
    private long lastHit = 0L;

    public TriggerBot() {
        super("TriggerBot", Category.COMBAT, GLFW.GLFW_KEY_G);
        settings.add(range);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.interactionManager == null || mc.crosshairTarget == null) return;
        if (mc.crosshairTarget.getType() != HitResult.Type.ENTITY) return;

        Entity target = ((EntityHitResult) mc.crosshairTarget).getEntity();
        if (!(target instanceof PlayerEntity) || target == mc.player || !target.isAlive() || target.isSpectator()) return;
        if (mc.player.distanceTo(target) > range.value) return;

        long now = System.currentTimeMillis();
        if (mc.player.getAttackCooldownProgress(0.5f) >= 0.92f && now - lastHit >= 60L) {
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
            PacketBypass.checkPacketFlow();
            lastHit = now;
        }
    }
}
