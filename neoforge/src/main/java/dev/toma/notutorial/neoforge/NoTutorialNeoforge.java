package dev.toma.notutorial.neoforge;

import dev.toma.notutorial.NoTutorial;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = NoTutorial.MOD_ID, dist = Dist.CLIENT)
public final class NoTutorialNeoforge {

    public NoTutorialNeoforge() {
        NoTutorial.init();
    }
}
