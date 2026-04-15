// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.ItemStackInput;

public abstract class BasicMachineRecipe<RECIPE extends BasicMachineRecipe<RECIPE>> extends MachineRecipe<ItemStackInput, ItemStackOutput, RECIPE>
{
    public BasicMachineRecipe(final ItemStackInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public BasicMachineRecipe(final ItemStack input, final ItemStack output) {
        this(new ItemStackInput(input), new ItemStackOutput(output));
    }
    
    public boolean inputMatches(final NonNullList<ItemStack> inventory, final int inputIndex) {
        return this.getInput().useItemStackFromInventory(inventory, inputIndex, false);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex) {
        return this.inputMatches(inventory, inputIndex) && this.getOutput().applyOutputs(inventory, outputIndex, false);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex) {
        if (this.getInput().useItemStackFromInventory(inventory, inputIndex, true)) {
            this.getOutput().applyOutputs(inventory, outputIndex, true);
        }
    }
}
