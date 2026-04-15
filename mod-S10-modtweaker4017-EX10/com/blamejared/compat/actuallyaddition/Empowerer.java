// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import java.util.Iterator;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.EmpowererRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.Empowerer")
@ModOnly("actuallyadditions")
@ZenRegister
public class Empowerer
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final IIngredient modifier1, final IIngredient modifier2, final IIngredient modifier3, final IIngredient modifier4, final int energyPerStand, final int time, @Optional float[] particleColourArray) {
        if (particleColourArray == null || particleColourArray.length == 0) {
            particleColourArray = new float[] { 0.0f, 0.0f, 0.0f };
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new EmpowererRecipe(CraftTweakerMC.getIngredient(input), InputHelper.toStack(output), CraftTweakerMC.getIngredient(modifier1), CraftTweakerMC.getIngredient(modifier2), CraftTweakerMC.getIngredient(modifier3), CraftTweakerMC.getIngredient(modifier4), energyPerStand, time, particleColourArray))));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<EmpowererRecipe>
    {
        protected Add(final List<EmpowererRecipe> recipes) {
            super("Empowerer", ActuallyAdditionsAPI.EMPOWERER_RECIPES, (List)recipes);
        }
        
        protected String getRecipeInfo(final EmpowererRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
    
    public static class Remove extends BaseListRemoval<EmpowererRecipe>
    {
        private IItemStack output;
        
        protected Remove(final IItemStack output) {
            super("Empowerer", ActuallyAdditionsAPI.EMPOWERER_RECIPES);
            this.output = output;
        }
        
        public void apply() {
            for (final EmpowererRecipe recipe : ActuallyAdditionsAPI.EMPOWERER_RECIPES) {
                if (this.output.matches(InputHelper.toIItemStack(recipe.getOutput()))) {
                    this.recipes.add(recipe);
                }
            }
            super.apply();
        }
        
        protected String getRecipeInfo(final EmpowererRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
}
