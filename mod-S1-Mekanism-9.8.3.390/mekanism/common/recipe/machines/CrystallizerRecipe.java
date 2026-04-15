// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.util.NonNullList;
import mekanism.api.gas.GasTank;
import net.minecraft.item.ItemStack;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.GasInput;

public class CrystallizerRecipe extends MachineRecipe<GasInput, ItemStackOutput, CrystallizerRecipe>
{
    public CrystallizerRecipe(final GasInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public CrystallizerRecipe(final GasStack input, final ItemStack output) {
        this(new GasInput(input), new ItemStackOutput(output));
    }
    
    public boolean canOperate(final GasTank gasTank, final NonNullList<ItemStack> inventory) {
        return ((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(gasTank, false, 1) && ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().applyOutputs(inventory, 1, false);
    }
    
    public void operate(final GasTank inputTank, final NonNullList<ItemStack> inventory) {
        if (((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, true, 1)) {
            ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().applyOutputs(inventory, 1, true);
        }
    }
    
    @Override
    public CrystallizerRecipe copy() {
        return new CrystallizerRecipe(((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
