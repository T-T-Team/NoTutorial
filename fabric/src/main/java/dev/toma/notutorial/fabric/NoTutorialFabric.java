package dev.toma.notutorial.fabric;

import dev.toma.notutorial.NoTutorial;
import net.fabricmc.api.ClientModInitializer;

public final class NoTutorialFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        NoTutorial.init();
    }
}
