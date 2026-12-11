package abyss.client.module.combat;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.util.CombatUtils;
import abyss.client.util.PacketBypass;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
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
    public final NumberSetting placeDelay = new NumberSetting("PlaceDelay", 0.05, 0.0, 1.0, 0.01);
    public final NumberSetting breakDelay = new NumberSetting("BreakDelay", 0.04, 0.0, 1.0, 0.01);
    public final NumberSetting placeRange = new NumberSetting("PlaceRange", 4.5, 1.0, 6.0, 0.1);
    public final NumberSetting breakRange = new NumberSetting("BreakRange", 4.5, 1.0, 6.0, 0.1);
    private long lastPlace = 0L;
    private long lastBreak = 0L;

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
        PlayerEntity target = CombatUtils.getBestTarget(placeRange.value, "Distance");
        if (target == null) return;

        long now = System.currentTimeMillis();
        boolean leftDown = mc.currentScreen == null &&
                GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;

        if (leftDown && now - lastPlace >= (long) (placeDelay.value * 1000L)) {
            BlockPos base = target.getBlockPos().down();
            if (mc.world.getBlockState(base).isOf(Blocks.OBSIDIAN) || mc.world.getBlockState(base).isOf(Blocks.BEDROCK)) {
                int crystalSlot = findHotbarItem(Items.END_CRYSTAL);
                if (crystalSlot != -1) {
                    int oldSlot = mc.player.getInventory().selectedSlot;
                    mc.player.getInventory().selectedSlot = crystalSlot;
                    BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(base).add(0, 0.5, 0), Direction.UP, base, false);
                    PacketBypass.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, hit, 0));
                    mc.player.swingHand(Hand.MAIN_HAND);
                    mc.player.getInventory().selectedSlot = oldSlot;
                    lastPlace = now;
                }
            }
        }

        if (now - lastBreak >= (long) (breakDelay.value * 1000L)) {
            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof EndCrystalEntity && mc.player.distanceTo(entity) <= breakRange.value) {
                    PacketBypass.sendPacket(PlayerInteractEntityC2SPacket.attack(entity, mc.player.isSneaking()));
                    mc.player.swingHand(Hand.MAIN_HAND);
                    lastBreak = now;
                    break;
                }
            }
        }
    }

    private int findHotbarItem(net.minecraft.item.Item item) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(item)) {
                return i;
            }
        }
        return -1;
    }
}
