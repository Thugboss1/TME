// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import com.blamejared.mtlib.helpers.StackHelper;
import com.blamejared.mtlib.utils.BaseRemoveForestry;
import com.blamejared.mtlib.helpers.LogHelper;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.RecipeManagers;
import com.blamejared.mtlib.utils.BaseAddForestry;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.ISqueezerRecipe;
import forestry.factory.recipes.SqueezerRecipe;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Squeezer")
@ModOnly("forestry")
@ZenRegister
public class Squeezer
{
    public static final String name = "Forestry Squeezer";
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack fluidOutput, final IItemStack[] ingredients, final int timePerItem, @Optional final WeightedItemStack itemOutput) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((ISqueezerRecipe)new SqueezerRecipe(timePerItem, InputHelper.toNonNullList((Object[])InputHelper.toStacks(ingredients)), InputHelper.toFluid(fluidOutput), (itemOutput != null) ? InputHelper.toStack(itemOutput.getStack()) : ItemStack.field_190927_a, (itemOutput != null) ? itemOutput.getChance() : 0.0f)));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack liquid, @Optional final IIngredient[] ingredients) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(liquid, ingredients));
    }
    
    private static class Add extends BaseAddForestry<ISqueezerRecipe>
    {
        public Add(final ISqueezerRecipe recipe) {
            super("Forestry Squeezer", (ICraftingProvider)RecipeManagers.squeezerManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return LogHelper.getStackDescription(((ISqueezerRecipe)this.recipe).getFluidOutput());
        }
    }
    
    private static class Remove extends BaseRemoveForestry<ISqueezerRecipe>
    {
        private final ILiquidStack liquid;
        private final IIngredient[] ingredients;
        
        public Remove(final ILiquidStack liquid, final IIngredient[] ingredients) {
            super("Forestry Squeezer", (ICraftingProvider)RecipeManagers.squeezerManager);
            this.liquid = liquid;
            this.ingredients = ingredients;
        }
        
        public String getRecipeInfo() {
            return this.liquid.getDisplayName();
        }
        
        public boolean checkIsRecipe(final ISqueezerRecipe recipe) {
            if (!StackHelper.matches((IIngredient)this.liquid, InputHelper.toILiquidStack(recipe.getFluidOutput()))) {
                return false;
            }
            if (this.ingredients == null) {
                return true;
            }
            boolean matched = true;
            if (this.ingredients.length != recipe.getResources().size()) {
                return false;
            }
            for (int i = 0; i < this.ingredients.length; ++i) {
                if (!StackHelper.matches(this.ingredients[i], InputHelper.toIItemStack((ItemStack)recipe.getResources().get(i)))) {
                    matched = false;
                }
            }
            return matched;
        }
    }
}
