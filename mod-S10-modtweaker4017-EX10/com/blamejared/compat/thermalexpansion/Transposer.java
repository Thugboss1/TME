// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thermalexpansion;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.mtlib.helpers.LogHelper;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import com.blamejared.mtlib.helpers.InputHelper;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thermalexpansion.Transposer")
@ModOnly("thermalexpansion")
@ZenRegister
public class Transposer
{
    @ZenMethod
    public static void addExtractRecipe(final ILiquidStack output, final IItemStack input, final int energy, @Optional final WeightedItemStack itemOut) {
        ItemStack stack = ItemStack.field_190927_a;
        int percent = 0;
        if (itemOut != null) {
            stack = InputHelper.toStack(itemOut.getStack());
            percent = (int)itemOut.getPercent();
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddExtract(InputHelper.toFluid(output), InputHelper.toStack(input), energy, stack, percent));
    }
    
    @ZenMethod
    public static void removeExtractRecipe(final IItemStack input) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveExtract(InputHelper.toStack(input)));
    }
    
    @ZenMethod
    public static void addFillRecipe(final IItemStack output, final IItemStack input, final ILiquidStack fluid, final int energy) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddFill(InputHelper.toFluid(fluid), InputHelper.toStack(input), energy, InputHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeFillRecipe(final IItemStack input, final ILiquidStack fluid) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveFill(InputHelper.toStack(input), InputHelper.toFluid(fluid)));
    }
    
    private static class AddExtract extends BaseAction
    {
        private FluidStack output;
        private ItemStack input;
        private int energy;
        private ItemStack itemOut;
        private int chance;
        
        public AddExtract(final FluidStack output, final ItemStack input, final int energy, final ItemStack itemOut, final int chance) {
            super("Transposer Extract");
            this.output = output;
            this.input = input;
            this.energy = energy;
            this.itemOut = itemOut;
            this.chance = chance;
        }
        
        public void apply() {
            TransposerManager.addExtractRecipe(this.energy, this.input, this.itemOut, this.output, this.chance, false);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.output);
        }
    }
    
    private static class RemoveExtract extends BaseAction
    {
        private ItemStack input;
        
        public RemoveExtract(final ItemStack input) {
            super("Transposer Extract");
            this.input = input;
        }
        
        public void apply() {
            if (!TransposerManager.extractRecipeExists(this.input)) {
                CraftTweakerAPI.logError("No Transposer Extraction recipe exists for: " + this.input);
                return;
            }
            TransposerManager.removeExtractRecipe(this.input);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
    
    private static class AddFill extends BaseAction
    {
        private FluidStack fluid;
        private ItemStack input;
        private int energy;
        private ItemStack output;
        
        public AddFill(final FluidStack output, final ItemStack input, final int energy, final ItemStack itemOut) {
            super("Transposer Fill");
            this.fluid = output;
            this.input = input;
            this.energy = energy;
            this.output = itemOut;
        }
        
        public void apply() {
            TransposerManager.addFillRecipe(this.energy, this.input, this.output, this.fluid, false);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.fluid);
        }
    }
    
    private static class RemoveFill extends BaseAction
    {
        private ItemStack input;
        private FluidStack fluid;
        
        public RemoveFill(final ItemStack input, final FluidStack fluid) {
            super("Transposer Fill");
            this.input = input;
            this.fluid = fluid;
        }
        
        public void apply() {
            if (!TransposerManager.fillRecipeExists(this.input, this.fluid)) {
                CraftTweakerAPI.logError("No Transposer Fill recipe exists for: " + this.input);
                return;
            }
            TransposerManager.removeFillRecipe(this.input, this.fluid);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.input);
        }
    }
}
