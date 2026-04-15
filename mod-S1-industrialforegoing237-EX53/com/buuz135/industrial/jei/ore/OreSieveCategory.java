// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class OreSieveCategory implements IRecipeCategory<OreSieveWrapper>
{
    public final IGuiHelper helper;
    private IDrawable tankOverlay;
    
    public OreSieveCategory(final IGuiHelper helper) {
        this.helper = helper;
        this.tankOverlay = (IDrawable)helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 1, 207, 12, 48);
    }
    
    public String getUid() {
        return "ORE_SIEVE";
    }
    
    public String getTitle() {
        return BlockRegistry.oreSieveBlock.func_149732_F();
    }
    
    public String getModName() {
        return "Industrial Foregoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 4, 78, 77, 50);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final OreSieveWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getFluidStacks().init(0, true, 1, 1, 12, 48, 300, true, this.tankOverlay);
        recipeLayout.getFluidStacks().set(0, (List)ingredients.getInputs((Class)FluidStack.class).get(0));
        recipeLayout.getItemStacks().init(1, false, 55, 17);
        recipeLayout.getItemStacks().set(1, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
        recipeLayout.getItemStacks().init(2, true, 25, 33);
        recipeLayout.getItemStacks().set(2, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
    }
    
    public void drawExtras(final Minecraft minecraft) {
        Minecraft.func_71410_x().field_71462_r.func_73729_b(25, 33, 0, 4, 18, 18);
    }
}
