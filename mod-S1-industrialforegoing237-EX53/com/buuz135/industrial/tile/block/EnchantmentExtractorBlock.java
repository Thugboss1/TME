// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.magic.EnchantmentExtractorTile;

public class EnchantmentExtractorBlock extends CustomOrientedBlock<EnchantmentExtractorTile>
{
    public EnchantmentExtractorBlock() {
        super("enchantment_extractor", EnchantmentExtractorTile.class, Material.field_151576_e, 5000, 100);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pnp", "bmb", "dgd", 'p', ItemRegistry.plastic, 'n', Blocks.field_150385_bj, 'b', Items.field_151122_aG, 'm', MachineCaseItem.INSTANCE, 'd', "gemDiamond", 'g', "gearGold");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
