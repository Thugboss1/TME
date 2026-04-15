// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fermenter;

import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IVariableFermentable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import forestry.api.fuels.FermenterFuel;
import forestry.api.fuels.FuelManager;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import forestry.api.recipes.IFermenterRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class FermenterRecipeWrapper extends ForestryRecipeWrapper<IFermenterRecipe>
{
    private final ItemStack fermentable;
    
    public FermenterRecipeWrapper(final IFermenterRecipe recipe, final ItemStack fermentable) {
        super(recipe);
        this.fermentable = fermentable;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> fuelInputs = new ArrayList<ItemStack>();
        for (final FermenterFuel fuel : FuelManager.fermenterFuel.values()) {
            fuelInputs.add(fuel.getItem());
        }
        ingredients.setInputLists(VanillaTypes.ITEM, (List)Arrays.asList(Collections.singletonList(this.fermentable), fuelInputs));
        final FluidStack fluidInput = this.getRecipe().getFluidResource().copy();
        fluidInput.amount = this.getRecipe().getFermentationValue();
        ingredients.setInput(VanillaTypes.FLUID, (Object)fluidInput);
        int amount = Math.round(this.getRecipe().getFermentationValue() * this.getRecipe().getModifier());
        if (this.fermentable.func_77973_b() instanceof IVariableFermentable) {
            amount *= (int)((IVariableFermentable)this.fermentable.func_77973_b()).getFermentationModifier(this.fermentable);
        }
        final FluidStack fluidOutput = new FluidStack(this.getRecipe().getOutput(), amount);
        ingredients.setOutput(VanillaTypes.FLUID, (Object)fluidOutput);
    }
}
