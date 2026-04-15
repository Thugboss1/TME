// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.fusioncrafting;

import java.util.ArrayList;
import java.util.List;

public class FusionRecipeAPI
{
    public static FusionRegistry registry;
    
    public static void addRecipe(final IFusionRecipe recipe) {
        if (FusionRecipeAPI.registry != null) {
            FusionRecipeAPI.registry.add(recipe);
        }
    }
    
    public static void removeRecipe(final IFusionRecipe recipe) {
        if (FusionRecipeAPI.registry != null) {
            FusionRecipeAPI.registry.remove(recipe);
        }
    }
    
    public static List<IFusionRecipe> getRecipes() {
        if (FusionRecipeAPI.registry != null) {
            return FusionRecipeAPI.registry.getRecipes();
        }
        return new ArrayList<IFusionRecipe>();
    }
    
    static {
        FusionRecipeAPI.registry = null;
    }
}
