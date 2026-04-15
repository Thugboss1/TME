// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import com.zeitheron.hammercore.utils.ConsumableItem;
import com.zeitheron.hammercore.api.crafting.IngredientStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.crafting.Ingredient;
import com.zeitheron.hammercore.api.crafting.IItemIngredient;

public class MCIngredient implements IItemIngredient<MCIngredient>
{
    public final Ingredient ingredient;
    
    public MCIngredient(final Ingredient ingredient) {
        this.ingredient = ingredient;
    }
    
    @Override
    public boolean canTakeFrom(final IInventory inv, final IngredientStack<MCIngredient> stack) {
        final ConsumableItem CI = new ConsumableItem(stack.amount, new Ingredient[] { stack.ingredient.ingredient });
        return CI.canConsume(inv);
    }
    
    @Override
    public boolean takeFrom(final IInventory inv, final IngredientStack<MCIngredient> stack) {
        final ConsumableItem CI = new ConsumableItem(stack.amount, new Ingredient[] { stack.ingredient.ingredient });
        return CI.consume(inv);
    }
    
    @Override
    public Ingredient asIngredient() {
        return this.ingredient;
    }
}
