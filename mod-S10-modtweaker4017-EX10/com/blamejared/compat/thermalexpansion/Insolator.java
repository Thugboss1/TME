// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Insolator")
@ModOnly("thermalexpansion")
@ZenRegister
public class Insolator
{
    @ZenMethod
    public static void addRecipe(final IItemStack primaryOutput, final IItemStack primaryInput, final IItemStack secondaryInput, final int energy, @Optional final IItemStack secondaryOutput, @Optional final int secondaryChance, @Optional(valueLong = -1L) final int water) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(primaryOutput), InputHelper.toStack(primaryInput), InputHelper.toStack(secondaryInput), energy, InputHelper.toStack(secondaryOutput), secondaryChance, water, false));
    }
    
    @ZenMethod
    public static void addRecipeSaplingInfuser(final IItemStack primaryOutput, final IItemStack primaryInput, final IItemStack secondaryInput, final int energy, @Optional final IItemStack secondaryOutput, @Optional final int secondaryChance, @Optional(valueLong = -1L) final int water) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(primaryOutput), InputHelper.toStack(primaryInput), InputHelper.toStack(secondaryInput), energy, InputHelper.toStack(secondaryOutput), secondaryChance, water, true));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack primaryInput, final IItemStack secondaryInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(primaryInput), InputHelper.toStack(secondaryInput)));
    }
    
    private static class Add extends BaseAction
    {
        private final ItemStack primaryOutput;
        private final ItemStack primaryInput;
        private final ItemStack secondaryInput;
        private final ItemStack secondaryOutput;
        private final int energy;
        private final int secondaryChance;
        private final int water;
        private final boolean isSapling;
        
        public Add(final ItemStack primaryOutput, final ItemStack primaryInput, final ItemStack secondaryInput, final int energy, final ItemStack secondaryOutput, final int secondaryChance, final int water, final boolean isSapling) {
            super("PhytogenicInsolator");
            this.primaryOutput = primaryOutput;
            this.primaryInput = primaryInput;
            this.secondaryInput = secondaryInput;
            this.secondaryOutput = secondaryOutput;
            this.energy = energy;
            this.water = water;
            this.isSapling = isSapling;
            this.secondaryChance = ((!secondaryOutput.func_190926_b() && secondaryChance <= 0) ? 100 : secondaryChance);
        }
        
        public void apply() {
            final InsolatorManager.Type type = this.isSapling ? InsolatorManager.Type.TREE : InsolatorManager.Type.STANDARD;
            if (this.water == -1) {
                InsolatorManager.addRecipe(this.energy, this.primaryInput, this.secondaryInput, this.primaryOutput, this.secondaryOutput, this.secondaryChance, type);
            }
            else {
                InsolatorManager.addRecipe(this.energy, this.water, this.primaryInput, this.secondaryInput, this.primaryOutput, this.secondaryOutput, this.secondaryChance, type);
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.primaryOutput);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack primaryInput;
        private ItemStack secondaryInput;
        
        public Remove(final ItemStack primaryInput, final ItemStack secondaryInput) {
            super("PhytogenicInsolator");
            this.primaryInput = primaryInput;
            this.secondaryInput = secondaryInput;
        }
        
        public void apply() {
            if (!InsolatorManager.recipeExists(this.primaryInput, this.secondaryInput)) {
                CraftTweakerAPI.logError("No Insolator recipe exists for: " + this.primaryInput + " and " + this.secondaryInput);
                return;
            }
            InsolatorManager.removeRecipe(this.primaryInput, this.secondaryInput);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.primaryInput) + " and " + LogHelper.getStackDescription((Object)this.secondaryInput);
        }
    }
}
