// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion.dynamos;

import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.dynamo.CompressionManager;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.CompressionDynamo")
@ModOnly("thermalexpansion")
@ZenRegister
public class CompressionDynamo
{
    @ZenMethod
    public static void addFuel(final ILiquidStack stack, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(stack), energy));
    }
    
    @ZenMethod
    public static void removeFuel(final ILiquidStack stack) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toFluid(stack)));
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack stack;
        private int energy;
        
        protected Add(final FluidStack stack, final int energy) {
            super("CompressionDynamo");
            this.stack = stack;
            this.energy = energy;
        }
        
        public void apply() {
            CompressionManager.addFuel(this.stack.getFluid().getName(), this.energy);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.stack);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private FluidStack stack;
        
        protected Remove(final FluidStack stack) {
            super("CompressionDynamo");
            this.stack = stack;
        }
        
        public void apply() {
            CompressionManager.removeFuel(this.stack.getFluid().getName());
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.stack);
        }
    }
}
