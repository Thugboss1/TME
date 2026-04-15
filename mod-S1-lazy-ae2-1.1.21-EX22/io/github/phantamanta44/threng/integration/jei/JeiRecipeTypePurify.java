// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.jei;

import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import io.github.phantamanta44.libnine.recipe.IRcp;
import io.github.phantamanta44.threng.client.gui.GuiCentrifuge;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.gui.TickTimer;
import io.github.phantamanta44.threng.constant.ResConst;
import mezz.jei.api.gui.ITickTimer;
import crafttweaker.annotations.ModOnly;
import io.github.phantamanta44.threng.recipe.PurifyRecipe;
import io.github.phantamanta44.threng.integration.jei.base.ThrEngJeiCategory;

@ModOnly("jei")
class JeiRecipeTypePurify extends ThrEngJeiCategory<PurifyRecipe, Recipe>
{
    private final ITickTimer animator;
    
    JeiRecipeTypePurify() {
        super(PurifyRecipe.class, "threng.purify", "threng.int.jei.category.centrifuge", ResConst.INT_JEI_CAT_PURIFY_BG);
        this.animator = (ITickTimer)new TickTimer(32, 32, false);
    }
    
    public void setRecipe(final IRecipeLayout layout, final Recipe recipe, final IIngredients ingredients) {
        layout.getItemStacks().init(0, true, 4, 8);
        layout.getItemStacks().init(1, false, 64, 8);
        layout.getItemStacks().set(ingredients);
    }
    
    @Override
    public Recipe wrap(final PurifyRecipe recipe) {
        return new Recipe(recipe);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        GuiCentrifuge.drawProgressBar(29, 10, this.animator.getValue() / (float)this.animator.getMaxValue());
    }
    
    static class Recipe implements IRecipeWrapper
    {
        private final PurifyRecipe recipe;
        
        Recipe(final PurifyRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setInputs(VanillaTypes.ITEM, this.recipe.input().getMatcher().getVisuals());
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.getOutput().getOutput());
        }
    }
}
