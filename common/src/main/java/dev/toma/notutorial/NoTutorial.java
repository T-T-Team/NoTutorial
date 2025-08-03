package dev.toma.notutorial;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class NoTutorial {

    public static final String MOD_ID = "notutorial";
    public static final Logger LOGGER = LogManager.getLogger("NoTutorial");

    public static void init() {
        LOGGER.info("NoTutorial mod has been initialized");
    }
}
