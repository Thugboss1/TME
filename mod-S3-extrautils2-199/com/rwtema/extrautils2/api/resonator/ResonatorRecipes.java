// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.resonator;

import net.minecraft.item.ItemStack;
import java.util.function.Function;

public class ResonatorRecipes
{
    public static Function<IResonatorRecipe, Boolean> registerRecipe;
    public static Function<ItemStack, IResonatorRecipe> removeRecipe;
    
    static {
        ResonatorRecipes.registerRecipe = (Function<IResonatorRecipe, Boolean>)(s -> false);
        ResonatorRecipes.removeRecipe = (Function<ItemStack, IResonatorRecipe>)(s -> null);
    }
}
