// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.recipes;

import java.util.HashSet;
import binnie.core.api.IBinnieRecipe;
import net.minecraftforge.fml.common.Optional;
import binnie.extratrees.integration.jei.brewery.BreweryRecipeWrapper;
import java.util.Collection;
import binnie.extratrees.items.ExtraTreeItems;
import javax.annotation.Nullable;
import binnie.extratrees.api.recipes.IBreweryCrafting;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.IBreweryRecipe;
import java.util.Set;
import binnie.extratrees.api.recipes.IBreweryManager;

public class BreweryRecipeManager implements IBreweryManager
{
    private static final Set<IBreweryRecipe> recipes;
    
    public static boolean isValidGrain(final ItemStack itemstack) {
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            if (recipe.isGrain(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isValidYeast(final ItemStack itemstack) {
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            final ItemStack yeast = recipe.getYeast();
            if (yeast.func_77969_a(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    public static void getOutput(final FluidStack stack, final NonNullList<FluidStack> outputFluids) {
        final BreweryCrafting crafting = new BreweryCrafting(stack, ItemStack.field_190927_a, null, ItemStack.field_190927_a);
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            final FluidStack output = recipe.getOutput(crafting);
            if (output != null) {
                outputFluids.add((Object)output);
            }
        }
    }
    
    @Nullable
    public static FluidStack getOutput(final BreweryCrafting crafting) {
        if (crafting.getInputFluid() != null && !crafting.getYeast().func_190926_b()) {
            for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
                final FluidStack output = recipe.getOutput(crafting);
                if (output != null) {
                    return output;
                }
            }
        }
        return null;
    }
    
    @Nullable
    public static IBreweryRecipe getRecipe(final BreweryCrafting crafting) {
        if (crafting.getInputFluid() != null && !crafting.getYeast().func_190926_b()) {
            for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
                final FluidStack output = recipe.getOutput(crafting);
                if (output != null) {
                    return recipe;
                }
            }
        }
        return null;
    }
    
    public static boolean isValidIngredient(final ItemStack itemstack) {
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            if (recipe.isIngredient(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isValidInputLiquid(final FluidStack fluid) {
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            final FluidStack input = recipe.getInput();
            if (input.isFluidEqual(fluid)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isValidOutputLiquid(final FluidStack fluid) {
        for (final IBreweryRecipe recipe : BreweryRecipeManager.recipes) {
            final FluidStack output = recipe.getOutput();
            if (output.isFluidEqual(fluid)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void addRecipe(final FluidStack input, final FluidStack output) {
        this.addRecipe(input, output, ExtraTreeItems.YEAST.get(1));
    }
    
    @Override
    public void addRecipe(final FluidStack input, final FluidStack output, final ItemStack yeast) {
        BreweryRecipeManager.recipes.add(new BreweryRecipe(input, output, yeast));
    }
    
    @Override
    public void addGrainRecipe(final String grainOreName, final FluidStack output) {
        this.addGrainRecipe(grainOreName, output, null);
    }
    
    @Override
    public void addGrainRecipe(final String grainOreName, final FluidStack output, @Nullable final String ingredientOreName) {
        this.addGrainRecipe(grainOreName, output, ingredientOreName, ExtraTreeItems.YEAST.get(1));
    }
    
    @Override
    public void addGrainRecipe(final String grainOreName, final FluidStack output, @Nullable final String ingredientOreName, final ItemStack yeast) {
        BreweryRecipeManager.recipes.add(new BrewedGrainRecipe(output, grainOreName, ingredientOreName, yeast));
    }
    
    @Override
    public boolean addRecipe(final IBreweryRecipe recipe) {
        return BreweryRecipeManager.recipes.add(recipe);
    }
    
    @Override
    public boolean removeRecipe(final IBreweryRecipe recipe) {
        return BreweryRecipeManager.recipes.remove(recipe);
    }
    
    @Override
    public Collection<IBreweryRecipe> recipes() {
        return BreweryRecipeManager.recipes;
    }
    
    @Override
    public String toString() {
        return "Brewery";
    }
    
    @Optional.Method(modid = "jei")
    private Object getWrapper(final IBreweryRecipe recipe) {
        return new BreweryRecipeWrapper(recipe);
    }
    
    static {
        recipes = new HashSet<IBreweryRecipe>();
    }
}
