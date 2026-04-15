// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution;

import net.minecraft.block.Block;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Blocks;

public class OreHandler
{
    public static void initialize() {
        registerOres();
    }
    
    private static void registerOres() {
        OreDictionary.registerOre("dragonEgg", Blocks.field_150380_bt);
        if (Loader.isModLoaded("DragonMounts")) {
            LogHelper.info((Object)"Adding ore entry for Dragon Mounts Dragon Eggs...");
            final Item egg = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("dragonmounts:dragon_egg"));
            if (egg != null) {
                for (int i = 0; i < 8; ++i) {
                    OreDictionary.registerOre("dragonEgg", new ItemStack(egg, 1, i));
                }
            }
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumOre)) {
            OreDictionary.registerOre("oreDraconium", new ItemStack((Block)DEFeatures.draconiumOre, 1, 0));
            OreDictionary.registerOre("oreDraconium", new ItemStack((Block)DEFeatures.draconiumOre, 1, 1));
            OreDictionary.registerOre("oreDraconium", new ItemStack((Block)DEFeatures.draconiumOre, 1, 2));
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumBlock)) {
            OreDictionary.registerOre("blockDraconium", new ItemStack((Block)DEFeatures.draconiumBlock));
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconicBlock)) {
            OreDictionary.registerOre("blockDraconiumAwakened", new ItemStack((Block)DEFeatures.draconicBlock));
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumIngot)) {
            OreDictionary.registerOre("ingotDraconium", DEFeatures.draconiumIngot);
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumDust)) {
            OreDictionary.registerOre("dustDraconium", DEFeatures.draconiumDust);
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconicIngot)) {
            OreDictionary.registerOre("ingotDraconiumAwakened", DEFeatures.draconicIngot);
        }
        if (ModFeatureParser.isEnabled((Object)DEFeatures.nugget)) {
            OreDictionary.registerOre("nuggetDraconium", new ItemStack((Item)DEFeatures.nugget, 1, 0));
            OreDictionary.registerOre("nuggetDraconiumAwakened", new ItemStack((Item)DEFeatures.nugget, 1, 1));
        }
    }
}
