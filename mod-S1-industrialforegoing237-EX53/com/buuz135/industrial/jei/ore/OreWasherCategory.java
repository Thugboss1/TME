// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class OreWasherCategory implements IRecipeCategory<OreWasherWrapper>
{
    public static String ID;
    private final IGuiHelper helper;
    private IDrawable tankOverlay;
    
    public OreWasherCategory(final IGuiHelper helper) {
        this.helper = helper;
        this.tankOverlay = (IDrawable)helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return OreWasherCategory.ID;
    }
    
    public String getTitle() {
        return BlockRegistry.oreWasherBlock.func_149732_F();
    }
    
    public String getModName() {
        return "industrialforegoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 142, 29, 112, 50);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final OreWasherWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 0, 15);
        recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        recipeLayout.getFluidStacks().init(0, true, 47, 1, 12, 48, 1000, true, this.tankOverlay);
        recipeLayout.getFluidStacks().set(0, (List)ingredients.getInputs((Class)FluidStack.class).get(0));
        recipeLayout.getFluidStacks().init(1, false, 99, 1, 12, 48, 1000, true, this.tankOverlay);
        recipeLayout.getFluidStacks().set(1, (List)ingredients.getOutputs((Class)FluidStack.class).get(0));
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    static {
        OreWasherCategory.ID = "ORE_WASHER";
    }
}
