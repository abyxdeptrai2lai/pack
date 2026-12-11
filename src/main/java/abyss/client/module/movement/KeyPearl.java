package abyss.client.module.movement;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.util.PacketBypass;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class KeyPearl extends Module {
    private boolean pressedLastFrame = false;

    public KeyPearl() {
        super("KeyPearl", Category.MOVEMENT, GLFW.GLFW_KEY_TAB);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        boolean isTabPressed = GLFW.glfwGetKey(mc.getWindow().getHandle(), GLFW.GLFW_KEY_TAB) == GLFW.GLFW_PRESS;

        if (isTabPressed && !pressedLastFrame) {
            if (mc.player.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL)) {
                pressedLastFrame = isTabPressed;
                return;
            }

            int pearlSlot = -1;
            for (int i = 0; i < 9; i++) {
                if (mc.player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) {
                    pearlSlot = i;
                    break;
                }
            }

            if (pearlSlot != -1) {
                int oldSlot = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = pearlSlot;
                PacketBypass.sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, mc.player.getYaw(), mc.player.getPitch()));
                mc.player.swingHand(Hand.MAIN_HAND);
                mc.player.getInventory().selectedSlot = oldSlot;
            }
        }
        pressedLastFrame = isTabPressed;
    }
}
