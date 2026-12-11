package abyss.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;

public class PacketBypass {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static int packetCount = 0;
    private static long lastCheck = System.currentTimeMillis();

    public static boolean checkPacketFlow() {
        long now = System.currentTimeMillis();
        if (now - lastCheck > 1000L) {
            packetCount = 0;
            lastCheck = now;
        }
        packetCount++;
        return packetCount <= 180;
    }

    public static void sendPacket(Packet<?> packet) {
        if (mc.getNetworkHandler() != null && packet != null && checkPacketFlow()) {
            mc.getNetworkHandler().sendPacket(packet);
        }
    }
}
