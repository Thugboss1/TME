// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.smit01;

import java.util.Arrays;
import java.util.List;
import java.io.File;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    private static Configuration configuration;
    private static Property propertyDisableTypes;
    
    public static void load(final File file) {
        (ConfigHandler.configuration = new Configuration(file, "1.9.0")).load();
        ConfigHandler.propertyDisableTypes = ConfigHandler.configuration.get("FTB_QUEST", "DISABLED_TASKS", new String[0], "This config is filled in automatically, please do not touch it!");
        if (ConfigHandler.configuration.hasChanged()) {
            ConfigHandler.configuration.save();
        }
    }
    
    public static void reloadDisplayTypes() {
        ConfigHandler.propertyDisableTypes.set((String[])TaskTypeDisplayManager.getDisableDisplayTypes().toArray(new String[0]));
        if (ConfigHandler.configuration.hasChanged()) {
            ConfigHandler.configuration.save();
        }
    }
    
    public static List<String> getDisableType() {
        return Arrays.asList(ConfigHandler.propertyDisableTypes.getStringList());
    }
}
