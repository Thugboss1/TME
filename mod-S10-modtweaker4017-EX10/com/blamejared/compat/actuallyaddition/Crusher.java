// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.recipe.CrusherRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.Crusher")
@ModOnly("actuallyadditions")
@ZenRegister
public class Crusher
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, @Optional final IItemStack outputSecondary, @Optional final int outputSecondaryChance) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new CrusherRecipe(CraftTweakerMC.getIngredient(input), InputHelper.toStack(output), InputHelper.toStack(outputSecondary), outputSecondaryChance))));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<CrusherRecipe>
    {
        protected Add(final List<CrusherRecipe> recipes) {
            super("Crusher", ActuallyAdditionsAPI.CRUSHER_RECIPES, (List)recipes);
        }
        
        public String getRecipeInfo(final CrusherRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getInput());
        }
    }
    
    private static class Remove extends BaseListRemoval<CrusherRecipe>
    {
        private IItemStack output;
        
        protected Remove(final IItemStack output) {
            super("Crusher", ActuallyAdditionsAPI.CRUSHER_RECIPES);
            this.output = output;
        }
        
        public void apply() {
            ActuallyAdditionsAPI.CRUSHER_RECIPES.forEach(recipe -> {
                if (this.output.matches(InputHelper.toIItemStack(recipe.getOutputOne()))) {
                    this.recipes.add(recipe);
                }
                return;
            });
            super.apply();
        }
        
        public String getRecipeInfo(final CrusherRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutputOne());
        }
    }
}
