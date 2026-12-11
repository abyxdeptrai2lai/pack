package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class AutoCrystal extends Module {
    public NumberSetting placeDelay = new NumberSetting("PlaceDelay", 0.05, 0.0, 1.0, 0.01);
    public NumberSetting breakDelay = new NumberSetting("BreakDelay", 0.05, 0.0, 1.0, 0.01);
    public NumberSetting placeRange = new NumberSetting("PlaceRange", 4.5, 1.0, 6.0, 0.1);
    public NumberSetting breakRange = new NumberSetting("BreakRange", 4.5, 1.0, 6.0, 0.1);
    private long lastPlace = 0;
    private long lastBreak = 0;

    public AutoCrystal() {
        super("AutoCrystal", Category.COMBAT, GLFW.GLFW_KEY_C);
        settings.add(placeDelay);
        settings.add(breakDelay);
        settings.add(placeRange);
        settings.add(breakRange);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null) return;
        Entity target = CombatUtils.getBestTarget(placeRange.value);
        if (target != null) {
            boolean isHoldingLeft = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            if (isHoldingLeft) {
                BlockPos obsPos = target.getBlockPos().down();
                if (mc.world.getBlockState(obsPos).getBlock() == Blocks.OBSIDIAN || mc.world.getBlockState(obsPos).getBlock() == Blocks.BEDROCK) {
                    long placeMs = (long) (placeDelay.value * 1000L);
                    if (System.currentTimeMillis() - lastPlace >= placeMs) {
                        int oldSlot = mc.player.getInventory().selectedSlot;
                        for (int i = 0; i < 9; i++) {
                            if (mc.player.getInventory().getStack(i).getItem() == Items.END_CRYSTAL) {
                                mc.player.getInventory().selectedSlot = i;
                                break;
                            }
                        }
                        PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(
                                Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(obsPos), Direction.UP, obsPos, false), 0));
                        mc.player.getInventory().selectedSlot = oldSlot;
                        lastPlace = System.currentTimeMillis();
                    }
                }
            }

            long breakMs = (long) (breakDelay.value * 1000L);
            if (System.currentTimeMillis() - lastBreak >= breakMs) {
                for (Entity entity : mc.world.getEntities()) {
                    if (entity instanceof EndCrystalEntity && entity.distanceTo(mc.player) <= breakRange.value) {
                        PacketBypass.sendPacket(PlayerInteractEntityC2SPacket.attack(entity, mc.player.isSneaking()));
                        mc.player.swingHand(Hand.MAIN_HAND);
                        lastBreak = System.currentTimeMillis();
                        break;
                    }
                }
            }
        }
    }
}
