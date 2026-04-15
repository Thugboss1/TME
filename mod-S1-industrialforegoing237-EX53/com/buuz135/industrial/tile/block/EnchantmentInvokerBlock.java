// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.magic.EnchantmentInvokerTile;

public class EnchantmentInvokerBlock extends CustomOrientedBlock<EnchantmentInvokerTile>
{
    public EnchantmentInvokerBlock() {
        super("enchantment_invoker", EnchantmentInvokerTile.class, Material.field_151576_e, 4000, 80);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pbp", "dmd", "ooo", 'p', ItemRegistry.plastic, 'b', Items.field_151122_aG, 'd', "gemDiamond", 'm', MachineCaseItem.INSTANCE, 'o', Blocks.field_150343_Z);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
