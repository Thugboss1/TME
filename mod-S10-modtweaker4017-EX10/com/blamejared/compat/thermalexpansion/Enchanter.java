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
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Enchanter")
@ModOnly("thermalexpansion")
@ZenRegister
public class Enchanter
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final IItemStack secondInput, final int energy, final int experience, final boolean empowered) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), InputHelper.toStack(input), InputHelper.toStack(secondInput), energy, experience, empowered ? EnchanterManager.Type.EMPOWERED : EnchanterManager.Type.STANDARD));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input, final IItemStack secondInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), InputHelper.toStack(secondInput)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private ItemStack input;
        private ItemStack inputSecondary;
        private int energy;
        private int experience;
        private EnchanterManager.Type type;
        
        public Add(final ItemStack output, final ItemStack input, final ItemStack inputSecondary, final int energy, final int experience, final EnchanterManager.Type type) {
            super("Enchanter");
            this.output = output;
            this.input = input;
            this.inputSecondary = inputSecondary;
            this.energy = energy;
            this.experience = experience;
            this.type = type;
        }
        
        public void apply() {
            EnchanterManager.addRecipe(this.energy, this.input, this.inputSecondary, this.output, this.experience, this.type);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input) + " and " + LogHelper.getStackDescription((Object)this.inputSecondary);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        private ItemStack inputSecondary;
        
        public Remove(final ItemStack input, final ItemStack inputSecondary) {
            super("Enchanter");
            this.input = input;
            this.inputSecondary = inputSecondary;
        }
        
        public void apply() {
            if (!EnchanterManager.recipeExists(this.input, this.inputSecondary)) {
                CraftTweakerAPI.logError("No Enchanter recipe exists for: " + this.input + " and " + this.inputSecondary);
                return;
            }
            EnchanterManager.removeRecipe(this.input, this.inputSecondary);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input) + " and " + LogHelper.getStackDescription((Object)this.inputSecondary);
        }
    }
}
