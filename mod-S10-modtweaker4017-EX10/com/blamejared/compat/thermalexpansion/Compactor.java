// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Compactor")
@ModOnly("thermalexpansion")
@ZenRegister
public class Compactor
{
    @ZenMethod
    public static void addMintRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, CompactorManager.Mode.COIN));
    }
    
    @ZenMethod
    public static void addPressRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, CompactorManager.Mode.ALL));
    }
    
    @ZenMethod
    public static void addStorageRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, CompactorManager.Mode.PLATE));
    }
    
    @ZenMethod
    public static void addGearRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy, CompactorManager.Mode.GEAR));
    }
    
    @ZenMethod
    public static void removeMintRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), CompactorManager.Mode.COIN));
    }
    
    @ZenMethod
    public static void removePressRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), CompactorManager.Mode.ALL));
    }
    
    @ZenMethod
    public static void removeStorageRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), CompactorManager.Mode.PLATE));
    }
    
    @ZenMethod
    public static void removeGearRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), CompactorManager.Mode.GEAR));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private int energy;
        private CompactorManager.Mode mode;
        
        public Add(final ItemStack output, final ItemStack input, final int energy, final CompactorManager.Mode mode) {
            super("Compactor");
            this.output = output;
            this.input = input;
            this.energy = energy;
            this.mode = mode;
        }
        
        public void apply() {
            CompactorManager.addRecipe(this.energy, this.input, this.output, this.mode);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output) + " in mode: " + this.mode;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        private CompactorManager.Mode mode;
        
        public Remove(final ItemStack input, final CompactorManager.Mode mode) {
            super("Compactor");
            this.input = input;
            this.mode = mode;
        }
        
        public void apply() {
            if (!CompactorManager.recipeExists(this.input, this.mode)) {
                CraftTweakerAPI.logError("No Compactor recipe exists for: " + this.input);
                return;
            }
            CompactorManager.removeRecipe(this.input, this.mode);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input) + " in mode: " + this.mode;
        }
    }
}
