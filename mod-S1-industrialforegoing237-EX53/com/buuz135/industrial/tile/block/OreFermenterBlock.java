// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.ore.OreFermenterTile;

public class OreFermenterBlock extends CustomOrientedBlock<OreFermenterTile>
{
    public OreFermenterBlock() {
        super("ore_fermenter", OreFermenterTile.class, Material.field_151576_e, 1000, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "iwi", "wgw", "imi", 'i', Blocks.field_150411_aY, 'w', "logWood", 'g', "gearIron", 'm', MachineCaseItem.INSTANCE);
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
