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

        // Combat & Auto Combat
        modules.add(new KillAura());
        modules.add(new AutoCrystal());
        modules.add(new AutoAnchor());
        modules.add(new AutoTotem());
        modules.add(new TriggerBot());
        modules.add(new Surround());
        modules.add(new AutoArmor());
        modules.add(new AutoBow());
        modules.add(new AutoShield());
        modules.add(new AutoClicker());

        // Movement & Auto Movement
        modules.add(new Sprint());
        modules.add(new AutoJump());
        modules.add(new KeyPearl());
        modules.add(new AutoWalk());
        modules.add(new AutoSneak());
        modules.add(new AutoSwim());
        modules.add(new AutoFirework());

        // Render
        modules.add(new HUD());
        modules.add(new Fullbright());
        modules.add(new NoOverlay());

        // Misc & Auto Utility (Meteor / Wurst inspired)
        modules.add(new AutoMine());
        modules.add(new AutoStarter());
        modules.add(new AutoTool());
        modules.add(new AutoEat());
        modules.add(new AutoEXP());
        modules.add(new AutoRespawn());
        modules.add(new AutoLog());
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.isToggled()) {
                m.onUpdate();
            }
        }
    }
}
