// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.category;

import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRenderer;
import com.buuz135.thaumicjei.ingredient.AspectIngredientRender;
import mezz.jei.api.recipe.IIngredientType;
import com.buuz135.thaumicjei.ThaumcraftJEIPlugin;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import com.buuz135.thaumicjei.drawable.AlphaDrawable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.recipe.IRecipeCategory;

public class AspectFromItemStackCategory implements IRecipeCategory<AspectFromItemStackWrapper>
{
    public static final String UUID = "THAUMCRAFT_ASPECT_FROM_ITEMSTACK";
    
    public String getUid() {
        return "THAUMCRAFT_ASPECT_FROM_ITEMSTACK";
    }
    
    public String getTitle() {
        return I18n.func_135052_a("thaumicjei.category.aspect_from_itemstack.title", new Object[0]);
    }
    
    public String getModName() {
        return "ThaumicJEI";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)new AlphaDrawable(new ResourceLocation("thaumcraft", "textures/gui/gui_researchbook_overlay.png"), 40, 6, 32, 32, 0, 77, 72, 72);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71446_o.func_110577_a(new ResourceLocation("thaumicjei", "textures/gui/gui.png"));
        GL11.glEnable(3042);
        Gui.func_146110_a(6, 31, 0.0f, 0.0f, 163, 74, 256.0f, 256.0f);
        GL11.glDisable(3042);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AspectFromItemStackWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(0, false, (IIngredientRenderer)new AspectIngredientRender(), 80, 8, 16, 16, 0, 0);
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(0, (List)ingredients.getOutputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).get(0));
        int slot = 0;
        final int row = 9;
        for (final List<ItemStack> stacks : ingredients.getInputs(VanillaTypes.ITEM)) {
            recipeLayout.getItemStacks().init(slot + 1, true, slot % row * 18 - 54 - 21 + 81, slot / row * 18 + 32);
            recipeLayout.getItemStacks().set(slot + 1, (List)stacks);
            ++slot;
        }
    }
    
    public static class AspectFromItemStackWrapper implements IRecipeWrapper
    {
        private final AspectList aspect;
        private final List<ItemStack> stacks;
        
        public AspectFromItemStackWrapper(final AspectList aspect, final List<ItemStack> stacks) {
            this.aspect = aspect;
            this.stacks = stacks;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setOutput((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (Object)this.aspect);
            ingredients.setInputs(VanillaTypes.ITEM, (List)this.stacks);
        }
    }
}
