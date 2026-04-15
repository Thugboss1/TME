// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import java.util.HashSet;
import java.util.TreeSet;
import forestry.api.recipes.IForestryRecipe;
import java.util.Collection;
import java.util.Collections;
import forestry.core.utils.ItemStackUtil;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import forestry.api.recipes.IFermenterRecipe;
import java.util.Set;
import forestry.api.recipes.IFermenterManager;

public class FermenterRecipeManager implements IFermenterManager
{
    private static final Set<IFermenterRecipe> recipes;
    public static final Set<Fluid> recipeFluidInputs;
    public static final Set<Fluid> recipeFluidOutputs;
    
    @Override
    public void addRecipe(final ItemStack resource, final int fermentationValue, final float modifier, final FluidStack output, final FluidStack liquid) {
        final IFermenterRecipe recipe = new FermenterRecipe(resource, fermentationValue, modifier, output.getFluid(), liquid);
        this.addRecipe(recipe);
    }
    
    @Override
    public void addRecipe(final ItemStack resource, final int fermentationValue, final float modifier, final FluidStack output) {
        this.addRecipe(resource, fermentationValue, modifier, output, new FluidStack(FluidRegistry.WATER, 1000));
    }
    
    @Override
    public void addRecipe(final String resourceOreName, final int fermentationValue, final float modifier, final FluidStack output, final FluidStack liquid) {
        final IFermenterRecipe recipe = new FermenterRecipe(resourceOreName, fermentationValue, modifier, output.getFluid(), liquid);
        this.addRecipe(recipe);
    }
    
    @Override
    public void addRecipe(final String resourceOreName, final int fermentationValue, final float modifier, final FluidStack output) {
        this.addRecipe(resourceOreName, fermentationValue, modifier, output, new FluidStack(FluidRegistry.WATER, 1000));
    }
    
    @Nullable
    public static IFermenterRecipe findMatchingRecipe(final ItemStack res, final FluidStack liqu) {
        if (res.func_190926_b()) {
            return null;
        }
        for (final IFermenterRecipe recipe : FermenterRecipeManager.recipes) {
            if (matches(recipe, res, liqu)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static boolean matches(final IFermenterRecipe recipe, final ItemStack res, final FluidStack liqu) {
        final ItemStack resource = recipe.getResource();
        if (!ItemStackUtil.isCraftingEquivalent(resource, res, recipe.getResourceOreName(), false)) {
            return false;
        }
        final FluidStack fluid = recipe.getFluidResource();
        return liqu.isFluidEqual(fluid);
    }
    
    public static boolean isResource(final ItemStack resource) {
        if (resource.func_190926_b()) {
            return false;
        }
        for (final IFermenterRecipe recipe : FermenterRecipeManager.recipes) {
            if (ItemStackUtil.isCraftingEquivalent(recipe.getResource(), resource, recipe.getResourceOreName(), false)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean addRecipe(final IFermenterRecipe recipe) {
        final FluidStack liquid = recipe.getFluidResource();
        FermenterRecipeManager.recipeFluidInputs.add(liquid.getFluid());
        final Fluid output = recipe.getOutput();
        FermenterRecipeManager.recipeFluidOutputs.add(output);
        return FermenterRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IFermenterRecipe recipe) {
        final FluidStack liquid = recipe.getFluidResource();
        FermenterRecipeManager.recipeFluidInputs.remove(liquid.getFluid());
        final Fluid output = recipe.getOutput();
        FermenterRecipeManager.recipeFluidOutputs.remove(output);
        return FermenterRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Set<IFermenterRecipe> recipes() {
        return Collections.unmodifiableSet((Set<? extends IFermenterRecipe>)FermenterRecipeManager.recipes);
    }
    
    static {
        recipes = new TreeSet<IFermenterRecipe>();
        recipeFluidInputs = new HashSet<Fluid>();
        recipeFluidOutputs = new HashSet<Fluid>();
    }
}
