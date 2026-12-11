package abyss.client;

import abyss.client.module.ModuleManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbyssClient implements ModInitializer {
    public static final String NAME = "ABYSS CLIENT";
    public static final String OWNER = "ABYX";
    public static final String VERSION = "1.1.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing " + NAME + " v" + VERSION + " by " + OWNER);
        ModuleManager.init();
    }
}
