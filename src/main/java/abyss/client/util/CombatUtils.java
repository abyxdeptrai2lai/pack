package abyss.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import java.util.Comparator;

public class CombatUtils {
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    public static Entity getBestTarget(double range) {
        if (mc.world == null || mc.player == null) return null;
        return mc.world.getEntities().stream()
                .filter(e -> e instanceof PlayerEntity && e != mc.player)
                .filter(e -> !e.isSpectator() && e.isAlive())
                .filter(e -> mc.player.distanceTo(e) <= range)
                .min(Comparator.comparingDouble(e -> mc.player.distanceTo(e)))
                .orElse(null);
    }
}
