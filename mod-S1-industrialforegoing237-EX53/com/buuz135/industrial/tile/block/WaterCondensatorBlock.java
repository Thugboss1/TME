// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.WaterCondesatorTile;

public class WaterCondensatorBlock extends CustomOrientedBlock<WaterCondesatorTile>
{
    public WaterCondensatorBlock() {
        super("water_condensator", WaterCondesatorTile.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pwp", "fmf", "grg", 'p', ItemRegistry.plastic, 'w', Items.field_151131_as, 'f', Blocks.field_150331_J, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
