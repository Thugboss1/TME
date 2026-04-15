// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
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

@ZenClass("mods.thermalexpansion.Imbuer")
@ModOnly("thermalexpansion")
@ZenRegister
public class Imbuer
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final IItemStack input, final ILiquidStack inputFluid, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toFluid(output), InputHelper.toStack(input), InputHelper.toFluid(inputFluid), energy));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input, final ILiquidStack secondInput) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), InputHelper.toFluid(secondInput)));
    }
    
    private static class Add extends BaseAction
    {
        private FluidStack output;
        private ItemStack input;
        private FluidStack inputFluid;
        private int energy;
        
        public Add(final FluidStack output, final ItemStack input, final FluidStack inputFluid, final int energy) {
            super("Imbuer");
            this.output = output;
            this.input = input;
            this.inputFluid = inputFluid;
            this.energy = energy;
        }
        
        public void apply() {
            BrewerManager.addRecipe(this.energy, this.input, this.inputFluid, this.output);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input) + " and " + LogHelper.getStackDescription(this.inputFluid);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        private FluidStack fluid;
        
        public Remove(final ItemStack input, final FluidStack fluid) {
            super("Imbuer");
            this.input = input;
            this.fluid = fluid;
        }
        
        public void apply() {
            if (!BrewerManager.recipeExists(this.input, this.fluid)) {
                CraftTweakerAPI.logError("No Imbuer recipe exists for: " + this.input + " and " + this.fluid);
                return;
            }
            BrewerManager.removeRecipe(this.input, this.fluid);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input) + " and " + LogHelper.getStackDescription(this.fluid);
        }
    }
}
