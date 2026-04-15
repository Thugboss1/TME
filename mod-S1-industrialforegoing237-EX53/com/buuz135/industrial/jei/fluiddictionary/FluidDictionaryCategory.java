// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.fluiddictionary;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class FluidDictionaryCategory implements IRecipeCategory<FluidDictionaryWrapper>
{
    private final IGuiHelper guiHelper;
    private IDrawable tankOverlay;
    
    public FluidDictionaryCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return "fluid_dictionary";
    }
    
    public String getTitle() {
        return "Fluid Dictionary Conversion";
    }
    
    public String getModName() {
        return "industrialforegoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 129, 70, 50);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FluidDictionaryWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiFluidStackGroup fluidStackGroup = recipeLayout.getFluidStacks();
        fluidStackGroup.init(0, true, 5, 1, 12, 48, 1000, false, this.tankOverlay);
        fluidStackGroup.init(1, false, 57, 1, 12, 48, 1000, false, this.tankOverlay);
        fluidStackGroup.set(0, (List)ingredients.getInputs((Class)FluidStack.class).get(0));
        fluidStackGroup.set(1, (List)ingredients.getOutputs((Class)FluidStack.class).get(0));
    }
}
