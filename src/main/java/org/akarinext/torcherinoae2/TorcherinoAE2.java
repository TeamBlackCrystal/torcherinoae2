package org.akarinext.torcherinoae2;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = TorcherinoAE2.MODID,
    version = Tags.VERSION,
    name = "Torcherino AE2 Addon",
    acceptedMinecraftVersions = "[1.7.10]",
    acceptableRemoteVersions = "*",
    dependencies = "required-after:Torcherino;required-after:appliedenergistics2")
public class TorcherinoAE2 {

    public static final String MODID = "torcherinoae2";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());
    }
}
