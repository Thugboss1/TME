// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.IStillRecipe;
import java.util.Set;
import forestry.api.recipes.IStillManager;

public class StillRecipeManager implements IStillManager
{
    private static final Set<IStillRecipe> recipes;
    public static final Set<Fluid> recipeFluidInputs;
    public static final Set<Fluid> recipeFluidOutputs;
    
    @Override
    public void addRecipe(final int timePerUnit, final FluidStack input, final FluidStack output) {
        final IStillRecipe recipe = new StillRecipe(timePerUnit, input, output);
        this.addRecipe(recipe);
    }
    
    @Nullable
    public static IStillRecipe findMatchingRecipe(@Nullable final FluidStack item) {
        if (item == null) {
            return null;
        }
        for (final IStillRecipe recipe : StillRecipeManager.recipes) {
            if (matches(recipe, item)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static boolean matches(@Nullable final IStillRecipe recipe, @Nullable final FluidStack item) {
        return recipe != null && item != null && item.containsFluid(recipe.getInput());
    }
    
    @Override
    public boolean addRecipe(final IStillRecipe recipe) {
        final FluidStack input = recipe.getInput();
        StillRecipeManager.recipeFluidInputs.add(input.getFluid());
        final FluidStack output = recipe.getOutput();
        StillRecipeManager.recipeFluidOutputs.add(output.getFluid());
        return StillRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IStillRecipe recipe) {
        final FluidStack input = recipe.getInput();
        StillRecipeManager.recipeFluidInputs.remove(input.getFluid());
        final FluidStack output = recipe.getOutput();
        StillRecipeManager.recipeFluidOutputs.remove(output.getFluid());
        return StillRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<IStillRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends IStillRecipe>)StillRecipeManager.recipes);
    }
    
    static {
        recipes = new HashSet<IStillRecipe>();
        recipeFluidInputs = new HashSet<Fluid>();
        recipeFluidOutputs = new HashSet<Fluid>();
    }
}
