// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import com.jaquadro.minecraft.storagedrawers.core.recipe.TemplateRecipe;
import mezz.jei.api.recipe.IRecipeHandler;

public class TemplateRecipeHandler implements IRecipeHandler<TemplateRecipe>
{
    private final TemplateRecipeWrapper wrapper;
    
    public TemplateRecipeHandler(final TemplateRecipeWrapper wrapper) {
        this.wrapper = wrapper;
    }
    
    public Class getRecipeClass() {
        return TemplateRecipe.class;
    }
    
    public String getRecipeCategoryUid(final TemplateRecipe recipe) {
        return "minecraft.crafting";
    }
    
    public IRecipeWrapper getRecipeWrapper(final TemplateRecipe recipe) {
        return (IRecipeWrapper)this.wrapper;
    }
    
    public boolean isRecipeValid(final TemplateRecipe recipe) {
        return recipe.func_77571_b() != null;
    }
}
