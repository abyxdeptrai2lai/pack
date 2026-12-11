package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class AutoAnchor extends Module {
    public NumberSetting delay = new NumberSetting("Delay", 0.05, 0.0, 1.0, 0.01);
    private long lastAction = 0;

    public AutoAnchor() {
        super("AutoAnchor", Category.COMBAT, GLFW.GLFW_KEY_V);
        settings.add(delay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null) return;
        Entity target = CombatUtils.getBestTarget(5.0);
        if (target != null && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS) {
            long delayMs = (long) (delay.value * 1000L);
            if (System.currentTimeMillis() - lastAction >= delayMs) {
                BlockPos pos = target.getBlockPos().up(2);
                int oldSlot = mc.player.getInventory().selectedSlot;

                for (int i = 0; i < 9; i++) {
                    if (mc.player.getInventory().getStack(i).getItem() == Items.RESPAWN_ANCHOR) {
                        mc.player.getInventory().selectedSlot = i;
                        break;
                    }
                }
                PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(
                        Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(pos), Direction.UP, pos, false), 0));

                for (int i = 0; i < 9; i++) {
                    if (mc.player.getInventory().getStack(i).getItem() == Items.GLOWSTONE) {
                        mc.player.getInventory().selectedSlot = i;
                        break;
                    }
                }
                PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(
                        Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(pos), Direction.UP, pos, false), 0));

                mc.player.getInventory().selectedSlot = oldSlot;
                lastAction = System.currentTimeMillis();
            }
        }
    }
}
