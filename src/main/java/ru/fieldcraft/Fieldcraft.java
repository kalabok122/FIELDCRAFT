package ru.fieldcraft;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for FIELDCRAFT.
 *
 * This first milestone intentionally keeps the mod small:
 * it verifies that Fabric can discover and initialize the project.
 * Gameplay registries will be added in the next implementation milestone.
 */
public final class Fieldcraft implements ModInitializer {
    public static final String MOD_ID = "fieldcraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FIELDCRAFT initialized. The first expedition begins.");
    }
}
