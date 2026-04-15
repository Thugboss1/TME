// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.actuallyaddition;

import java.util.function.Consumer;
import com.blamejared.mtlib.utils.BaseListRemoval;
import com.blamejared.mtlib.helpers.LogHelper;
import java.util.List;
import com.blamejared.mtlib.utils.BaseListAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import java.util.Collections;
import de.ellpeck.actuallyadditions.api.lens.Lens;
import de.ellpeck.actuallyadditions.api.recipe.LensConversionRecipe;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.AtomicReconstructor")
@ModOnly("actuallyadditions")
@ZenRegister
public class AtomicReconstructor
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int energyUsed) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new LensConversionRecipe(CraftTweakerMC.getIngredient(input), InputHelper.toStack(output), energyUsed, (Lens)ActuallyAdditionsAPI.lensDefaultConversion))));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<LensConversionRecipe>
    {
        protected Add(final List<LensConversionRecipe> recipies) {
            super("Atomic Reconstructor", ActuallyAdditionsAPI.RECONSTRUCTOR_LENS_CONVERSION_RECIPES, (List)recipies);
        }
        
        protected String getRecipeInfo(final LensConversionRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
    
    private static class Remove extends BaseListRemoval<LensConversionRecipe>
    {
        private IItemStack output;
        
        protected Remove(final IItemStack output) {
            super("Atomic Reconstructor", ActuallyAdditionsAPI.RECONSTRUCTOR_LENS_CONVERSION_RECIPES);
            this.output = output;
        }
        
        public void apply() {
            ActuallyAdditionsAPI.RECONSTRUCTOR_LENS_CONVERSION_RECIPES.stream().filter(recipe -> this.output.matches(InputHelper.toIItemStack(recipe.getOutput()))).forEach(this.recipes::add);
            super.apply();
        }
        
        protected String getRecipeInfo(final LensConversionRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
}
