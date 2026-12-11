package abyss.client.ui;

import abyss.client.AbyssClient;
import abyss.client.Category;
import abyss.client.module.Module;
import abyss.client.module.ModuleManager;
import abyss.client.ui.settings.ModeSetting;
import abyss.client.ui.settings.NumberSetting;
import abyss.client.ui.settings.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGUI extends Screen {
    private Category selectedCategory = Category.COMBAT;
    private Module selectedModule = null;

    public ClickGUI() {
        super(Text.literal("Abyss Client ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(40, 40, 470, 310, 0xE0101218);
        context.drawCenteredTextWithShadow(textRenderer, AbyssClient.NAME + " v" + AbyssClient.VERSION + " [" + AbyssClient.OWNER + "]", 255, 50, 0x00FFDD);

        int catX = 55;
        for (Category c : Category.values()) {
            boolean active = (c == selectedCategory);
            context.fill(catX - 4, 70, catX + 66, 86, active ? 0xFF283548 : 0xFF1A1E28);
            context.drawTextWithShadow(textRenderer, c.name(), catX, 74, active ? 0x00FFDD : 0xAAAAAA);
            catX += 76;
        }

        int modY = 100;
        for (Module m : ModuleManager.modules) {
            if (m.getCategory() == selectedCategory) {
                int color = m.isToggled() ? 0x44FF88 : 0xFF5566;
                String suffix = m.settings.isEmpty() ? "" : " >";
                context.drawTextWithShadow(textRenderer, m.getName() + " [" + (m.isToggled() ? "ON" : "OFF") + "]" + suffix, 55, modY, color);
                modY += 16;
            }
        }

        if (selectedModule != null && selectedModule.getCategory() == selectedCategory && !selectedModule.settings.isEmpty()) {
            context.fill(260, 98, 455, 295, 0xFF181C26);
            context.drawTextWithShadow(textRenderer, "Settings: " + selectedModule.getName(), 270, 106, 0xFFAA00);
            int sy = 124;
            for (Setting s : selectedModule.settings) {
                if (s instanceof NumberSetting ns) {
                    context.drawTextWithShadow(textRenderer, ns.name + ": " + ns.value + " [-/+]", 270, sy, 0xEEEEEE);
                    sy += 18;
                } else if (s instanceof ModeSetting ms) {
                    context.drawTextWithShadow(textRenderer, ms.name + ": " + ms.getMode() + " [Click]", 270, sy, 0x88DDFF);
                    sy += 18;
                }
            }
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int catX = 55;
        for (Category c : Category.values()) {
            if (mouseX >= catX - 4 && mouseX <= catX + 66 && mouseY >= 70 && mouseY <= 86) {
                selectedCategory = c;
                selectedModule = null;
                return true;
            }
            catX += 76;
        }

        int modY = 100;
        for (Module m : ModuleManager.modules) {
            if (m.getCategory() == selectedCategory) {
                if (mouseX >= 55 && mouseX <= 245 && mouseY >= modY && mouseY <= modY + 14) {
                    if (button == 0) {
                        m.toggle();
                    } else if (button == 1) {
                        selectedModule = (selectedModule == m) ? null : m;
                    }
                    return true;
                }
                modY += 16;
            }
        }

        if (selectedModule != null && selectedModule.getCategory() == selectedCategory && mouseX >= 260 && mouseX <= 455) {
            int sy = 124;
            for (Setting s : selectedModule.settings) {
                if (s instanceof NumberSetting ns) {
                    if (mouseY >= sy && mouseY <= sy + 14) {
                        double step = (button == 1) ? -ns.increment : ns.increment;
                        ns.step(step);
                        return true;
                    }
                    sy += 18;
                } else if (s instanceof ModeSetting ms) {
                    if (mouseY >= sy && mouseY <= sy + 14) {
                        ms.cycle();
                        return true;
                    }
                    sy += 18;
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
