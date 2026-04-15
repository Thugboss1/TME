// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class XLFoodHelper extends IECompatModule
{
    String[] item;
    
    public XLFoodHelper() {
        this.item = new String[] { "xlfoodmod:rice", "xlfoodmod:pepper", "xlfoodmod:corn", "xlfoodmod:cucumber", "xlfoodmod:lettuce", "xlfoodmod:onion", "xlfoodmod:tomato", "xlfoodmod:strawberry" };
    }
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        for (final String item : this.item) {
            Item seed = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(item + "_seeds"));
            if (item.equals("xlfoodmod:onion")) {
                seed = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(item));
            }
            final Item material = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(item));
            final Block plant = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(item + "_plant"));
            if (seed != null && material != null && plant != null) {
                BelljarHandler.cropHandler.register(new ItemStack(seed), new ItemStack[] { new ItemStack(material, 1), new ItemStack(seed, 1) }, new ItemStack(Blocks.field_150346_d), plant.func_176223_P());
            }
            if (material != null) {
                BelljarHandler.registerBasicItemFertilizer(new ItemStack(material, 1, 5), 1.25f);
            }
        }
    }
    
    @Override
    public void postInit() {
    }
}
