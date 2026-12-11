package abyss.client.module;

import abyss.client.module.combat.*;
import abyss.client.module.misc.*;
import abyss.client.module.movement.*;
import abyss.client.module.render.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();
    private static boolean initialized = false;

    public static void init() {
        if (initialized) return;
        initialized = true;

        modules.add(new KillAura());
        modules.add(new AutoCrystal());
        modules.add(new AutoAnchor());
        modules.add(new AutoTotem());
        modules.add(new TriggerBot());
        modules.add(new Surround());

        modules.add(new Sprint());
        modules.add(new AutoJump());
        modules.add(new KeyPearl());

        modules.add(new HUD());
        modules.add(new Fullbright());
        modules.add(new NoOverlay());

        modules.add(new AutoRespawn());
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.isToggled()) {
                m.onUpdate();
            }
        }
    }
}
