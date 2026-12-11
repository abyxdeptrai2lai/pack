package abyss.client.module;

import abyss.client.module.combat.*;
import abyss.client.module.movement.*;
import abyss.client.module.render.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.add(new KillAura());
        modules.add(new AutoCrystal());
        modules.add(new AutoAnchor());
        modules.add(new AutoTotem());
        modules.add(new KeyPearl());
        modules.add(new HUD());
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.isToggled()) {
                m.onUpdate();
            }
        }
    }
}
