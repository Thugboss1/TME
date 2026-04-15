// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.stonework;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class StoneWorkCategory implements IRecipeCategory<StoneWorkWrapper>
{
    private final IGuiHelper helper;
    
    public StoneWorkCategory(final IGuiHelper helper) {
        this.helper = helper;
    }
    
    public String getUid() {
        return "stone_work_factory";
    }
    
    public String getTitle() {
        return "Material StoneWork Factory";
    }
    
    public String getModName() {
        return "industrialforegoing";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.helper.createDrawable(new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 94, 0, 160, 26);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final StoneWorkWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 0, 4);
        recipeLayout.getItemStacks().set(0, new ItemStack(Blocks.field_150347_e));
        recipeLayout.getItemStacks().init(1, false, 138, 4);
        recipeLayout.getItemStacks().set(1, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
    }
}
