// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.manual;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class ManualCategory implements IRecipeCategory<ManualWrapper>
{
    private final IDrawable drawable;
    
    public ManualCategory(final IGuiHelper helper) {
        this.drawable = (IDrawable)helper.createBlankDrawable(160, 125);
    }
    
    public String getUid() {
        return "if_manual_category";
    }
    
    public String getTitle() {
        return "Industrial Foregoing's Manual";
    }
    
    public String getModName() {
        return "industrialforegoing";
    }
    
    public IDrawable getBackground() {
        return this.drawable;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ManualWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 70, 0);
        recipeLayout.getItemStacks().set(0, recipeWrapper.getEntry().getDisplay());
    }
}
