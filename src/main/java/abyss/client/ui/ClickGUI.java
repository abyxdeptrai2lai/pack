package abyss.client.ui;

import abyss.client.AbyssClient;
import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGUI extends Screen {
    private Category selectedCategory = Category.COMBAT;

    public ClickGUI() {
        super(Text.literal("Abyss Client ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(50, 50, 450, 300, 0xDD111111);
        context.drawCenteredTextWithShadow(textRenderer, AbyssClient.NAME + " CONTROL PANEL [ABYX]", 250, 60, 0xFF0055);

        int catX = 60;
        for (Category c : Category.values()) {
            int color = (c == selectedCategory) ? 0x00FFDD : 0xAAAAAA;
            context.drawText(textRenderer, c.name(), catX, 85, color, true);
            catX += 70;
        }

        int modY = 110;
        for (Module m : ModuleManager.modules) {
            if (m.getCategory() == selectedCategory) {
                int color = m.isToggled() ? 0x00FF00 : 0xFF3333;
                context.drawText(textRenderer, m.getName() + " [" + (m.isToggled() ? "ON" : "OFF") + "]", 60, modY, color, true);
                modY += 15;
            }
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= 60 && mouseX <= 420 && mouseY >= 110 && mouseY <= 280) {
            int index = (int) ((mouseY - 110) / 15);
            int current = 0;
            for (Module m : ModuleManager.modules) {
                if (m.getCategory() == selectedCategory) {
                    if (current == index) {
                        m.toggle();
                        break;
                    }
                    current++;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_P || keyCode == GLFW.GLFW_KEY_ESCAPE) {
            client.setScreen(null);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
