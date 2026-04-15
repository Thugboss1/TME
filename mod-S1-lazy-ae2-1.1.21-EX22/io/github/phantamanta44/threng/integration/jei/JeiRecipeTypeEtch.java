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
import io.github.phantamanta44.threng.client.gui.GuiEtcher;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.gui.TickTimer;
import io.github.phantamanta44.threng.constant.ResConst;
import mezz.jei.api.gui.ITickTimer;
import crafttweaker.annotations.ModOnly;
import io.github.phantamanta44.threng.recipe.EtchRecipe;
import io.github.phantamanta44.threng.integration.jei.base.ThrEngJeiCategory;

@ModOnly("jei")
class JeiRecipeTypeEtch extends ThrEngJeiCategory<EtchRecipe, Recipe>
{
    private final ITickTimer animator;
    
    JeiRecipeTypeEtch() {
        super(EtchRecipe.class, "threng.etch", "threng.int.jei.category.etcher", ResConst.INT_JEI_CAT_ETCH_BG);
        this.animator = (ITickTimer)new TickTimer(32, 32, false);
    }
    
    public void setRecipe(final IRecipeLayout layout, final Recipe recipe, final IIngredients ingredients) {
        layout.getItemStacks().init(0, true, 4, 4);
        layout.getItemStacks().init(1, true, 4, 40);
        layout.getItemStacks().init(2, true, 27, 22);
        layout.getItemStacks().init(3, false, 87, 22);
        layout.getItemStacks().set(ingredients);
    }
    
    @Override
    public Recipe wrap(final EtchRecipe recipe) {
        return new Recipe(recipe);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        GuiEtcher.drawProgressBar(23, 10, this.animator.getValue() / (float)this.animator.getMaxValue());
    }
    
    static class Recipe implements IRecipeWrapper
    {
        private final EtchRecipe recipe;
        
        Recipe(final EtchRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void getIngredients(final IIngredients ingredients) {
            ingredients.setInputLists(VanillaTypes.ITEM, (List)this.recipe.input().getInputs().stream().map((Function<? super Object, ?>)IDisplayableMatcher::getVisuals).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.getOutput().getOutput());
        }
    }
}
