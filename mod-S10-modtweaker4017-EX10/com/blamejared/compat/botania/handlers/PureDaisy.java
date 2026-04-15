// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.handlers;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import com.blamejared.mtlib.helpers.StackHelper;
import java.util.LinkedList;
import com.blamejared.mtlib.utils.BaseListRemoval;
import java.util.List;
import java.util.Collections;
import vazkii.botania.api.BotaniaAPI;
import com.blamejared.mtlib.utils.BaseListAddition;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import vazkii.botania.api.recipe.RecipePureDaisy;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.mtlib.helpers.LogHelper;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.botania.PureDaisy")
@ModOnly("botania")
@ZenRegister
public class PureDaisy
{
    public static final String name = "Botania PureDaisy";
    
    @ZenMethod
    public static void addRecipe(final IIngredient blockInput, final IItemStack blockOutput) {
        addRecipe(blockInput, blockOutput, 150);
    }
    
    @ZenMethod
    public static void addRecipe(final IIngredient blockInput, final IItemStack blockOutput, final int time) {
        if (blockInput == null || blockOutput == null) {
            LogHelper.logError(String.format("Required parameters missing for %s Recipe.", "Botania PureDaisy"));
            return;
        }
        Object input = InputHelper.toObject(blockInput);
        if (!(blockInput instanceof ILiquidStack) && (input == null || (input instanceof ItemStack && !InputHelper.isABlock((ItemStack)input)))) {
            LogHelper.logError("Input must be a block or an oredict entry.");
            return;
        }
        if (input instanceof ItemStack) {
            input = Block.func_149634_a(((ItemStack)input).func_77973_b()).func_176203_a(((ItemStack)input).func_77960_j());
        }
        if (blockInput instanceof ILiquidStack) {
            input = InputHelper.toFluid((ILiquidStack)blockInput).getFluid().getBlock().func_176223_P();
        }
        final ItemStack output = InputHelper.toStack(blockOutput);
        final RecipePureDaisy recipe = new RecipePureDaisy(input, Block.func_149634_a(output.func_77973_b()).func_176203_a(output.func_77960_j()), time);
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(recipe));
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    private static class Add extends BaseListAddition<RecipePureDaisy>
    {
        public Add(final RecipePureDaisy recipe) {
            super("Botania PureDaisy", BotaniaAPI.pureDaisyRecipes, (List)Collections.singletonList(recipe));
        }
        
        protected String getRecipeInfo(final RecipePureDaisy recipe) {
            return LogHelper.getStackDescription((Object)new ItemStack(recipe.getOutputState().func_177230_c(), 1));
        }
    }
    
    private static class Remove extends BaseListRemoval<RecipePureDaisy>
    {
        final IIngredient output;
        
        public Remove(final IIngredient output) {
            super("Botania PureDaisy", BotaniaAPI.pureDaisyRecipes, (List)Collections.emptyList());
            this.output = output;
        }
        
        protected String getRecipeInfo(final RecipePureDaisy recipe) {
            return LogHelper.getStackDescription((Object)new ItemStack(recipe.getOutputState().func_177230_c(), 1));
        }
        
        public void apply() {
            final List<RecipePureDaisy> recipes = new LinkedList<RecipePureDaisy>();
            for (final RecipePureDaisy recipe : BotaniaAPI.pureDaisyRecipes) {
                final IItemStack out = InputHelper.toIItemStack(new ItemStack(recipe.getOutputState().func_177230_c(), 1));
                if (StackHelper.matches(this.output, out)) {
                    recipes.add(recipe);
                }
            }
            if (!recipes.isEmpty()) {
                this.recipes.addAll(recipes);
                super.apply();
            }
            else {
                LogHelper.logWarning(String.format("No %s Recipe found for %s. Command ignored!", "Botania PureDaisy", this.output.toString()));
            }
            CraftTweakerAPI.getLogger().logInfo(super.describe());
        }
        
        public String describe() {
            return "Attempting to remove Pure Daisy recipe for " + this.output.getItems();
        }
    }
}
