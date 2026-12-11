package abyss.client.module.render;

import abyss.client.AbyssClient;
import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;

public class HUD extends Module {
    public HUD() {
        super("HUD", Category.RENDER, 0);
        setToggled(true);
    }

    public static void renderHud(DrawContext context) {
        if (mc.options.hudHidden || mc.player == null) return;

        String header = AbyssClient.NAME + " v" + AbyssClient.VERSION + " | " + mc.getCurrentFps() + " FPS";
        context.drawTextWithShadow(mc.textRenderer, header, 6, 6, 0x00FFDD);

        String coords = String.format("XYZ: %.1f, %.1f, %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
        int screenHeight = mc.getWindow().getScaledHeight();
        context.drawTextWithShadow(mc.textRenderer, coords, 6, screenHeight - 14, 0xDDDDDD);

        int y = 20;
        for (Module m : ModuleManager.modules) {
            if (m.isToggled()) {
                context.drawTextWithShadow(mc.textRenderer, m.getName(), 6, y, 0xFF33AA);
                y += 11;
            }
        }
    }
}
