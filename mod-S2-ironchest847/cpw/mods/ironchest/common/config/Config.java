// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.config;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.Logger;

public final class Config
{
    public static Config instance;
    public static Logger log;
    private static final String ENABLE_DISABLE = "ENABLE-DISABLE";
    public static boolean enableShulkerBoxRecipes;
    public static boolean addShulkerBoxesToCreative;
    static Configuration configFile;
    
    private Config() {
    }
    
    public static void load(final FMLPreInitializationEvent event) {
        (Config.configFile = new Configuration(event.getSuggestedConfigurationFile(), "0.2", false)).load();
        syncConfig();
    }
    
    public static boolean syncConfig() {
        Config.enableShulkerBoxRecipes = Config.configFile.get("ENABLE-DISABLE", "Enable Shulker Box Recipes", Config.enableShulkerBoxRecipes).getBoolean(Config.enableShulkerBoxRecipes);
        Config.addShulkerBoxesToCreative = Config.configFile.get("ENABLE-DISABLE", "Add Shulker Boxes to Creative Menu", Config.addShulkerBoxesToCreative).getBoolean(Config.addShulkerBoxesToCreative);
        boolean changed = false;
        if (Config.configFile.hasChanged()) {
            Config.configFile.save();
            changed = true;
        }
        return changed;
    }
    
    static {
        Config.instance = new Config();
        Config.log = LogManager.getLogger("ironchest-Config");
        Config.enableShulkerBoxRecipes = true;
        Config.addShulkerBoxesToCreative = true;
    }
}
