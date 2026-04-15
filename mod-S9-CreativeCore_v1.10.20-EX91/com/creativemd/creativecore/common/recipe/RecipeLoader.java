// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.recipe;

import java.lang.reflect.Method;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.IRecipe;

public class RecipeLoader
{
    public static int[] getRecipeDimensions(final IRecipe recipe) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                if (recipe.func_194133_a(i, j)) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { 3, 3 };
    }
    
    public static Object[] getInput(final IRecipe recipe, final boolean vanillaOnly) {
        if (recipe instanceof IRecipeInfo) {
            return ((IRecipeInfo)recipe).getInput();
        }
        if (recipe instanceof ShapedRecipes) {
            return ((ShapedRecipes)recipe).field_77574_d.toArray();
        }
        if (recipe instanceof ShapedOreRecipe) {
            return ((ShapedOreRecipe)recipe).func_192400_c().toArray();
        }
        if (recipe instanceof ShapelessRecipes) {
            return ((ShapelessRecipes)recipe).field_77579_b.toArray();
        }
        if (recipe instanceof ShapelessOreRecipe) {
            return ((ShapelessOreRecipe)recipe).func_192400_c().toArray();
        }
        return null;
    }
    
    public static Object[] getInput(final IRecipe recipe) {
        return getInput(recipe, false);
    }
    
    public static int getWidth(final IRecipe recipe) {
        try {
            final Method m = recipe.getClass().getMethod("getWidth", (Class<?>[])new Class[0]);
            if (m != null) {
                return (int)m.invoke(recipe, new Object[0]);
            }
        }
        catch (final Exception ex) {}
        try {
            return (int)ReflectionHelper.getPrivateValue((Class)recipe.getClass(), (Object)recipe, new String[] { "width" });
        }
        catch (final Exception ex2) {
            if (recipe instanceof IRecipeInfo) {
                return ((IRecipeInfo)recipe).getWidth();
            }
            if (recipe instanceof ShapedRecipes) {
                return ((ShapedRecipes)recipe).field_77576_b;
            }
            return 3;
        }
    }
}
