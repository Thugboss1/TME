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

public class BetterWithModsHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        final Item hempSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("betterwithmods:hemp"));
        final Item material = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("betterwithmods:material"));
        final Block hempBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("betterwithmods:hemp"));
        if (hempSeeds != null && material != null && hempBlock != null) {
            BelljarHandler.cropHandler.register(new ItemStack(hempSeeds), new ItemStack[] { new ItemStack(material, 1, 2), new ItemStack(hempSeeds, 1) }, new ItemStack(Blocks.field_150346_d), hempBlock.func_176223_P());
        }
        if (material != null) {
            BelljarHandler.registerBasicItemFertilizer(new ItemStack(material, 1, 5), 1.25f);
        }
    }
    
    @Override
    public void postInit() {
    }
}
