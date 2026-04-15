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
import com.buuz135.industrial.tile.world.LaserDrillTile;

public class LaserDrillBlock extends CustomOrientedBlock<LaserDrillTile>
{
    public LaserDrillBlock() {
        super("laser_drill", LaserDrillTile.class, Material.field_151576_e, 3000, 100);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "plp", "gwg", "omo", 'p', ItemRegistry.plastic, 'l', ItemRegistry.laserLensItem, 'g', "blockGlassColorless", 'w', Blocks.field_150426_aN, 'o', "gearDiamond", 'm', MachineCaseItem.INSTANCE);
    }
    
    public BookCategory getCategory() {
        return BookCategory.RESOURCE_PRODUCTION;
    }
}
