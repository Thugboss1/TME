// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import com.google.common.collect.Lists;
import java.io.File;
import java.util.List;
import net.minecraftforge.common.config.Configuration;

public class BNBGamingCoreConfig
{
    private static Configuration config;
    public static List<String> disabledModules;
    
    public static void init(final File location) {
        (BNBGamingCoreConfig.config = new Configuration(location)).load();
        BNBGamingCoreConfig.disabledModules = Lists.newArrayList((Object[])BNBGamingCoreConfig.config.getStringList("disabled modules", "modules", new String[0], "Specify ASM modules here that you do not want to run."));
        BNBGamingCoreConfig.config.save();
    }
}
