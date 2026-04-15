// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.sludge;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.ArrayList;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class SludgeRefinerRecipeCategory implements IRecipeCategory<SludgeRefinerRecipeWrapper>
{
    private IGuiHelper guiHelper;
    private IDrawable tankOverlay;
    
    public SludgeRefinerRecipeCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return "sludge_refiner_category";
    }
    
    public String getTitle() {
        return "Sludge Refiner";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 78, 81, 50, 0, 16, 0, 0);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final SludgeRefinerRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiFluidStackGroup guiFluidStackGroup = recipeLayout.getFluidStacks();
        guiFluidStackGroup.init(0, true, 5, 1, 12, 48, 8000, false, this.tankOverlay);
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(1, false, 59, 17);
        guiFluidStackGroup.set(0, (List)ingredients.getInputs((Class)FluidStack.class).get(0));
        guiItemStackGroup.set(1, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return new ArrayList<String>();
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
}
