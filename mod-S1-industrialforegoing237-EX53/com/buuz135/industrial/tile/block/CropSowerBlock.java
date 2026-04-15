// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.CropSowerTile;

public class CropSowerBlock extends CustomAreaOrientedBlock<CropSowerTile>
{
    public CropSowerBlock() {
        super("crop_sower", CropSowerTile.class, Material.field_151576_e, 400, 40, RangeType.UP, 11, 0, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "ama", "grg", 'p', ItemRegistry.plastic, 'f', Items.field_151162_bE, 'a', Blocks.field_150331_J, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.AGRICULTURE;
    }
}
