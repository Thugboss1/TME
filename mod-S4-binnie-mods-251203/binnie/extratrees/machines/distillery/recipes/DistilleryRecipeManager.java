// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.distillery.recipes;

import java.util.HashMap;
import java.util.ArrayList;
import binnie.core.api.IBinnieRecipe;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IDistilleryRecipe;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import java.util.List;
import binnie.extratrees.api.recipes.IDistilleryManager;

public class DistilleryRecipeManager implements IDistilleryManager
{
    private static final int LEVELS = 3;
    private static final List<Map<Fluid, IDistilleryRecipe>> recipes;
    private static final List<IDistilleryRecipe> recipeList;
    
    @Nullable
    public static FluidStack getOutput(@Nullable final FluidStack fluid, final int level) {
        if (fluid != null) {
            final Map<Fluid, IDistilleryRecipe> recipesForLevel = DistilleryRecipeManager.recipes.get(level);
            final IDistilleryRecipe recipe = recipesForLevel.get(fluid.getFluid());
            if (recipe != null) {
                return recipe.getOutput().copy();
            }
        }
        return null;
    }
    
    public static boolean isValidInputLiquid(final FluidStack fluid) {
        for (int i = 0; i < 3; ++i) {
            final Map<Fluid, IDistilleryRecipe> recipesForLevel = DistilleryRecipeManager.recipes.get(i);
            final IDistilleryRecipe recipe = recipesForLevel.get(fluid.getFluid());
            if (recipe != null) {
                if (recipe.getInput().isFluidEqual(fluid)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isValidOutputLiquid(final FluidStack fluid) {
        for (int i = 0; i < 3; ++i) {
            final Map<Fluid, IDistilleryRecipe> recipesForLevel = DistilleryRecipeManager.recipes.get(i);
            for (final IDistilleryRecipe recipe : recipesForLevel.values()) {
                if (recipe.getOutput().isFluidEqual(fluid)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean addRecipe(final IDistilleryRecipe recipe) {
        final Fluid input = recipe.getInput().getFluid();
        DistilleryRecipeManager.recipes.get(recipe.getLevel()).put(input, recipe);
        DistilleryRecipeManager.recipeList.add(recipe);
        return true;
    }
    
    @Override
    public boolean removeRecipe(final IDistilleryRecipe recipe) {
        final Fluid input = recipe.getInput().getFluid();
        final Map<Fluid, IDistilleryRecipe> recipeMap = DistilleryRecipeManager.recipes.get(recipe.getLevel());
        return recipeMap.remove(input, recipe) && DistilleryRecipeManager.recipeList.remove(recipe);
    }
    
    @Override
    public void addRecipe(final FluidStack input, final FluidStack output, final int level) {
        this.addRecipe((IDistilleryRecipe)new DistilleryRecipe(input, output, level));
    }
    
    @Override
    public Collection<IDistilleryRecipe> recipes(final int level) {
        final Map<Fluid, IDistilleryRecipe> recipesForLevel = DistilleryRecipeManager.recipes.get(level);
        return Collections.unmodifiableCollection((Collection<? extends IDistilleryRecipe>)recipesForLevel.values());
    }
    
    @Override
    public Collection<IDistilleryRecipe> recipes() {
        return DistilleryRecipeManager.recipeList;
    }
    
    static {
        recipes = new ArrayList<Map<Fluid, IDistilleryRecipe>>();
        recipeList = new ArrayList<IDistilleryRecipe>();
        for (int i = 0; i < 3; ++i) {
            DistilleryRecipeManager.recipes.add(new HashMap<Fluid, IDistilleryRecipe>());
        }
    }
}
