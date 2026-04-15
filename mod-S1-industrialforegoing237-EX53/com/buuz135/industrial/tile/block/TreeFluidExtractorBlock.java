// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.TreeFluidExtractorTile;

public class TreeFluidExtractorBlock extends CustomOrientedBlock<TreeFluidExtractorTile>
{
    public TreeFluidExtractorBlock() {
        super("tree_fluid_extractor", TreeFluidExtractorTile.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "srs", "sfs", "sgs", 's', Blocks.field_150348_b, 'r', Items.field_151137_ax, 'f', Blocks.field_150460_al, 'g', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.GETTING_STARTED;
    }
}
