// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.config;

import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.List;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    public static final String CONFIG_FILENAME = "MoreOverlays.cfg";
    public static Configuration config;
    public static List<String> categories;
    
    public static void init(final FMLPreInitializationEvent event) {
        final File configFile = new File(event.getModConfigurationDirectory(), "MoreOverlays.cfg");
        ConfigHandler.config = new Configuration(configFile);
        MinecraftForge.EVENT_BUS.register((Object)new ConfigHandler());
        ConfigHandler.config.load();
        Config.getCategories(ConfigHandler.categories);
        Config.loadValues();
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (!event.getModID().equals("moreoverlays")) {
            return;
        }
        Config.loadValues();
    }
    
    static {
        ConfigHandler.categories = new ArrayList<String>();
    }
}
