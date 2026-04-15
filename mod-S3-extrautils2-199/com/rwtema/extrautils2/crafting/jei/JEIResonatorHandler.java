// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import mezz.jei.api.recipe.BlankRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;
import com.rwtema.extrautils2.api.resonator.IResonatorRecipe;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class JEIResonatorHandler extends BlankRecipeCategory<ResonatorWrapper> implements IRecipeHandler<IResonatorRecipe>, IRecipeCategory<ResonatorWrapper>
{
    public static final String uid = "extrautils2.resonator";
    public static final int recipeWidth = 116;
    public static final int BETWEEN_DIST = 60;
    public static final int slotX1 = 79;
    public static final int slotX0 = 19;
    public static final int arrowX = 47;
    IDrawable slotDrawable;
    IDrawable background;
    IDrawable arrowBack;
    
    public JEIResonatorHandler() {
        this.slotDrawable = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().getSlotDrawable();
        this.background = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().createBlankDrawable(116, 54);
        this.arrowBack = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().createDrawable(DynamicGui.texWidgets, 98, 0, 22, 16);
    }
    
    @Nonnull
    public Class<IResonatorRecipe> getRecipeClass() {
        return IResonatorRecipe.class;
    }
    
    @Nonnull
    public String getRecipeCategoryUid() {
        return "extrautils2.resonator";
    }
    
    @Nonnull
    public String getRecipeCategoryUid(@Nonnull final IResonatorRecipe recipe) {
        return "extrautils2.resonator";
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final IResonatorRecipe recipe) {
        return (IRecipeWrapper)new ResonatorWrapper(recipe);
    }
    
    public boolean isRecipeValid(@Nonnull final IResonatorRecipe recipe) {
        return !recipe.getInputs().isEmpty();
    }
    
    @Nonnull
    public String getUid() {
        return "extrautils2.resonator";
    }
    
    @Nonnull
    public String getTitle() {
        return Lang.getItemName(XU2Entries.resonator.value);
    }
    
    public String getModName() {
        return "extrautils2";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        this.slotDrawable.draw(minecraft, 19, 14);
        this.slotDrawable.draw(minecraft, 79, 14);
        this.arrowBack.draw(minecraft, 47, 14);
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final ResonatorWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, true, 19, 14);
        guiItemStacks.set(0, (List)recipeWrapper.IResonatorRecipe.getInputs());
        guiItemStacks.init(1, false, 79, 14);
        guiItemStacks.set(1, recipeWrapper.IResonatorRecipe.getOutput());
    }
    
    public static class ResonatorWrapper extends BlankRecipeWrapper
    {
        private final IResonatorRecipe IResonatorRecipe;
        String energyString;
        String txtString;
        
        public ResonatorWrapper(final IResonatorRecipe IResonatorRecipe) {
            this.IResonatorRecipe = IResonatorRecipe;
            this.energyString = Lang.translateArgs("%s GP", StringHelper.niceFormat(IResonatorRecipe.getEnergy() / 100.0));
            this.txtString = IResonatorRecipe.getRequirementText();
        }
        
        public void getIngredients(@Nonnull final IIngredients ingredients) {
            ingredients.setInputs((Class)ItemStack.class, (List)this.IResonatorRecipe.getInputs());
            ingredients.setOutput((Class)ItemStack.class, (Object)this.IResonatorRecipe.getOutput());
        }
        
        public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
            int stringWidth = minecraft.field_71466_p.func_78256_a(this.energyString);
            minecraft.field_71466_p.func_78279_b(this.energyString, Math.max(19, (recipeWidth - stringWidth) / 2), 4, 60, Color.gray.getRGB());
            stringWidth = minecraft.field_71466_p.func_78256_a(this.txtString);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(recipeWidth / 2.0f, 34.0f, 0.0f);
            GlStateManager.func_179139_a(0.75, 0.75, 1.0);
            minecraft.field_71466_p.func_78276_b(this.txtString, -stringWidth / 2, 0, Color.gray.getRGB());
            GlStateManager.func_179121_F();
        }
        
        public boolean handleClick(@Nonnull final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
            return false;
        }
    }
}
