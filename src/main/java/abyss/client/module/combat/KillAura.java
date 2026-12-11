package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;
import java.util.Random;

public class KillAura extends Module {
    public NumberSetting range = new NumberSetting("Range", 4.2, 3.0, 6.0, 0.1);
    public NumberSetting fov = new NumberSetting("FOV", 120.0, 10.0, 360.0, 5.0);
    public NumberSetting minDelay = new NumberSetting("MinDelay", 0.05, 0.0, 1.0, 0.01);
    public NumberSetting maxDelay = new NumberSetting("MaxDelay", 0.15, 0.0, 1.0, 0.01);
    private long lastAttack = 0;
    private final Random random = new Random();

    public KillAura() {
        super("KillAura", Category.COMBAT, GLFW.GLFW_KEY_K);
        settings.add(range);
        settings.add(fov);
        settings.add(minDelay);
        settings.add(maxDelay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null) return;
        Entity target = CombatUtils.getBestTarget(range.value);
        if (target != null) {
            double currentMin = Math.min(minDelay.value, maxDelay.value);
            double currentMax = Math.max(minDelay.value, maxDelay.value);
            long randomDelayMs = (long) ((currentMin + (currentMax - currentMin) * random.nextDouble()) * 1000L);

            if (System.currentTimeMillis() - lastAttack >= randomDelayMs) {
                if (mc.player.isOnGround() && !mc.player.isSneaking()) {
                    mc.player.jump();
                }
                mc.player.swingHand(Hand.MAIN_HAND);
                PacketBypass.sendPacket(PlayerInteractEntityC2SPacket.attack(target, mc.player.isSneaking()));
                lastAttack = System.currentTimeMillis();
            }
        }
    }
}
