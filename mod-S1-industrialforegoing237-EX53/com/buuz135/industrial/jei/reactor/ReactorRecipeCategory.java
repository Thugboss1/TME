// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.reactor;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.ArrayList;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class ReactorRecipeCategory implements IRecipeCategory<ReactorRecipeWrapper>
{
    private IGuiHelper guiHelper;
    private IDrawable tankOverlay;
    private String title;
    
    public ReactorRecipeCategory(final IGuiHelper guiHelper, final String title) {
        this.guiHelper = guiHelper;
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
        this.title = title;
    }
    
    public String getUid() {
        return this.title.toLowerCase().replaceAll(" ", "_");
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 27, 82, 50);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ReactorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(0, true, 0, 16);
        final IGuiFluidStackGroup guiFluidStackGroup = recipeLayout.getFluidStacks();
        guiFluidStackGroup.init(1, false, 57, 1, 12, 48, 200, false, this.tankOverlay);
        guiItemStackGroup.set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        guiFluidStackGroup.set(1, (List)ingredients.getOutputs((Class)FluidStack.class).get(0));
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return new ArrayList<String>();
    }
}
