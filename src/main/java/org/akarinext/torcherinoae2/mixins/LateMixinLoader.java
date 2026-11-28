package org.akarinext.torcherinoae2.mixins;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import com.gtnewhorizon.gtnhmixins.ILateMixinLoader;
import com.gtnewhorizon.gtnhmixins.LateMixin;

/**
 * The mixin is always applied; {@code Config.enableAE2Acceleration} is checked at runtime, because late mixins load
 * before preInit reads the Forge config.
 */
@LateMixin
public class LateMixinLoader implements ILateMixinLoader {

    @Override
    public String getMixinConfig() {
        return "mixins.torcherinoae2.late.json";
    }

    @Override
    public List<String> getMixins(Set<String> loadedMods) {
        return Arrays.asList(
            "AE2MachineAcceleration_Mixin",
            "AE2InscriberProgress_Mixin",
            "AE2AdvancedInscriberProgress_Mixin",
            "AE2MolecularAssemblerProgress_Mixin");
    }
}
