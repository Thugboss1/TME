// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.recipes;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;

public interface IRecipeInfoWrapper<T extends IRecipe> extends IRecipe
{
    T getOriginalRecipe();
    
    String info();
    
    List<List<ItemStack>> getInputList();
    
    @Nullable
    int[] getDimensions();
}
