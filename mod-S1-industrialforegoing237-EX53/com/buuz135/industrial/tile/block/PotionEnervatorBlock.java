// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.magic.PotionEnervatorTile;

public class PotionEnervatorBlock extends CustomOrientedBlock<PotionEnervatorTile>
{
    public PotionEnervatorBlock() {
        super("potion_enervator", PotionEnervatorTile.class, Material.field_151576_e, 5000, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pbp", "gmg", "rgr", 'p', ItemRegistry.plastic, 'b', Items.field_151067_bt, 'g', "gearGold", 'm', MachineCaseItem.INSTANCE, 'r', Items.field_151107_aW);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
