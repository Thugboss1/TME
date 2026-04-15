// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.recipes;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;

public abstract class XURecipeCreator
{
    public XURecipeCreator creator;
    
    public XURecipeCreator() {
        this.creator = null;
    }
    
    public abstract IRecipe newXUShapelessRecipe(final ItemStack p0, final Object... p1);
    
    public abstract IRecipe newXUShapedRecipe(final ItemStack p0, final Object... p1);
    
    public abstract <T extends IRecipe> IRecipeInfoWrapper<T> addJEIInfo(final T p0, final String p1);
    
    public abstract <T extends IRecipe> IRecipeInfoWrapper<T> addEnchantmentCraftingRequirement(final T p0, final int p1);
}
