package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.ModeSetting;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import abyss.client.util.RotationUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;
import java.util.Random;

public class KillAura extends Module {
    public final NumberSetting range = new NumberSetting("Range", 4.2, 2.5, 6.0, 0.1);
    public final NumberSetting minDelay = new NumberSetting("MinDelay", 0.04, 0.0, 1.0, 0.01);
    public final NumberSetting maxDelay = new NumberSetting("MaxDelay", 0.12, 0.0, 1.0, 0.01);
    public final ModeSetting priority = new ModeSetting("Priority", "Distance", "Distance", "Health");
    public final ModeSetting rotateMode = new ModeSetting("Rotate", "Client", "Client", "None");
    private long lastAttack = 0L;
    private final Random random = new Random();

    public KillAura() {
        super("KillAura", Category.COMBAT, GLFW.GLFW_KEY_K);
        settings.add(range);
        settings.add(minDelay);
        settings.add(maxDelay);
        settings.add(priority);
        settings.add(rotateMode);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        PlayerEntity target = CombatUtils.getBestTarget(range.value, priority.getMode());
        if (target == null) return;

        if ("Client".equals(rotateMode.getMode())) {
            float[] rot = RotationUtils.getRotations(target);
            mc.player.setYaw(rot[0]);
            mc.player.setPitch(rot[1]);
        }

        double low = Math.min(minDelay.value, maxDelay.value);
        double high = Math.max(minDelay.value, maxDelay.value);
        long delayMs = (long) ((low + (high - low) * random.nextDouble()) * 1000L);
        boolean readyCooldown = mc.player.getAttackCooldownProgress(0.5f) >= 0.9f;

        if (readyCooldown && System.currentTimeMillis() - lastAttack >= delayMs) {
            if (mc.player.isOnGround() && !mc.player.isSneaking()) {
                mc.player.jump();
            }
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
            PacketBypass.checkPacketFlow();
            lastAttack = System.currentTimeMillis();
        }
    }
}
