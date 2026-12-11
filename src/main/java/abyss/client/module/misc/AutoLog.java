package abyss.client.module.misc;

import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.ui.settings.NumberSetting;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AutoLog extends Module {
    public final NumberSetting health = new NumberSetting("Health", 6.0, 1.0, 18.0, 0.5);

    public AutoLog() {
        super("AutoLog", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
        settings.add(health);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.getNetworkHandler() == null) return;
        if (mc.player.isAlive() && mc.player.getHealth() <= health.value) {
            mc.getNetworkHandler().getConnection().disconnect(Text.literal("[AbyssClient] AutoLog triggered at low HP"));
            setToggled(false);
        }
    }
}
