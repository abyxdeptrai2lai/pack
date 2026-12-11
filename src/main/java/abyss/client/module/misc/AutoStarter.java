package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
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

public class AutoStarter extends Module {
    public final NumberSetting delay = new NumberSetting("Delay", 0.25, 0.05, 2.0, 0.05);
    private long lastStart = 0L;

    public AutoStarter() {
        super("AutoStarter", Category.MISC, GLFW.GLFW_KEY_U);
        settings.add(delay);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - lastStart < (long) (delay.value * 1000L)) return;

        int igniterSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.FLINT_AND_STEEL)
                    || mc.player.getInventory().getStack(i).isOf(Items.FIRE_CHARGE)) {
                igniterSlot = i;
                break;
            }
        }
        if (igniterSlot == -1) return;

        BlockPos origin = mc.player.getBlockPos();
        for (int x = -3; x <= 3; x++) {
            for (int y = -2; y <= 2; y++) {
                for (int z = -3; z <= 3; z++) {
                    BlockPos p = origin.add(x, y, z);
                    BlockPos above = p.up();
                    if (mc.world.getBlockState(above).isAir()
                            && (mc.world.getBlockState(p).isOf(Blocks.OBSIDIAN) || mc.world.getBlockState(p).isOf(Blocks.TNT))) {
                        int oldSlot = mc.player.getInventory().selectedSlot;
                        mc.player.getInventory().selectedSlot = igniterSlot;
                        BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(p).add(0, 0.5, 0), Direction.UP, p, false);
                        PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, hit, 0));
                        mc.player.swingHand(Hand.MAIN_HAND);
                        mc.player.getInventory().selectedSlot = oldSlot;
                        lastStart = now;
                        return;
                    }
                }
            }
        }
    }
}
