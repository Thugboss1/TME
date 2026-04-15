// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import com.rwtema.extrautils2.compatibility.RecipeCompat;

public abstract class RecipeBase implements RecipeCompat
{
    @Nonnull
    @Override
    public ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting inv) {
        return RecipeCompat.defaultRecipeGetRemainingItems(inv);
    }
}
