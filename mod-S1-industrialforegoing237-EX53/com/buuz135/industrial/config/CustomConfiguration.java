// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.config;

import com.buuz135.industrial.proxy.ItemRegistry;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;
import java.util.HashMap;
import net.minecraftforge.common.config.Configuration;

public class CustomConfiguration
{
    public static Configuration config;
    public static HashMap<String, Boolean> configValues;
    public static boolean enableBookEntriesInJEI;
    public static boolean enableMultiblockEdition;
    
    public static void sync() {
        try {
            CustomConfiguration.enableBookEntriesInJEI = CustomConfiguration.config.getBoolean("enableBookEntriesInJEI", "general", true, "Enable to show book entries in JEI");
            CustomConfiguration.enableMultiblockEdition = CustomConfiguration.config.getBoolean("enableMultiblockEdition", "general", true, "Enable to allow the multiblock edition to be used");
            CustomOrientedBlock.blockList.forEach(CustomOrientedBlock::getMachineConfig);
            ItemRegistry.itemInfinityDrill.configuration(CustomConfiguration.config);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (CustomConfiguration.config.hasChanged()) {
            CustomConfiguration.config.save();
        }
    }
}
