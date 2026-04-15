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

public class OxidationRecipe extends MachineRecipe<ItemStackInput, GasOutput, OxidationRecipe>
{
    public OxidationRecipe(final ItemStackInput input, final GasOutput output) {
        super(input, output);
    }
    
    public OxidationRecipe(final ItemStack input, final GasStack output) {
        this(new ItemStackInput(input), new GasOutput(output));
    }
    
    @Override
    public OxidationRecipe copy() {
        return new OxidationRecipe(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().copy());
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final GasTank outputTank) {
        return ((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().useItemStackFromInventory(inventory, 0, false) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final GasTank outputTank) {
        if (((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().useItemStackFromInventory(inventory, 0, true)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, 1);
        }
    }
}
