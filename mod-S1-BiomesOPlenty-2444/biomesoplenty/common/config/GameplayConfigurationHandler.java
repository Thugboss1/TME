// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import biomesoplenty.core.BiomesOPlenty;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class GameplayConfigurationHandler
{
    public static Configuration config;
    public static final String CONVENIENCE_SETTINGS = "Convenience Settings";
    public static boolean flowerDropsNeedShears;
    
    public static void init(final File configFile) {
        if (GameplayConfigurationHandler.config == null) {
            GameplayConfigurationHandler.config = new Configuration(configFile);
            loadConfiguration();
        }
    }
    
    private static void loadConfiguration() {
        try {
            GameplayConfigurationHandler.flowerDropsNeedShears = GameplayConfigurationHandler.config.getBoolean("Flower Drops Need Shears", "Convenience Settings", false, "Require shears to be used to collect flower drops.");
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Biomes O' Plenty has encountered a problem loading gameplay.cfg", (Throwable)e);
        }
        finally {
            if (GameplayConfigurationHandler.config.hasChanged()) {
                GameplayConfigurationHandler.config.save();
            }
        }
    }
    
    @SubscribeEvent
    public void onConfigurationChangedEvent(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equalsIgnoreCase("biomesoplenty")) {
            loadConfiguration();
        }
    }
}
