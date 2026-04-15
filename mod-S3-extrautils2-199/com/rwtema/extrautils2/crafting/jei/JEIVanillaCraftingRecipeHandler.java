// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import mezz.jei.api.ingredients.IIngredients;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.BlankRecipeWrapper;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import mezz.jei.api.recipe.IRecipeHandler;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.api.recipes.IRecipeInfoWrapper;

public class JEIVanillaCraftingRecipeHandler<T extends IRecipeInfoWrapper<? extends IRecipe>> implements IRecipeHandler<T>
{
    final Class<T> clazz;
    
    public JEIVanillaCraftingRecipeHandler(final Class<T> clazz) {
        this.clazz = clazz;
    }
    
    @Nonnull
    public Class<T> getRecipeClass() {
        return this.clazz;
    }
    
    @Nonnull
    public String getRecipeCategoryUid() {
        return "minecraft.crafting";
    }
    
    @Nonnull
    public String getRecipeCategoryUid(@Nonnull final T recipe) {
        return "minecraft.crafting";
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final T recipe) {
        final int[] dimensions = recipe.getDimensions();
        if (dimensions != null) {
            return (IRecipeWrapper)new MyIShapedCraftingRecipeWrapper(recipe, dimensions[0], dimensions[1]);
        }
        return (IRecipeWrapper)new MyICraftingRecipeWrapper(recipe);
    }
    
    public void drawInfo(final T recipe, final ICraftingRecipeWrapper iCraftingRecipeWrapper, final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final String info = recipe.info();
        if (info != null) {
            minecraft.field_71466_p.func_78276_b(info, 60, 10, Color.black.getRGB());
        }
    }
    
    public boolean isRecipeValid(@Nonnull final T recipe) {
        return true;
    }
    
    private class MyIShapedCraftingRecipeWrapper extends MyICraftingRecipeWrapper implements IShapedCraftingRecipeWrapper
    {
        final int width;
        final int height;
        
        public MyIShapedCraftingRecipeWrapper(final T recipe, final int width, final int height) {
            super(recipe);
            this.width = width;
            this.height = height;
        }
        
        public int getWidth() {
            return this.width;
        }
        
        public int getHeight() {
            return this.height;
        }
    }
    
    private class MyICraftingRecipeWrapper extends BlankRecipeWrapper implements ICraftingRecipeWrapper
    {
        protected final T recipe;
        protected final List<List<ItemStack>> inputs;
        @ItemStackNonNull
        protected final ItemStack output;
        
        public MyICraftingRecipeWrapper(final T recipe) {
            this.recipe = recipe;
            final IRecipe originalRecipe = ((IRecipeInfoWrapper<IRecipe>)recipe).getOriginalRecipe();
            this.inputs = recipe.getInputList();
            this.output = originalRecipe.func_77571_b();
        }
        
        public void getIngredients(@Nonnull final IIngredients ingredients) {
            ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
            ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        }
        
        public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            JEIVanillaCraftingRecipeHandler.this.drawInfo(this.recipe, (ICraftingRecipeWrapper)this, minecraft, recipeWidth, recipeHeight, mouseX, mouseY);
        }
    }
}
