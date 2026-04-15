// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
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

@ZenClass("mods.thermalexpansion.Infuser")
@ModOnly("thermalexpansion")
@ZenRegister
public class Infuser
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), energy));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private int energy;
        
        public Add(final ItemStack output, final ItemStack input, final int energy) {
            super("Infuser");
            this.output = output;
            this.input = input;
            this.energy = energy;
        }
        
        public void apply() {
            ChargerManager.addRecipe(this.energy, this.input, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("Infuser");
            this.input = input;
        }
        
        public void apply() {
            if (!ChargerManager.recipeExists(this.input)) {
                CraftTweakerAPI.logError("No Infuser recipe exists for: " + this.input);
                return;
            }
            ChargerManager.removeRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
}
