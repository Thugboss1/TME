// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.ore.OreWasherTile;

public class OreWasherBlock extends CustomOrientedBlock<OreWasherTile>
{
    public OreWasherBlock() {
        super("ore_washer", OreWasherTile.class, Material.field_151576_e, 8000, 60);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "rmr", "cgc", 'p', ItemRegistry.pinkSlimeIngot, 'f', ItemRegistry.meatFeederItem, 'r', ItemRegistry.plastic, 'm', MachineCaseItem.INSTANCE, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767), 'g', "gearDiamond");
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
