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
import de.ellpeck.actuallyadditions.api.recipe.CompostRecipe;
import net.minecraft.block.Block;
import crafttweaker.api.minecraft.CraftTweakerMC;
import com.blamejared.ModTweaker;
import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.actuallyadditions.Compost")
@ModOnly("actuallyadditions")
@ZenRegister
public class Compost
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack outputDisplay, final IIngredient input, final IItemStack inputDisplay) {
        if (!InputHelper.isABlock(outputDisplay) || !InputHelper.isABlock(inputDisplay)) {
            CraftTweakerAPI.logError("outputDisplay or InputDisplay is not a block!");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(Collections.singletonList(new CompostRecipe(CraftTweakerMC.getIngredient(input), Block.func_149634_a(InputHelper.toStack(inputDisplay).func_77973_b()).func_176223_P(), InputHelper.toStack(output), Block.func_149634_a(InputHelper.toStack(outputDisplay).func_77973_b()).func_176223_P()))));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<CompostRecipe>
    {
        protected Add(final List<CompostRecipe> recipes) {
            super("Compost", ActuallyAdditionsAPI.COMPOST_RECIPES, (List)recipes);
        }
        
        public String getRecipeInfo(final CompostRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
    
    private static class Remove extends BaseListRemoval<CompostRecipe>
    {
        private IItemStack output;
        
        protected Remove(final IItemStack output) {
            super("Compost", ActuallyAdditionsAPI.COMPOST_RECIPES);
            this.output = output;
        }
        
        public void apply() {
            for (final CompostRecipe recipe : ActuallyAdditionsAPI.COMPOST_RECIPES) {
                System.out.println(this.output);
                if (this.output.matches(InputHelper.toIItemStack(recipe.getOutput()))) {
                    this.recipes.add(recipe);
                }
            }
            super.apply();
        }
        
        public String getRecipeInfo(final CompostRecipe recipe) {
            return LogHelper.getStackDescription((Object)recipe.getOutput());
        }
    }
}
