// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ChemicalPairInput;

public class ChemicalInfuserRecipe extends MachineRecipe<ChemicalPairInput, GasOutput, ChemicalInfuserRecipe>
{
    public ChemicalInfuserRecipe(final ChemicalPairInput input, final GasOutput output) {
        super(input, output);
    }
    
    public ChemicalInfuserRecipe(final GasStack leftInput, final GasStack rightInput, final GasStack output) {
        this(new ChemicalPairInput(leftInput, rightInput), new GasOutput(output));
    }
    
    @Override
    public ChemicalInfuserRecipe copy() {
        return new ChemicalInfuserRecipe(((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().copy());
    }
    
    public boolean canOperate(final GasTank leftTank, final GasTank rightTank, final GasTank outputTank) {
        return ((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)this).getInput().useGas(leftTank, rightTank, false, 1) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final GasTank leftInput, final GasTank rightInput, final GasTank outputTank, final int scale) {
        if (((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)this).getInput().useGas(leftInput, rightInput, true, scale)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, scale);
        }
    }
}
