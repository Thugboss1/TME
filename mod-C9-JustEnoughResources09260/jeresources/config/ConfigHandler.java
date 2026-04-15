// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.config;

import java.util.Collection;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import net.minecraftforge.common.config.Property;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.List;
import jeresources.util.TranslationHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    public static Configuration config;
    private static File configDir;
    private static final String worldGenFileName = "world-gen.json";
    private static final String scanBlacklistName = "scan-blacklist.txt";
    
    public static void init(File configDir) {
        if (ConfigHandler.config == null) {
            configDir = new File(configDir, "jeresources");
            configDir.mkdir();
            ConfigHandler.configDir = configDir;
            ConfigHandler.config = new Configuration(new File(configDir, "jeresources.cfg"));
            loadConfig();
        }
    }
    
    public static File getConfigDir() {
        return ConfigHandler.configDir;
    }
    
    public static File getWorldGenFile() {
        return new File(ConfigHandler.configDir, "world-gen.json");
    }
    
    public static File getScanBlacklistFile() {
        return new File(ConfigHandler.configDir, "scan-blacklist.txt");
    }
    
    @SubscribeEvent
    public void onConfigChangedEvent(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equalsIgnoreCase("jeresources")) {
            loadConfig();
        }
    }
    
    private static void loadConfig() {
        Property prop = ConfigHandler.config.get("general", "itemsPerColumn", 4);
        prop.setComment(TranslationHelper.translateToLocal("jer.config.itemsPerColumn.description"));
        prop.setMinValue(1).setMaxValue(4);
        prop.setLanguageKey("jer.config.itemsPerColumn.title");
        Settings.ITEMS_PER_COLUMN = prop.getInt();
        prop = ConfigHandler.config.get("general", "itemsPerRow", 4);
        prop.setComment(TranslationHelper.translateToLocal("jer.config.itemsPerRow.description"));
        prop.setMinValue(1).setMaxValue(4);
        prop.setLanguageKey("jer.config.itemsPerRow.title");
        Settings.ITEMS_PER_ROW = prop.getInt();
        prop = ConfigHandler.config.get("general", "diyData", true);
        prop.setComment(TranslationHelper.translateToLocal("jer.config.diyData.description"));
        prop.setLanguageKey("jer.config.diyData.title");
        prop.requiresMcRestart();
        Settings.useDIYdata = prop.getBoolean();
        prop = ConfigHandler.config.get("general", "showDevData", false);
        prop.setComment(TranslationHelper.translateToLocal("jer.config.showDevData.description"));
        prop.setLanguageKey("jer.config.showDevData.title");
        prop.requiresMcRestart();
        Settings.showDevData = prop.getBoolean();
        prop = ConfigHandler.config.get("general", "enchantsBlacklist", new String[] { "flimflam", "soulBound" });
        prop.setComment(TranslationHelper.translateToLocal("jer.config.enchantsBlacklist.description"));
        prop.setLanguageKey("jer.config.enchantsBlacklist.title");
        prop.requiresMcRestart();
        Settings.excludedEnchants = prop.getStringList();
        prop = ConfigHandler.config.get("general", "hiddenTabs", new String[0]);
        prop.setComment(TranslationHelper.translateToLocal("jer.config.hiddenTabs.description"));
        prop.setLanguageKey("jer.config.hiddenTabs.title");
        prop.requiresMcRestart();
        Settings.hiddenCategories = prop.getStringList();
        prop = ConfigHandler.config.get("general", "dimensionsBlacklist", new int[] { -11 });
        prop.setComment(TranslationHelper.translateToLocal("jer.config.dimensionsBlacklist.description"));
        prop.setLanguageKey("jer.config.dimensionsBlacklist.title");
        prop.requiresMcRestart();
        Settings.excludedDimensions = IntStream.of(prop.getIntList()).boxed().collect((Collector<? super Integer, ?, List<Integer>>)Collectors.toList());
        if (ConfigHandler.config.hasChanged()) {
            ConfigHandler.config.save();
        }
        Settings.reload();
    }
    
    public static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.addAll(new ConfigElement(ConfigHandler.config.getCategory("general")).getChildElements());
        return list;
    }
}
