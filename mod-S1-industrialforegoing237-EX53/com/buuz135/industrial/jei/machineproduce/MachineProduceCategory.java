// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.machineproduce;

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

public class MachineProduceCategory implements IRecipeCategory<MachineProduceWrapper>
{
    private IGuiHelper guiHelper;
    
    public MachineProduceCategory(final IGuiHelper guiHelper) {
        this.guiHelper = guiHelper;
    }
    
    public String getUid() {
        return "machine_produce_category";
    }
    
    public String getTitle() {
        return "Machine Outputs";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.guiHelper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 0, 0, 82, 26);
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final MachineProduceWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(0, true, 0, 4);
        guiItemStackGroup.init(1, false, 60, 4);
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
