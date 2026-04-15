// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.LatexProcessingUnitTile;

public class LatexProcessingUnitBlock extends CustomOrientedBlock<LatexProcessingUnitTile>
{
    public LatexProcessingUnitBlock() {
        super("latex_processing_unit", LatexProcessingUnitTile.class, Material.field_151576_e, 200, 5);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "prp", "fmf", "pgp", 'p', "ingotIron", 'r', Items.field_151137_ax, 'f', Blocks.field_150460_al, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron");
    }
    
    public BookCategory getCategory() {
        return BookCategory.GETTING_STARTED;
    }
}
