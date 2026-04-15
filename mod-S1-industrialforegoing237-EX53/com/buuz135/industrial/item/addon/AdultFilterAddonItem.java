// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.api.IAcceptsAdultFilter;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

public class AdultFilterAddonItem extends CustomAddon
{
    public AdultFilterAddonItem() {
        super("adult_filter");
    }
    
    public boolean canBeAddedTo(final SidedTileEntity machine) {
        return machine instanceof IAcceptsAdultFilter && !((IAcceptsAdultFilter)machine).hasAddon();
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "gpg", "gmg", "gpg", 'g', "nuggetGold", 'p', ItemRegistry.plastic, 'm', "egg");
    }
}
