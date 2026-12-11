package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.util.PacketBypass;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class Surround extends Module {
    public Surround() {
        super("Surround", Category.COMBAT, GLFW.GLFW_KEY_X);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null || !mc.player.isOnGround()) return;
        int obsSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.OBSIDIAN)) {
                obsSlot = i;
                break;
            }
        }
        if (obsSlot == -1) return;

        BlockPos center = mc.player.getBlockPos();
        BlockPos[] offsets = {
            center.north(), center.south(), center.east(), center.west()
        };

        int oldSlot = mc.player.getInventory().selectedSlot;
        boolean placed = false;
        for (BlockPos pos : offsets) {
            if (mc.world.getBlockState(pos).isReplaceable()) {
                if (!placed) {
                    mc.player.getInventory().selectedSlot = obsSlot;
                    placed = true;
                }
                BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(pos), Direction.UP, pos, false);
                PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, hit, 0));
            }
        }
        if (placed) {
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = oldSlot;
        }
    }
}
