// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.config;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.common.util.entity.PlayerUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.io.File;
import biomesoplenty.common.remote.TrailManager;
import net.minecraftforge.common.config.Configuration;

public class MiscConfigurationHandler
{
    public static Configuration config;
    public static final String GUI_SETTINGS = "GUI Settings";
    public static final String VISUAL_SETTINGS = "Visual Settings";
    public static final String TRAIL_SETTINGS = "Trail Settings";
    public static boolean useBoPWorldTypeDefault;
    public static boolean overrideTitlePanorama;
    public static boolean enableFogColours;
    public static TrailManager.TrailVisibilityMode trailVisbilityMode;
    
    public static void init(final File configFile) {
        if (MiscConfigurationHandler.config == null) {
            MiscConfigurationHandler.config = new Configuration(configFile);
            loadConfiguration();
        }
    }
    
    private static void loadConfiguration() {
        try {
            MiscConfigurationHandler.useBoPWorldTypeDefault = MiscConfigurationHandler.config.getBoolean("Default to BoP World Type", "GUI Settings", false, "Use the Biomes O' Plenty World Type by default when selecting a world.");
            MiscConfigurationHandler.overrideTitlePanorama = MiscConfigurationHandler.config.getBoolean("Enable Biomes O' Plenty Main Menu Panorama", "Visual Settings", true, "Override the main menu panorama and use ours instead (It's nicer!)");
            if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
                MiscConfigurationHandler.enableFogColours = MiscConfigurationHandler.config.getBoolean("Enable Fog Colouration", "Visual Settings", true, "Enable fog colouring in some biomes.");
                if (TrailManager.trailsMap.containsKey(PlayerUtil.getClientPlayerUUID())) {
                    MiscConfigurationHandler.trailVisbilityMode = TrailManager.TrailVisibilityMode.values()[MiscConfigurationHandler.config.getInt("Modify Trail Visibility", "Trail Settings", 0, 0, 1, "0 = All trails visble, 1 = Others can see your trail but you can't")];
                }
            }
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Biomes O' Plenty has encountered a problem loading misc.cfg", (Throwable)e);
        }
        finally {
            if (MiscConfigurationHandler.config.hasChanged()) {
                MiscConfigurationHandler.config.save();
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
