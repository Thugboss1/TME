// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.OreProcessorTile;

public class OreProcessorBlock extends CustomOrientedBlock<OreProcessorTile>
{
    private int essenceFortune;
    
    public OreProcessorBlock() {
        super("ore_processor", OreProcessorTile.class, Material.field_151576_e, 1000, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pip", "ama", "brb", 'p', ItemRegistry.plastic, 'i', Blocks.field_150331_J, 'a', Items.field_151035_b, 'm', MachineCaseItem.INSTANCE, 'b', Items.field_151122_aG, 'r', Items.field_151137_ax);
    }
    
    @Override
    public void getMachineConfig() {
        super.getMachineConfig();
        this.essenceFortune = CustomConfiguration.config.getInt("essenceFortune", "machines." + this.getRegistryName().func_110623_a().toString(), 200, 1, Integer.MAX_VALUE, "Amount of essence needed for each fortune level.");
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
    
    public int getEssenceFortune() {
        return this.essenceFortune;
    }
}
