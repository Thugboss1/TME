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
import com.buuz135.industrial.tile.world.BlockPlacerTile;

public class BlockPlacerBlock extends CustomAreaOrientedBlock<BlockPlacerTile>
{
    public BlockPlacerBlock() {
        super("block_placer", BlockPlacerTile.class, Material.field_151576_e, 100, 20, RangeType.FRONT, 0, 0, false);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pdp", "dmd", "prp", 'p', ItemRegistry.plastic, 'd', Blocks.field_150409_cd, 'm', MachineCaseItem.INSTANCE, 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
}
