// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.extractor;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.Arrays;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class ExtractorRecipeCategory implements IRecipeCategory<ExtractorRecipeWrapper>
{
    public static String UID;
    private IGuiHelper guiHelper;
    private IDrawable tankOverlay;
    
    public ExtractorRecipeCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
        this.tankOverlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return ExtractorRecipeCategory.UID;
    }
    
    public String getTitle() {
        return "Tree Fluid Extractor";
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 27, 76, 50, 0, 0, 0, 74);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ExtractorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(0, true, 0, 16);
        final IGuiFluidStackGroup guiFluidStackGroup = recipeLayout.getFluidStacks();
        guiFluidStackGroup.init(1, false, 57, 1, 12, 48, Math.max(50, ingredients.getOutputs((Class)FluidStack.class).get(0).get(0).amount), false, this.tankOverlay);
        guiItemStackGroup.set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        guiFluidStackGroup.set(1, (List)ingredients.getOutputs((Class)FluidStack.class).get(0));
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (mouseX >= 18 && mouseX <= 58) {
            return Arrays.asList("Production rate");
        }
        if (mouseX >= 78 && mouseX <= 120 && mouseY >= 25 && mouseY <= 45) {
            return Arrays.asList("Average numbers aren't real numbers");
        }
        return new ArrayList<String>();
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    static {
        ExtractorRecipeCategory.UID = "EXTRACTOR_RECIPE";
    }
}
