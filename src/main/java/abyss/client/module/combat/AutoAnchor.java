package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class AutoAnchor extends Module {
    public final NumberSetting delay = new NumberSetting("Delay", 0.06, 0.0, 1.0, 0.01);
    private long lastAction = 0L;

    public AutoAnchor() {
        super("AutoAnchor", Category.COMBAT, GLFW.GLFW_KEY_V);
        settings.add(delay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null) return;
        PlayerEntity target = CombatUtils.getBestTarget(5.0, "Distance");
        if (target == null) return;

        boolean leftDown = mc.currentScreen == null &&
                GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        long now = System.currentTimeMillis();
        if (leftDown && now - lastAction >= (long) (delay.value * 1000L)) {
            int anchorSlot = findHotbarItem(Items.RESPAWN_ANCHOR);
            int glowSlot = findHotbarItem(Items.GLOWSTONE);
            if (anchorSlot != -1 && glowSlot != -1) {
                BlockPos pos = target.getBlockPos().up(2);
                int oldSlot = mc.player.getInventory().selectedSlot;
                BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(pos), Direction.UP, pos, false);

                mc.player.getInventory().selectedSlot = anchorSlot;
                PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, hit, 0));

                mc.player.getInventory().selectedSlot = glowSlot;
                PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, hit, 0));

                mc.player.getInventory().selectedSlot = oldSlot;
                lastAction = now;
            }
        }
    }

    private int findHotbarItem(Item item) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(item)) {
                return i;
            }
        }
        return -1;
    }
}
