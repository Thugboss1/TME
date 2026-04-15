// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.still;

import java.util.List;
import java.util.Collections;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.recipes.IStillRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class StillRecipeWrapper extends ForestryRecipeWrapper<IStillRecipe>
{
    public StillRecipeWrapper(final IStillRecipe recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.FLUID, (List)Collections.singletonList(this.getRecipe().getInput()));
        ingredients.setOutput(VanillaTypes.FLUID, (Object)this.getRecipe().getOutput());
    }
}
