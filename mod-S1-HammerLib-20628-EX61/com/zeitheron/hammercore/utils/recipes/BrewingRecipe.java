// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.recipes;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import java.util.HashSet;
import java.util.Set;
import net.minecraftforge.common.brewing.IBrewingRecipe;

public enum BrewingRecipe implements IBrewingRecipe
{
    INSTANCE;
    
    public final Set<BSR> recipes;
    
    private BrewingRecipe() {
        this.recipes = new HashSet<BSR>();
    }
    
    public BSR addRecipe(final Ingredient input, final Ingredient ingredient, final ItemStack output) {
        final BSR r = new BSR();
        r.input = input;
        r.ingredient = ingredient;
        r.output = output;
        this.recipes.add(r);
        return r;
    }
    
    public boolean isInput(final ItemStack input) {
        for (final BSR r : this.recipes) {
            if (r.input.apply(input)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isIngredient(final ItemStack ingredient) {
        for (final BSR r : this.recipes) {
            if (r.ingredient.apply(ingredient)) {
                return true;
            }
        }
        return false;
    }
    
    public ItemStack getOutput(final ItemStack input, final ItemStack ingredient) {
        for (final BSR r : this.recipes) {
            if (r.input.apply(input) && r.ingredient.apply(ingredient)) {
                return r.output.func_77946_l();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static final class BSR
    {
        public Ingredient input;
        public Ingredient ingredient;
        public ItemStack output;
    }
}
