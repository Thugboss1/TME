// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.FrosterTile;

public class FrosterBlock extends CustomOrientedBlock<FrosterTile>
{
    public FrosterBlock() {
        super("froster", FrosterTile.class, Material.field_151576_e, 4000, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pip", "srs", "pgp", 'p', ItemRegistry.plastic, 'i', Blocks.field_150432_aD, 'r', MachineCaseItem.INSTANCE, 's', Items.field_151126_ay, 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
