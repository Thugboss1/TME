// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.laser;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.ArrayList;
import mezz.jei.api.gui.IGuiItemStackGroup;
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

public class LaserRecipeCategory implements IRecipeCategory<LaserRecipeWrapper>
{
    private IGuiHelper guiHelper;
    
    public LaserRecipeCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
    }
    
    public String getUid() {
        return "laser_category";
    }
    
    public String getTitle() {
        return "Laser";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 0, 82, 26, 0, 60, 35, 35);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final LaserRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(0, true, 35, 4);
        guiItemStackGroup.init(1, false, 95, 4);
        guiItemStackGroup.set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        guiItemStackGroup.set(1, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return new ArrayList<String>();
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
}
