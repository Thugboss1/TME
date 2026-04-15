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
import com.buuz135.industrial.tile.ore.OreSieveTile;

public class OreSieveBlock extends CustomOrientedBlock<OreSieveTile>
{
    public OreSieveBlock() {
        super("ore_sieve", OreSieveTile.class, Material.field_151576_e, 2000, 40);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "psp", "iii", "gmg", 'p', ItemRegistry.plastic, 's', ItemRegistry.pinkSlime, 'i', Blocks.field_150411_aY, 'g', "gearGold", 'm', MachineCaseItem.INSTANCE);
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
