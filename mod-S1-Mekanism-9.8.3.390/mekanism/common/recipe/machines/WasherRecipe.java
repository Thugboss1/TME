// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityChemicalWasher;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.GasInput;

public class WasherRecipe extends MachineRecipe<GasInput, GasOutput, WasherRecipe>
{
    public FluidInput waterInput;
    
    public WasherRecipe(final GasInput input, final GasOutput output) {
        super(input, output);
        this.waterInput = new FluidInput(new FluidStack(FluidRegistry.WATER, TileEntityChemicalWasher.WATER_USAGE));
    }
    
    public WasherRecipe(final GasStack input, final GasStack output) {
        this(new GasInput(input), new GasOutput(output));
    }
    
    @Override
    public WasherRecipe copy() {
        return new WasherRecipe(((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().copy());
    }
    
    public boolean canOperate(final GasTank inputTank, final FluidTank fluidTank, final GasTank outputTank) {
        return ((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, false, 1) && this.waterInput.useFluid(fluidTank, false, 1) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final GasTank inputTank, final FluidTank fluidTank, final GasTank outputTank, final int scale) {
        if (((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, true, scale) && this.waterInput.useFluid(fluidTank, true, scale)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, scale);
        }
    }
}
