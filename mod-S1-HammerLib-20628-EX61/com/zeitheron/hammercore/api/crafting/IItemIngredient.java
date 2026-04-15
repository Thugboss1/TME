// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.inventory.IInventory;

public interface IItemIngredient<T extends IItemIngredient> extends IBaseIngredient
{
    boolean canTakeFrom(final IInventory p0, final IngredientStack<T> p1);
    
    boolean takeFrom(final IInventory p0, final IngredientStack<T> p1);
    
    Ingredient asIngredient();
}
