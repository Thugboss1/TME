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
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.magic.EnchantmentAplicatorTile;

public class EnchantmentAplicatorBlock extends CustomOrientedBlock<EnchantmentAplicatorTile>
{
    public EnchantmentAplicatorBlock() {
        super("enchantment_aplicator", EnchantmentAplicatorTile.class, Material.field_151576_e, 5000, 100);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "ppp", "ama", "gag", 'p', ItemRegistry.plastic, 'a', Blocks.field_150467_bQ, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
