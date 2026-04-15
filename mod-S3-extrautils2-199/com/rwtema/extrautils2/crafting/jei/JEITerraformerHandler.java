// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import java.awt.Color;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.BlankRecipeWrapper;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import com.rwtema.extrautils2.tile.TileTerraformer;
import com.rwtema.extrautils2.blocks.BlockTerraformer;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class JEITerraformerHandler extends BlankRecipeCategory<Wrapper> implements IRecipeHandler<Holder>
{
    public static final String uid = "extrautils2.terraformer";
    public static final int recipeWidth = 116;
    public static final int recipeheight = 52;
    public static final int arrowX = 47;
    public static final int slotX0 = 25;
    public static final int slotX1 = 75;
    public static final int arrowY = 17;
    public static final int y0 = 0;
    public static final int y1 = 17;
    public static final int y2 = 35;
    IDrawable slotDrawable;
    IDrawable background;
    IDrawable arrowBack;
    
    public JEITerraformerHandler() {
        this.slotDrawable = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().getSlotDrawable();
        this.background = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().createBlankDrawable(116, 52);
        this.arrowBack = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().createDrawable(DynamicGui.texWidgets, 98, 0, 22, 16);
    }
    
    @Nonnull
    public String getUid() {
        return "extrautils2.terraformer";
    }
    
    @Nonnull
    public String getTitle() {
        return TileTerraformer.getName(BlockTerraformer.Type.CONTROLLER);
    }
    
    public String getModName() {
        return "extrautils2";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final Wrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 25, 0);
        guiItemStacks.set(0, TileTerraformer.getStack(BlockTerraformer.Type.ANTENNA));
        guiItemStacks.init(1, true, 25, 17);
        guiItemStacks.set(1, (List)ImmutableList.copyOf((Collection)recipeWrapper.holder.stack.getSubItems()));
        guiItemStacks.init(2, true, 25, 35);
        guiItemStacks.set(2, TileTerraformer.getStack(recipeWrapper.holder.type));
    }
    
    @Nonnull
    public Class<Holder> getRecipeClass() {
        return Holder.class;
    }
    
    @Nonnull
    public String getRecipeCategoryUid() {
        return "extrautils2.terraformer";
    }
    
    @Nonnull
    public String getRecipeCategoryUid(@Nonnull final Holder recipe) {
        return "extrautils2.terraformer";
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final Holder recipe) {
        return (IRecipeWrapper)new Wrapper(recipe);
    }
    
    public boolean isRecipeValid(@Nonnull final Holder recipe) {
        return !recipe.stack.getSubItems().isEmpty();
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.slotDrawable.draw(minecraft, 25, 17);
        this.arrowBack.draw(minecraft, 47, 17);
    }
    
    public static class Holder
    {
        final BlockTerraformer.Type type;
        final IMatcherMaker stack;
        final int amount;
        
        public Holder(final BlockTerraformer.Type type, final IMatcherMaker stack, final int amount) {
            this.type = type;
            this.stack = stack;
            this.amount = amount;
        }
    }
    
    public static class Wrapper extends BlankRecipeWrapper implements IRecipeWrapper
    {
        final Holder holder;
        
        public Wrapper(final Holder holder) {
            this.holder = holder;
        }
        
        public void getIngredients(@Nonnull final IIngredients ingredients) {
            ingredients.setInputLists((Class)ItemStack.class, (List)ImmutableList.of((Object)ImmutableList.of((Object)TileTerraformer.getStack(BlockTerraformer.Type.ANTENNA)), (Object)ImmutableList.copyOf((Collection)this.holder.stack.getSubItems()), (Object)ImmutableList.of((Object)TileTerraformer.getStack(this.holder.type))));
        }
        
        public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            minecraft.field_71466_p.func_78276_b(StringHelper.format(this.holder.amount) + " TF", 75, 22, Color.gray.getRGB());
        }
    }
}
