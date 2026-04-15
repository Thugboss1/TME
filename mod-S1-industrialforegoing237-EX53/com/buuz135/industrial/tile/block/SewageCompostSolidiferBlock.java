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
import com.buuz135.industrial.tile.agriculture.SewageCompostSolidifierTile;

public class SewageCompostSolidiferBlock extends CustomOrientedBlock<SewageCompostSolidifierTile>
{
    public SewageCompostSolidiferBlock() {
        super("sewage_composter_solidifier", SewageCompostSolidifierTile.class, Material.field_151576_e, 1000, 10);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "imi", "brb", 'p', ItemRegistry.plastic, 'f', Blocks.field_150460_al, 'i', Blocks.field_150331_J, 'm', MachineCaseItem.INSTANCE, 'b', Items.field_151118_aC, 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.ANIMAL_HUSBANDRY;
    }
}
