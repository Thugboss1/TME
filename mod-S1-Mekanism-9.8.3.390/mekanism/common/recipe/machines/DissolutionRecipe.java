// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import net.minecraft.util.NonNullList;
import mekanism.api.gas.GasStack;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ItemStackInput;

public class DissolutionRecipe extends MachineRecipe<ItemStackInput, GasOutput, DissolutionRecipe>
{
    public DissolutionRecipe(final ItemStackInput input, final GasOutput output) {
        super(input, output);
    }
    
    public DissolutionRecipe(final ItemStack input, final GasStack output) {
        this(new ItemStackInput(input), new GasOutput(output));
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final GasTank outputTank) {
        return ((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().useItemStackFromInventory(inventory, 1, false) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final GasTank outputTank) {
        if (((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().useItemStackFromInventory(inventory, 1, true)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, 1);
        }
    }
    
    @Override
    public DissolutionRecipe copy() {
        return new DissolutionRecipe(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().copy());
    }
}
