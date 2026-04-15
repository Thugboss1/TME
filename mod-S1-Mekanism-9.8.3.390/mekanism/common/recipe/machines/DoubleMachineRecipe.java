// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.DoubleMachineInput;

public abstract class DoubleMachineRecipe<RECIPE extends DoubleMachineRecipe<RECIPE>> extends MachineRecipe<DoubleMachineInput, ItemStackOutput, RECIPE>
{
    public DoubleMachineRecipe(final DoubleMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public DoubleMachineRecipe(final ItemStack input, final ItemStack extra, final ItemStack output) {
        this(new DoubleMachineInput(input, extra), new ItemStackOutput(output));
    }
    
    public boolean inputMatches(final NonNullList<ItemStack> inventory, final int inputIndex, final int extraIndex) {
        return this.getInput().useItem(inventory, inputIndex, false) && this.getInput().useExtra(inventory, extraIndex, false);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final int inputIndex, final int extraIndex, final int outputIndex) {
        return this.inputMatches(inventory, inputIndex, extraIndex) && this.getOutput().applyOutputs(inventory, outputIndex, false);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final int inputIndex, final int extraIndex, final int outputIndex) {
        if (this.getInput().useItem(inventory, inputIndex, true) && this.getInput().useExtra(inventory, extraIndex, true)) {
            this.getOutput().applyOutputs(inventory, outputIndex, true);
        }
    }
}
