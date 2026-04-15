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
import com.buuz135.industrial.tile.magic.EnchantmentRefinerTile;

public class EnchantmentRefinerBlock extends CustomOrientedBlock<EnchantmentRefinerTile>
{
    public EnchantmentRefinerBlock() {
        super("enchantment_refiner", EnchantmentRefinerTile.class, Material.field_151576_e, 400, 10);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this, 1), "pep", "bmn", "pgp", 'p', ItemRegistry.plastic, 'e', Items.field_151079_bi, 'b', Items.field_151122_aG, 'm', MachineCaseItem.INSTANCE, 'n', Items.field_151134_bR, 'g', "gearDiamond");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
