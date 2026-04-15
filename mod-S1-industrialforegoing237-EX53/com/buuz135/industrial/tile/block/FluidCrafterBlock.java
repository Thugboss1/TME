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
import com.buuz135.industrial.tile.misc.FluidCrafterTile;

public class FluidCrafterBlock extends CustomOrientedBlock<FluidCrafterTile>
{
    public FluidCrafterBlock() {
        super("fluid_crafter", FluidCrafterTile.class);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pcp", "bmb", "pgp", 'p', ItemRegistry.plastic, 'b', Items.field_151133_ar, 'c', Blocks.field_150462_ai, 'm', MachineCaseItem.INSTANCE, 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
