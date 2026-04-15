// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration.jei;

import mezz.jei.api.recipe.IStackHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Arrays;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.IJeiHelpers;
import com.jaquadro.minecraft.storagedrawers.core.recipe.TemplateRecipe;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class TemplateRecipeWrapper extends BlankRecipeWrapper implements IShapedCraftingRecipeWrapper
{
    private final TemplateRecipe recipe;
    private final IJeiHelpers helpers;
    
    public TemplateRecipeWrapper(final TemplateRecipe recipe, final IJeiHelpers helpers) {
        this.recipe = recipe;
        this.helpers = helpers;
    }
    
    public int getWidth() {
        return 3;
    }
    
    public int getHeight() {
        return 3;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final IStackHelper stackHelper = this.helpers.getStackHelper();
        final List<List<ItemStack>> inputs = stackHelper.expandRecipeItemStackInputs((List)Arrays.asList(this.recipe.getInput()));
        ingredients.setInputLists((Class)ItemStack.class, (List)inputs);
        final ItemStack recipeOutput = this.recipe.func_77571_b();
        if (recipeOutput != null) {
            ingredients.setOutput((Class)ItemStack.class, (Object)recipeOutput);
        }
    }
}
