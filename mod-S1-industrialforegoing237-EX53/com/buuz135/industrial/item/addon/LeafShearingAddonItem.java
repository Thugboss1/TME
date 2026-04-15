// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import com.buuz135.industrial.tile.agriculture.CropRecolectorTile;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class LeafShearingAddonItem extends CustomAddon
{
    public LeafShearingAddonItem() {
        super("leaf_shearing");
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "gpg", "gmg", "gpg", 'g', "nuggetGold", 'p', ItemRegistry.plastic, 'm', Items.field_151097_aZ);
    }
    
    public boolean canBeAddedTo(@NotNull final SidedTileEntity machine) {
        return machine instanceof CropRecolectorTile && !((CropRecolectorTile)machine).hasShearingAddon();
    }
}
