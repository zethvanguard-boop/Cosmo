package com.arcaneawakening;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArcaneAwakening implements ModInitializer {
    public static final String MOD_ID = "arcaneawakening";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        FireItems.initialize();
        FireFragmentDrops.initialize();
        LOGGER.info("Arcane Awakening has awakened!");
    }
}
