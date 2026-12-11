package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.lwjgl.glfw.GLFW;

public class AutoMine extends Module {
    public final NumberSetting range = new NumberSetting("Range", 4.5, 1.5, 6.0, 0.1);
    private BlockPos targetPos = null;

    public AutoMine() {
        super("AutoMine", Category.MISC, GLFW.GLFW_KEY_H);
        settings.add(range);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;

        if (mc.crosshairTarget != null && mc.crosshairTarget.getType() == HitResult.Type.BLOCK) {
            BlockHitResult hit = (BlockHitResult) mc.crosshairTarget;
            BlockPos pos = hit.getBlockPos();
            if (!mc.world.getBlockState(pos).isAir() && mc.player.getBlockPos().getSquaredDistance(pos) <= range.value * range.value) {
                targetPos = pos;
            }
        }

        if (targetPos == null || mc.world.getBlockState(targetPos).isAir()
                || mc.player.getBlockPos().getSquaredDistance(targetPos) > range.value * range.value) {
            targetPos = findNearestBreakable();
        }

        if (targetPos != null) {
            BlockState state = mc.world.getBlockState(targetPos);
            if (!state.isAir() && state.getHardness(mc.world, targetPos) >= 0) {
                selectBestTool(state);
                mc.interactionManager.updateBlockBreakingProgress(targetPos, Direction.UP);
                mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
            }
        }
    }

    private BlockPos findNearestBreakable() {
        BlockPos origin = mc.player.getBlockPos();
        int r = (int) Math.ceil(range.value);
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;

        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {
                    BlockPos p = origin.add(x, y, z);
                    BlockState s = mc.world.getBlockState(p);
                    if (!s.isAir() && s.getHardness(mc.world, p) >= 0) {
                        double d = origin.getSquaredDistance(p);
                        if (d < bestDist) {
                            bestDist = d;
                            best = p;
                        }
                    }
                }
            }
        }
        return best;
    }

    private void selectBestTool(BlockState state) {
        int bestSlot = -1;
        float bestSpeed = 1.0f;
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            float speed = stack.getMiningSpeedMultiplier(state);
            if (speed > bestSpeed) {
                bestSpeed = speed;
                bestSlot = i;
            }
        }
        if (bestSlot != -1) {
            mc.player.getInventory().selectedSlot = bestSlot;
        }
    }
}
