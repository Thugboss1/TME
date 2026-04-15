// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.centrifuge;

import net.minecraft.item.ItemStack;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.recipes.ICentrifugeRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class CentrifugeRecipeWrapper extends ForestryRecipeWrapper<ICentrifugeRecipe>
{
    public CentrifugeRecipeWrapper(final ICentrifugeRecipe recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final ICentrifugeRecipe recipe = this.getRecipe();
        ingredients.setInputs(VanillaTypes.ITEM, (List)Collections.singletonList(recipe.getInput()));
        final Set<ItemStack> outputs = recipe.getAllProducts().keySet();
        ingredients.setOutputs(VanillaTypes.ITEM, (List)new ArrayList(outputs));
    }
}
