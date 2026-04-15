// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.misc.FluidDictionaryConverterTile;

public class FluidDictionaryConverterBlock extends CustomOrientedBlock<FluidDictionaryConverterTile>
{
    public FluidDictionaryConverterBlock() {
        super("fluiddictionary_converter", FluidDictionaryConverterTile.class);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "ppp", "grg", "bib", 'p', ItemRegistry.plastic, 'r', MachineCaseItem.INSTANCE, 'g', "blockGlass", 'b', Items.field_151133_ar, 'i', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
