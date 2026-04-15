// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.ISqueezerRecipe;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.recipes.ICentrifugeRecipe;
import forestry.api.recipes.RecipeManagers;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public final class ForestryRecipeUtil
{
    private ForestryRecipeUtil() {
    }
    
    public static void getCentrifugeOutputs(final ItemStack inputStack, final NonNullList<ItemStack> outputItems) {
        for (final ICentrifugeRecipe recipe : RecipeManagers.centrifugeManager.recipes()) {
            if (inputStack.func_77969_a(recipe.getInput())) {
                outputItems.addAll((Collection)recipe.getAllProducts().keySet());
            }
        }
    }
    
    public static void getSqueezerOutputs(final ItemStack inputStack, final NonNullList<ItemStack> outputItems) {
        for (final ISqueezerRecipe recipe : RecipeManagers.squeezerManager.recipes()) {
            if (matches(recipe, inputStack) && !recipe.getRemnants().func_190926_b()) {
                outputItems.add((Object)recipe.getRemnants());
            }
        }
    }
    
    public static void getSqueezerFluidOutputs(final ItemStack inputStack, final NonNullList<FluidStack> outputFluids) {
        for (final ISqueezerRecipe recipe : RecipeManagers.squeezerManager.recipes()) {
            if (matches(recipe, inputStack)) {
                outputFluids.add((Object)recipe.getFluidOutput());
            }
        }
    }
    
    private static boolean matches(final ISqueezerRecipe recipe, final ItemStack inputStack) {
        for (final ItemStack obj : recipe.getResources()) {
            if (inputStack.func_77969_a(obj)) {
                return true;
            }
        }
        return false;
    }
}
