// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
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

@ZenClass("mods.thermalexpansion.RedstoneFurnace")
@ModOnly("thermalexpansion")
@ZenRegister
public class RedstoneFurnace
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy));
    }
    
    @ZenMethod
    public static void addPyrolysisRecipe(final IItemStack output, final IItemStack input, final int energy, final int creosote) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddPyrolysis(InputHelper.toStack(output), InputHelper.toStack(input), energy, creosote));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    @ZenMethod
    public static void removePyrolysisRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemovePyrolysis(InputHelper.toStack(input)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private int energy;
        
        public Add(final ItemStack output, final ItemStack input, final int energy) {
            super("RedstoneFurnace");
            this.output = output;
            this.input = input;
            this.energy = energy;
        }
        
        public void apply() {
            FurnaceManager.addRecipe(this.energy, this.input, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class AddPyrolysis extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private int energy;
        private int creosote;
        
        public AddPyrolysis(final ItemStack output, final ItemStack input, final int energy, final int creosote) {
            super("RedstoneFurnace");
            this.output = output;
            this.input = input;
            this.energy = energy;
            this.creosote = creosote;
        }
        
        public void apply() {
            FurnaceManager.addRecipePyrolysis(this.energy, this.input, this.output, this.creosote);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("RedstoneFurnace");
            this.input = input;
        }
        
        public void apply() {
            if (!FurnaceManager.recipeExists(this.input, false)) {
                CraftTweakerAPI.logError("No Furnace recipe exists for: " + this.input);
                return;
            }
            FurnaceManager.removeRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
    
    private static class RemovePyrolysis extends BaseAction
    {
        private ItemStack input;
        
        public RemovePyrolysis(final ItemStack input) {
            super("RedstoneFurnace");
            this.input = input;
        }
        
        public void apply() {
            if (!FurnaceManager.recipeExists(this.input, true)) {
                CraftTweakerAPI.logError("No Furnace Pyrolysis recipe exists for: " + this.input);
                return;
            }
            FurnaceManager.removeRecipePyrolysis(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
}
