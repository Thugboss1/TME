// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import com.blamejared.mtlib.utils.BaseListRemoval;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.OilGenRecipe;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.OilGen")
@ModOnly("actuallyadditions")
@ZenRegister
public class OilGen
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack fluid, final int genAmount, @Optional int genTime) {
        if (genTime == 0) {
            genTime = 100;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new OilGenRecipe(fluid.getName(), genAmount, genTime))));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output.getName()));
    }
    
    private static class Add extends BaseListAddition<OilGenRecipe>
    {
        protected Add(final List<OilGenRecipe> recipes) {
            super("OilGen", ActuallyAdditionsAPI.OIL_GENERATOR_RECIPES, (List)recipes);
        }
        
        public String getRecipeInfo(final OilGenRecipe recipe) {
            return recipe.fluidName;
        }
    }
    
    private static class Remove extends BaseListRemoval<OilGenRecipe>
    {
        private String output;
        
        protected Remove(final String output) {
            super("OilGen", ActuallyAdditionsAPI.OIL_GENERATOR_RECIPES);
            this.output = output;
        }
        
        public void apply() {
            ActuallyAdditionsAPI.OIL_GENERATOR_RECIPES.forEach(recipe -> {
                if (recipe.fluidName.equals(this.output)) {
                    this.recipes.add(recipe);
                }
                return;
            });
            super.apply();
        }
        
        public String getRecipeInfo(final OilGenRecipe recipe) {
            return recipe.fluidName;
        }
    }
}
