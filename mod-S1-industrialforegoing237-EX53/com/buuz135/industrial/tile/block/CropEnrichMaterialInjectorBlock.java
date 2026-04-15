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
import com.buuz135.industrial.tile.agriculture.CropEnrichMaterialInjectorTile;

public class CropEnrichMaterialInjectorBlock extends CustomAreaOrientedBlock<CropEnrichMaterialInjectorTile>
{
    public CropEnrichMaterialInjectorBlock() {
        super("crop_enrich_material_injector", CropEnrichMaterialInjectorTile.class, Material.field_151576_e, 400, 40, RangeType.FRONT, 11, 0, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pbp", "lml", "grg", 'p', ItemRegistry.plastic, 'b', Items.field_151069_bo, 'l', Items.field_151116_aA, 'm', MachineCaseItem.INSTANCE, 'g', "gearIron", 'r', Items.field_151137_ax);
    }
    
    public BookCategory getCategory() {
        return BookCategory.AGRICULTURE;
    }
}
