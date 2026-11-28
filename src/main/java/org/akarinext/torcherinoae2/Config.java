package org.akarinext.torcherinoae2;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Config {

    public static boolean enableAE2Acceleration = true;

    public static void synchronizeConfiguration(File configFile) {
        Configuration configuration = new Configuration(configFile);

        enableAE2Acceleration = configuration.getBoolean(
            "enableAE2Acceleration",
            Configuration.CATEGORY_GENERAL,
            true,
            "Accelerate AE2 processing machines (Inscriber, Advanced Inscriber, Crystal Growth Chamber, Molecular Assembler) with Torcherino torches.");

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
}
