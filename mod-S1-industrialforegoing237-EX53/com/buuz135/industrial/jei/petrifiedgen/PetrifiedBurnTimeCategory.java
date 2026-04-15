// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.petrifiedgen;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class PetrifiedBurnTimeCategory implements IRecipeCategory<PetrifiedBurnTimeWrapper>
{
    private IGuiHelper guiHelper;
    
    public PetrifiedBurnTimeCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
    }
    
    public String getUid() {
        return "petrified_burn_time";
    }
    
    public String getTitle() {
        return "Petrified Generator Burn Time";
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("minecraft", "textures/gui/container/furnace.png"), 55, 52, 18, 18, 3, 3, 0, 120);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PetrifiedBurnTimeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 0, 3);
        guiItemStacks.set(ingredients);
    }
}
