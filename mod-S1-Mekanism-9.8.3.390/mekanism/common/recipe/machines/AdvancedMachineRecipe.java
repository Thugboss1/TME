// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import net.minecraft.util.NonNullList;
import mekanism.api.gas.Gas;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;

public abstract class AdvancedMachineRecipe<RECIPE extends AdvancedMachineRecipe<RECIPE>> extends MachineRecipe<AdvancedMachineInput, ItemStackOutput, RECIPE>
{
    public AdvancedMachineRecipe(final AdvancedMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public AdvancedMachineRecipe(final ItemStack input, final Gas gas, final ItemStack output) {
        this(new AdvancedMachineInput(input, gas), new ItemStackOutput(output));
    }
    
    public boolean inputMatches(final NonNullList<ItemStack> inventory, final int inputIndex, final GasTank gasTank, final int amount) {
        return this.getInput().useItem(inventory, inputIndex, false) && this.getInput().useSecondary(gasTank, amount, false);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex, final GasTank gasTank, final int amount) {
        return this.inputMatches(inventory, inputIndex, gasTank, amount) && this.getOutput().applyOutputs(inventory, outputIndex, false);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex, final GasTank gasTank, final int needed) {
        if (this.getInput().useItem(inventory, inputIndex, true) && this.getInput().useSecondary(gasTank, needed, true)) {
            this.getOutput().applyOutputs(inventory, outputIndex, true);
        }
    }
}
