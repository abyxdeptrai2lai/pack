package abyss.client.module;

import abyss.client.Category;
import abyss.client.ui.settings.Setting;
import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.List;

public class Module {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();
    private final String name;
    private final Category category;
    private boolean toggled;
    private int key;
    public final List<Setting> settings = new ArrayList<>();

    public Module(String name, Category category, int key) {
        this.name = name;
        this.category = category;
        this.key = key;
        this.toggled = false;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isToggled() {
        return toggled;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public void setToggled(boolean state) {
        if (this.toggled == state) return;
        this.toggled = state;
        if (this.toggled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void toggle() {
        setToggled(!this.toggled);
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onUpdate() {}
}
