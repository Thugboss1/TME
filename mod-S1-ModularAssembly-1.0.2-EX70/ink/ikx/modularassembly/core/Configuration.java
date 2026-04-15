// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.core;

import net.minecraftforge.common.config.Config;

@Config(modid = "modularassembly")
public class Configuration
{
    @Config.Comment({ "Set the Item auto-assembly, default: minecraft:stick" })
    public static String itemName;
    @Config.Comment({ "Set the Item's meta, e.g. 0" })
    public static int itemMeta;
    @Config.Comment({ "Set how many ticks to assemble the block once, default: 5" })
    public static int tickBlock;
    @Config.Comment({ "Set the auto-assembly need all blocks must be in the inventory, default: true" })
    public static boolean needAllBlocks;
    @Config.Comment({ "Set whether to skip blocks containing NBTs, default: false" })
    public static boolean skipBlockContainNBT;
    
    static {
        Configuration.itemName = "minecraft:stick";
        Configuration.itemMeta = 0;
        Configuration.tickBlock = 5;
        Configuration.needAllBlocks = true;
        Configuration.skipBlockContainNBT = false;
    }
}
