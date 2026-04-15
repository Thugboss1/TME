// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.misc.ItemSplitterTile;

public class ItemSplitterBlock extends CustomOrientedBlock<ItemSplitterTile>
{
    public ItemSplitterBlock() {
        super("item_splitter", ItemSplitterTile.class);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pcp", "hmh", "pgp", 'p', ItemRegistry.plastic, 'c', "chestWood", 'h', Blocks.field_150438_bZ, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
}
