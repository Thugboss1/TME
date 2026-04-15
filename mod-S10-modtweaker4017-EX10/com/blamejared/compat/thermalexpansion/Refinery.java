// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Refinery")
@ModOnly("thermalexpansion")
@ZenRegister
public class Refinery
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final WeightedItemStack outputItem, final ILiquidStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toFluid(input), outputItem, energy));
    }
    
    @ZenMethod
    public static void addRecipePotion(final ILiquidStack output, final ILiquidStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddPotion(InputHelper.toFluid(output), InputHelper.toFluid(input), energy));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toFluid(input), false));
    }
    
    @ZenMethod
    public static void removeRecipePotion(final ILiquidStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toFluid(input), true));
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private FluidStack input;
        private WeightedItemStack outputItem;
        private int energy;
        
        public Add(final FluidStack output, final FluidStack input, final WeightedItemStack outputItem, final int energy) {
            super("Refinery");
            this.output = output;
            this.input = input;
            this.outputItem = outputItem;
            this.energy = energy;
        }
        
        public void apply() {
            if (this.outputItem == null) {
                RefineryManager.addRecipe(this.energy, this.input, this.output);
            }
            else {
                RefineryManager.addRecipe(this.energy, this.input, this.output, InputHelper.toStack(this.outputItem.getStack()), (int)this.outputItem.getPercent());
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class AddPotion extends BaseAction
    {
        private FluidStack output;
        private FluidStack input;
        private int energy;
        
        public AddPotion(final FluidStack output, final FluidStack input, final int energy) {
            super("Refinery");
            this.output = output;
            this.input = input;
            this.energy = energy;
        }
        
        public void apply() {
            RefineryManager.addRecipePotion(this.energy, this.input, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private FluidStack input;
        private boolean potion;
        
        public Remove(final FluidStack input, final boolean potion) {
            super("Refinery");
            this.potion = potion;
            this.input = input;
        }
        
        public void apply() {
            if (this.potion) {
                if (!RefineryManager.recipeExistsPotion(this.input)) {
                    CraftTweakerAPI.logError("No Refinery potion recipe exists for: " + this.input);
                    return;
                }
                RefineryManager.removeRecipePotion(this.input);
            }
            else {
                if (!RefineryManager.recipeExists(this.input)) {
                    CraftTweakerAPI.logError("No Refinery recipe exists for: " + this.input);
                    return;
                }
                RefineryManager.removeRecipe(this.input);
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.input);
        }
    }
}
