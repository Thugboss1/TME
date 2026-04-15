// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting;

public class IngredientStack<T extends IBaseIngredient>
{
    public T ingredient;
    public int amount;
    
    public IngredientStack(final T ingredient, final int amount) {
        this.ingredient = ingredient;
        this.amount = amount;
    }
}
