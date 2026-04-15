// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion.dynamos;

import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.NumisticDynamo")
@ModOnly("thermalexpansion")
@ZenRegister
public class NumisticDynamo
{
    @ZenMethod
    public static void addFuel(final IItemStack stack, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(stack), energy));
    }
    
    @ZenMethod
    public static void removeFuel(final IItemStack stack) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(stack)));
    }
    
    @ZenMethod
    public static void addGemFuel(final IItemStack stack, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddGem(InputHelper.toStack(stack), energy));
    }
    
    @ZenMethod
    public static void removeGemFuel(final IItemStack stack) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveGem(InputHelper.toStack(stack)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack stack;
        private int energy;
        
        protected Add(final ItemStack stack, final int energy) {
            super("NumisticDynamo");
            this.stack = stack;
            this.energy = energy;
        }
        
        public void apply() {
            NumismaticManager.addFuel(this.stack, this.energy);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack stack;
        
        protected Remove(final ItemStack stack) {
            super("NumisticDynamo");
            this.stack = stack;
        }
        
        public void apply() {
            NumismaticManager.removeFuel(this.stack);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
    
    private static class AddGem extends BaseAction
    {
        private ItemStack stack;
        private int energy;
        
        protected AddGem(final ItemStack stack, final int energy) {
            super("NumisticDynamoGem");
            this.stack = stack;
            this.energy = energy;
        }
        
        public void apply() {
            NumismaticManager.addGemFuel(this.stack, this.energy);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
    
    private static class RemoveGem extends BaseAction
    {
        private ItemStack stack;
        
        protected RemoveGem(final ItemStack stack) {
            super("NumisticDynamoGem");
            this.stack = stack;
        }
        
        public void apply() {
            NumismaticManager.removeGemFuel(this.stack);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
}
