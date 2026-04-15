// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.brewery;

import net.minecraftforge.fluids.FluidStack;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import binnie.extratrees.api.recipes.IBreweryRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BreweryRecipeWrapper implements IRecipeWrapper
{
    private final IBreweryRecipe recipe;
    
    public BreweryRecipeWrapper(final IBreweryRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = new ArrayList<List<ItemStack>>();
        inputs.add(this.recipe.getIngredients());
        inputs.add(this.recipe.getGrains());
        inputs.add(Collections.singletonList(this.recipe.getYeast()));
        ingredients.setInputLists((Class)ItemStack.class, (List)inputs);
        ingredients.setInput((Class)FluidStack.class, (Object)this.recipe.getInput());
        ingredients.setOutput((Class)FluidStack.class, (Object)this.recipe.getOutput());
    }
}
