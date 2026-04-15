// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IGeneralRecipe
{
    NonNullList<IBaseIngredient> getIngredients();
    
    ICraftingResult<?> getResult();
    
    @Deprecated
    default ItemStack getRecipeOutput() {
        final ICraftingResult<?> result = this.getResult();
        if (ItemStack.class.isAssignableFrom(result.getType())) {
            return ItemStack.class.cast(result.getBaseOutput());
        }
        return ItemStack.field_190927_a;
    }
}
