// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.world.EnergyFieldProviderTile;

public class EnergyFieldProviderBlock extends CustomAreaOrientedBlock<EnergyFieldProviderTile>
{
    public EnergyFieldProviderBlock() {
        super("energy_field_provider", EnergyFieldProviderTile.class, Material.field_151576_e, 1, 1, RangeType.UP, 11, 3, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "gug", "gtg", "rdr", 'g', "ingotGold", 'u', ItemRegistry.energyFieldAddon, 't', MachineCaseItem.INSTANCE, 'r', Items.field_151107_aW, 'd', "gearDiamond");
    }
    
    public BookCategory getCategory() {
        return BookCategory.MAGIC;
    }
}
