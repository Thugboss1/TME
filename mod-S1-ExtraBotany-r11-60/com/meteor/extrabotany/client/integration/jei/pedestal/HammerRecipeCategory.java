// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.jei.pedestal;

import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import com.meteor.extrabotany.common.item.ModItems;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class HammerRecipeCategory implements IRecipeCategory
{
    public static final String UID = "extrabotany.pedestal";
    private final String localizedName;
    private final IDrawable background;
    private final IDrawable overlay;
    private final ItemStack renderStack;
    
    public HammerRecipeCategory(final IGuiHelper guiHelper) {
        this.renderStack = new ItemStack(ModItems.hammermanasteel);
        this.localizedName = I18n.func_135052_a("extrabotany.nei.pedestal", new Object[0]);
        this.background = (IDrawable)guiHelper.createBlankDrawable(145, 95);
        this.overlay = (IDrawable)guiHelper.createDrawable(new ResourceLocation("botania", "textures/gui/pureDaisyOverlay.png"), 0, 0, 64, 46);
    }
    
    @Nonnull
    public String getUid() {
        return "extrabotany.pedestal";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        this.overlay.draw(minecraft, 48, 0);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final IRecipeWrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        if (!(recipeWrapper instanceof HammerRecipeWrapper)) {
            return;
        }
        int index = 0;
        recipeLayout.getItemStacks().init(index, true, 40, 12);
        recipeLayout.getItemStacks().set(index, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        ++index;
        if (ingredients.getInputs((Class)ItemStack.class).size() > 1) {
            recipeLayout.getItemStacks().init(index, true, 20, 12);
            recipeLayout.getItemStacks().set(index, (List)ingredients.getInputs((Class)ItemStack.class).get(1));
            ++index;
        }
        recipeLayout.getItemStacks().init(index, true, 70, 12);
        recipeLayout.getItemStacks().set(index, this.renderStack);
        ++index;
        recipeLayout.getItemStacks().init(index, false, 99, 12);
        recipeLayout.getItemStacks().set(index, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
    }
    
    @Nonnull
    public String getModName() {
        return "extrabotany";
    }
}
