package abyss.client.module.render;

import abyss.client.AbyssClient;
import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;

public class HUD extends Module {
    public HUD() {
        super("HUD", Category.RENDER, 0);
        toggle();
    }

    public static void renderHud(DrawContext context) {
        if (mc.options.hudHidden) return;
        context.drawText(mc.textRenderer, AbyssClient.NAME + " v" + AbyssClient.VERSION + " | " + AbyssClient.OWNER, 4, 4, 0x00FFDD, true);

        int y = 16;
        for (Module m : ModuleManager.modules) {
            if (m.isToggled()) {
                context.drawText(mc.textRenderer, m.getName(), 4, y, 0xFF00AA, true);
                y += 10;
            }
        }
    }
}
