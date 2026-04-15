// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.forestry;

import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.StackHelper;
import com.blamejared.mtlib.utils.BaseRemoveForestry;
import com.blamejared.mtlib.helpers.LogHelper;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICraftingProvider;
import forestry.api.recipes.RecipeManagers;
import com.blamejared.mtlib.utils.BaseAddForestry;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import forestry.api.recipes.IStillRecipe;
import forestry.factory.recipes.StillRecipe;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.forestry.Still")
@ModOnly("forestry")
@ZenRegister
public class Still
{
    public static final String name = "Forestry Still";
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack fluidOutput, final ILiquidStack fluidInput, final int timePerUnit) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add((IStillRecipe)new StillRecipe(timePerUnit, InputHelper.toFluid(fluidInput), InputHelper.toFluid(fluidOutput))));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output, @Optional final ILiquidStack fluidInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output, fluidInput));
    }
    
    private static class Add extends BaseAddForestry<IStillRecipe>
    {
        public Add(final IStillRecipe recipe) {
            super("Forestry Still", (ICraftingProvider)RecipeManagers.stillManager, (IForestryRecipe)recipe);
        }
        
        public String getRecipeInfo() {
            return LogHelper.getStackDescription(((IStillRecipe)this.recipe).getOutput());
        }
    }
    
    private static class Remove extends BaseRemoveForestry<IStillRecipe>
    {
        private final ILiquidStack output;
        private final ILiquidStack fluidInput;
        
        public Remove(final ILiquidStack output, final ILiquidStack fluidInput) {
            super("Forestry Still", (ICraftingProvider)RecipeManagers.stillManager);
            this.output = output;
            this.fluidInput = fluidInput;
        }
        
        public String getRecipeInfo() {
            return (this.fluidInput != null) ? (this.fluidInput.getDisplayName() + " --> ") : ("" + this.output.getDisplayName());
        }
        
        public boolean checkIsRecipe(final IStillRecipe r) {
            return r != null && StackHelper.matches((IIngredient)this.output, InputHelper.toILiquidStack(r.getOutput())) && (this.fluidInput == null || StackHelper.matches((IIngredient)this.fluidInput, InputHelper.toILiquidStack(r.getInput())));
        }
    }
}
