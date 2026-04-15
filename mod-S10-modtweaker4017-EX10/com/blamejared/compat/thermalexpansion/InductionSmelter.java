// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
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

@ZenClass("mods.thermalexpansion.InductionSmelter")
@ModOnly("thermalexpansion")
@ZenRegister
public class InductionSmelter
{
    @ZenMethod
    public static void addRecipe(final IItemStack primaryOutput, final IItemStack primaryInput, final IItemStack secondaryInput, final int energy, @Optional final IItemStack secondaryOutput, @Optional final int secondaryChance) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(primaryOutput), InputHelper.toStack(primaryInput), InputHelper.toStack(secondaryInput), energy, InputHelper.toStack(secondaryOutput), secondaryChance));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack primaryInput, final IItemStack secondaryInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(primaryInput), InputHelper.toStack(secondaryInput)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack primaryOutput;
        private ItemStack primaryInput;
        private ItemStack secondaryInput;
        private ItemStack secondaryOutput;
        private int energy;
        private int secondaryChance;
        
        public Add(final ItemStack primaryOutput, final ItemStack primaryInput, final ItemStack secondaryInput, final int energy, final ItemStack secondaryOutput, final int secondaryChance) {
            super("InductionSmelter");
            this.primaryOutput = primaryOutput;
            this.primaryInput = primaryInput;
            this.secondaryInput = secondaryInput;
            this.secondaryOutput = secondaryOutput;
            this.energy = energy;
            this.secondaryChance = secondaryChance;
            if (!secondaryOutput.func_190926_b() && secondaryChance <= 0) {
                this.secondaryChance = 100;
            }
        }
        
        public void apply() {
            SmelterManager.addRecipe(this.energy, this.primaryInput, this.secondaryInput, this.primaryOutput, this.secondaryOutput, this.secondaryChance);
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
            super("InductionSmelter");
            this.primaryInput = primaryInput;
            this.secondaryInput = secondaryInput;
        }
        
        public void apply() {
            if (!SmelterManager.recipeExists(this.primaryInput, this.secondaryInput) && !SmelterManager.recipeExists(this.secondaryInput, this.primaryInput)) {
                CraftTweakerAPI.logError("No InductionSmelter recipe exists for: " + this.primaryInput + " and " + this.secondaryInput);
                return;
            }
            if (SmelterManager.recipeExists(this.primaryInput, this.secondaryInput)) {
                SmelterManager.removeRecipe(this.primaryInput, this.secondaryInput);
            }
            if (SmelterManager.recipeExists(this.primaryInput, this.secondaryInput)) {
                SmelterManager.removeRecipe(this.secondaryInput, this.primaryInput);
            }
            if (SmelterManager.recipeExists(this.primaryInput, this.secondaryInput)) {
                CraftTweakerAPI.logError("InductionSmelter recipes for: " + this.primaryInput + " and " + this.secondaryInput + " still exists after reversing fields.");
            }
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.primaryInput) + " and " + LogHelper.getStackDescription((Object)this.secondaryInput);
        }
    }
}
