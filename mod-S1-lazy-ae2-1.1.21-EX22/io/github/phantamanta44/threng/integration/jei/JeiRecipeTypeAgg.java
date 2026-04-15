// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.jei;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import io.github.phantamanta44.libnine.recipe.IRcp;
import io.github.phantamanta44.threng.client.gui.GuiAggregator;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.gui.TickTimer;
import io.github.phantamanta44.threng.constant.ResConst;
import mezz.jei.api.gui.ITickTimer;
import crafttweaker.annotations.ModOnly;
import io.github.phantamanta44.threng.recipe.AggRecipe;
import io.github.phantamanta44.threng.integration.jei.base.ThrEngJeiCategory;

@ModOnly("jei")
class JeiRecipeTypeAgg extends ThrEngJeiCategory<AggRecipe, Recipe>
{
    private final ITickTimer animator;
    
    JeiRecipeTypeAgg() {
        super(AggRecipe.class, "threng.agg", "threng.int.jei.category.aggregator", ResConst.INT_JEI_CAT_AGG_BG);
        this.animator = (ITickTimer)new TickTimer(32, 32, false);
    }
    
    public void setRecipe(final IRecipeLayout layout, final Recipe recipe, final IIngredients ingredients) {
        for (int i = 0; i < 3; ++i) {
            layout.getItemStacks().init(i, true, 4 + 20 * i, 8);
        }
        layout.getItemStacks().init(3, false, 104, 8);
        layout.getItemStacks().set(ingredients);
    }
    
    @Override
    public Recipe wrap(final AggRecipe recipe) {
        return new Recipe(recipe);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        GuiAggregator.drawProgressBar(69, 10, this.animator.getValue() / (float)this.animator.getMaxValue());
    }
    
    static class Recipe implements IRecipeWrapper
    {
        private final AggRecipe recipe;
        
        Recipe(final AggRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setInputLists(VanillaTypes.ITEM, (List)this.recipe.input().getInputs().stream().map((Function<? super Object, ?>)IDisplayableMatcher::getVisuals).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.getOutput().getOutput());
        }
    }
}
