// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.category;

import org.lwjgl.opengl.GL11;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.Aspect;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRenderer;
import com.buuz135.thaumicjei.ingredient.AspectIngredientRender;
import mezz.jei.api.recipe.IIngredientType;
import com.buuz135.thaumicjei.ThaumcraftJEIPlugin;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;

public class AspectCompoundCategory implements IRecipeCategory<AspectCompoundWrapper>
{
    public static final String UUID = "THAUMCRAFT_ASPECT_COMPOUND";
    private final IGuiHelper helper;
    
    public AspectCompoundCategory(final IGuiHelper helper) {
        this.helper = helper;
    }
    
    public String getUid() {
        return "THAUMCRAFT_ASPECT_COMPOUND";
    }
    
    public String getTitle() {
        return I18n.func_135052_a("thaumicjei.category.aspect_compound.title", new Object[0]);
    }
    
    public String getModName() {
        return "ThaumicJEI";
    }
    
    public IDrawable getBackground() {
        return (IDrawable)this.helper.createBlankDrawable(108, 24);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "+", 32, 6, 0);
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "=", 68, 6, 0);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AspectCompoundWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(0, false, (IIngredientRenderer)new AspectIngredientRender(), 82, 2, 16, 16, 0, 0);
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(0, (List)ingredients.getOutputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).get(0));
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(1, true, (IIngredientRenderer)new AspectIngredientRender(), 8, 2, 16, 16, 0, 0);
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).init(2, true, (IIngredientRenderer)new AspectIngredientRender(), 46, 2, 16, 16, 0, 0);
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(1, (List)ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).get(0));
        recipeLayout.getIngredientsGroup((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).set(2, (List)ingredients.getInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST).get(1));
    }
    
    public static class AspectCompoundWrapper implements IRecipeWrapper
    {
        private final Aspect aspect;
        
        public AspectCompoundWrapper(final Aspect aspect) {
            this.aspect = aspect;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setOutput((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (Object)new AspectList().add(this.aspect, 1));
            ingredients.setInputs((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (List)Arrays.stream(this.aspect.getComponents()).map(aspect1 -> new AspectList().add(aspect1, 1)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        
        public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glScaled(0.5, 0.5, 0.5);
            String name = TextFormatting.DARK_GRAY + "" + this.aspect.getName();
            minecraft.field_71466_p.func_78276_b(name, 181 - minecraft.field_71466_p.func_78256_a(name) / 2, 36, 0);
            name = TextFormatting.DARK_GRAY + "" + this.aspect.getComponents()[0].getName();
            minecraft.field_71466_p.func_78276_b(name, 32 - minecraft.field_71466_p.func_78256_a(name) / 2, 36, 0);
            name = TextFormatting.DARK_GRAY + "" + this.aspect.getComponents()[1].getName();
            minecraft.field_71466_p.func_78276_b(name, 109 - minecraft.field_71466_p.func_78256_a(name) / 2, 36, 0);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }
    }
}
