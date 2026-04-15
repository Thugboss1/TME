// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion.dynamos;

import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.ReactantDynamo")
@ModOnly("thermalexpansion")
@ZenRegister
public class ReactantDynamo
{
    @ZenMethod
    public static void addReaction(final IItemStack stack, final ILiquidStack fluid, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(stack), InputHelper.toFluid(fluid).getFluid(), energy));
    }
    
    @ZenMethod
    public static void addReactionElemental(final IItemStack stack, final ILiquidStack fluid, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddElemental(InputHelper.toStack(stack), InputHelper.toFluid(fluid).getFluid(), energy));
    }
    
    @ZenMethod
    public static void removeReaction(final IItemStack stack, final ILiquidStack fluid) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(stack), InputHelper.toFluid(fluid).getFluid()));
    }
    
    @ZenMethod
    public static void removeReactionElemental(final IItemStack stack, final ILiquidStack fluid) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveElemental(InputHelper.toStack(stack), InputHelper.toFluid(fluid).getFluid()));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack stack;
        private Fluid fluid;
        private int energy;
        
        protected Add(final ItemStack stack, final Fluid fluid, final int energy) {
            super("ReactantDynamo");
            this.stack = stack;
            this.fluid = fluid;
            this.energy = energy;
        }
        
        public void apply() {
            ReactantManager.addReaction(this.stack, this.fluid, this.energy);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack) + " " + LogHelper.getStackDescription((Object)this.fluid);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack stack;
        private Fluid fluid;
        
        protected Remove(final ItemStack stack, final Fluid fluid) {
            super("ReactantDynamo");
            this.stack = stack;
            this.fluid = fluid;
        }
        
        public void apply() {
            ReactantManager.removeReaction(this.stack, this.fluid);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack) + " " + LogHelper.getStackDescription((Object)this.fluid);
        }
    }
    
    private static class AddElemental extends BaseAction
    {
        private ItemStack stack;
        private Fluid fluid;
        private int energy;
        
        protected AddElemental(final ItemStack stack, final Fluid fluid, final int energy) {
            super("ReactantDynamoElemental");
            this.stack = stack;
            this.fluid = fluid;
            this.energy = energy;
        }
        
        public void apply() {
            ReactantManager.addElementalReaction(this.stack, this.fluid, this.energy);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack) + " " + LogHelper.getStackDescription((Object)this.fluid);
        }
    }
    
    private static class RemoveElemental extends BaseAction
    {
        private ItemStack stack;
        private Fluid fluid;
        
        protected RemoveElemental(final ItemStack stack, final Fluid fluid) {
            super("ReactantDynamo");
            this.stack = stack;
            this.fluid = fluid;
        }
        
        public void apply() {
            ReactantManager.removeElementalReaction(this.stack, this.fluid);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack) + " " + LogHelper.getStackDescription((Object)this.fluid);
        }
    }
}
