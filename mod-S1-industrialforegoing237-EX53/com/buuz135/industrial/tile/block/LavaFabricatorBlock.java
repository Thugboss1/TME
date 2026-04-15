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
import com.buuz135.industrial.tile.generator.LavaFabricatorTile;

public class LavaFabricatorBlock extends CustomOrientedBlock<LavaFabricatorTile>
{
    public LavaFabricatorBlock() {
        super("lava_fabricator", LavaFabricatorTile.class, Material.field_151576_e, 200000, 200000);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pop", "cmc", "brb", 'p', ItemRegistry.plastic, 'o', Blocks.field_150343_Z, 'c', Items.field_151064_bs, 'm', MachineCaseItem.INSTANCE, 'b', Items.field_151072_bj, 'r', Blocks.field_150451_bX);
    }
    
    public BookCategory getCategory() {
        return BookCategory.GENERATORS;
    }
}
