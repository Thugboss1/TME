// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class OreFermenterCategory implements IRecipeCategory<OreFermenterWrapper>
{
    public final IGuiHelper helper;
    private IDrawable tankOverlay;
    
    public OreFermenterCategory(final IGuiHelper helper) {
        this.helper = helper;
        this.tankOverlay = (IDrawable)helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return "ORE_FERMENTER";
    }
    
    public String getTitle() {
        return BlockRegistry.oreFermenterBlock.func_149732_F();
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 4, 129, 66, 50);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final OreFermenterWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getFluidStacks().init(0, true, 1, 1, 12, 48, 10, true, this.tankOverlay);
        recipeLayout.getFluidStacks().set(0, (List)ingredients.getInputs((Class)FluidStack.class).get(0));
        recipeLayout.getFluidStacks().init(1, false, 53, 1, 12, 48, 10, true, this.tankOverlay);
        recipeLayout.getFluidStacks().set(1, (List)ingredients.getOutputs((Class)FluidStack.class).get(0));
    }
}
