// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import com.blamejared.mtlib.helpers.LogHelper;
import java.util.Iterator;
import com.blamejared.mtlib.helpers.StackHelper;
import com.blamejared.mtlib.helpers.InputHelper;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import crafttweaker.api.item.IIngredient;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;

public class BaseCraftingRemoval extends BaseListRemoval<IRecipe>
{
    public BaseCraftingRemoval(final String name, final List<IRecipe> list, final List<IRecipe> recipes) {
        super(name, list, recipes);
    }
    
    public static List<IRecipe> getRecipes(final List<IRecipe> list, final IIngredient ingredient) {
        final List<IRecipe> recipes = new LinkedList<IRecipe>();
        for (final IRecipe r : list) {
            if (r != null && r.func_77571_b() != ItemStack.field_190927_a && StackHelper.matches(ingredient, InputHelper.toIItemStack(r.func_77571_b()))) {
                recipes.add(r);
            }
        }
        return recipes;
    }
    
    public String getRecipeInfo(final IRecipe recipe) {
        return LogHelper.getStackDescription(recipe.func_77571_b());
    }
}
