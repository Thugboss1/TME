// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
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

@ZenClass("mods.thermalexpansion.Pulverizer")
@ModOnly("thermalexpansion")
@ZenRegister
public class Pulverizer
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final int energy, @Optional final IItemStack secondaryOutput, @Optional final int secondaryChance) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, InputHelper.toStack(secondaryOutput), secondaryChance));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private ItemStack secondaryOutput;
        private int energy;
        private int secondaryChance;
        
        public Add(final ItemStack output, final ItemStack input, final int energy, final ItemStack secondaryOutput, final int secondaryChance) {
            super("Pulverizer");
            this.output = output;
            this.input = input;
            this.secondaryOutput = secondaryOutput;
            this.energy = energy;
            this.secondaryChance = secondaryChance;
            if (!secondaryOutput.func_190926_b() && secondaryChance <= 0) {
                this.secondaryChance = 100;
            }
        }
        
        public void apply() {
            PulverizerManager.addRecipe(this.energy, this.input, this.output, this.secondaryOutput, this.secondaryChance);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("Pulverizer");
            this.input = input;
        }
        
        public void apply() {
            if (!PulverizerManager.recipeExists(this.input)) {
                CraftTweakerAPI.logError("No Pulverizer recipe exists for: " + this.input);
                return;
            }
            PulverizerManager.removeRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
}
