// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Crucible")
@ModOnly("thermalexpansion")
@ZenRegister
public class Crucible
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final IItemStack input, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toStack(input), energy));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input)));
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private ItemStack input;
        private int energy;
        
        public Add(final FluidStack output, final ItemStack input, final int energy) {
            super("Crucible");
            this.output = output;
            this.input = input;
            this.energy = energy;
        }
        
        public void apply() {
            CrucibleManager.addRecipe(this.energy, this.input, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        
        public Remove(final ItemStack input) {
            super("Crucible");
            this.input = input;
        }
        
        public void apply() {
            if (!CrucibleManager.recipeExists(this.input)) {
                CraftTweakerAPI.logError("No Crucible recipe exists for: " + this.input);
                return;
            }
            CrucibleManager.removeRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
}
