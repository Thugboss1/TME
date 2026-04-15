// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.WaterResourcesCollectorTile;

public class WaterResourcesCollectorBlock extends CustomAreaOrientedBlock<WaterResourcesCollectorTile>
{
    public WaterResourcesCollectorBlock() {
        super("water_resources_collector", WaterResourcesCollectorTile.class, Material.field_151576_e, 5000, 80, RangeType.UP, 1, 0, false);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "bmb", "grg", 'p', ItemRegistry.plastic, 'f', Items.field_151112_aM, 'b', Items.field_151133_ar, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.ANIMAL_HUSBANDRY;
    }
}
