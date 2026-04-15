// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import appeng.api.features.IInscriberRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

class InscriberRecipeWrapper implements IRecipeWrapper
{
    private final IInscriberRecipe recipe;
    
    public InscriberRecipeWrapper(final IInscriberRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> inputSlots = new ArrayList<List<ItemStack>>(3);
        inputSlots.add(Collections.singletonList(this.recipe.getTopOptional().orElse(ItemStack.field_190927_a)));
        inputSlots.add(this.recipe.getInputs());
        inputSlots.add(Collections.singletonList(this.recipe.getBottomOptional().orElse(ItemStack.field_190927_a)));
        ingredients.setInputLists((Class)ItemStack.class, (List)inputSlots);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.recipe.getOutput());
    }
}
