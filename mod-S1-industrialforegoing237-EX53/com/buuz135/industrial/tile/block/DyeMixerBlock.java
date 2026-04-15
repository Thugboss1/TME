// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.DyeMixerTile;

public class DyeMixerBlock extends CustomOrientedBlock<DyeMixerTile>
{
    public DyeMixerBlock() {
        super("dye_mixer", DyeMixerTile.class, Material.field_151576_e, 100, 10);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pgp", "rmb", "pop", 'p', ItemRegistry.plastic, 'g', "dyeGreen", 'r', "dyeRed", 'm', MachineCaseItem.INSTANCE, 'b', "dyeBlue", 'o', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
}
