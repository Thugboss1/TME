// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import mekanism.api.gas.GasTank;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasStack;

public class GasOutput extends MachineOutput<GasOutput>
{
    public GasStack output;
    
    public GasOutput(final GasStack stack) {
        this.output = stack;
    }
    
    public GasOutput() {
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.output = GasStack.readFromNBT(nbtTags.func_74775_l("output"));
    }
    
    @Override
    public GasOutput copy() {
        return new GasOutput(this.output.copy());
    }
    
    public boolean applyOutputs(final GasTank gasTank, final boolean doEmit, final int scale) {
        if (gasTank.canReceive(this.output.getGas()) && gasTank.getNeeded() >= this.output.amount * scale) {
            gasTank.receive(this.output.copy().withAmount(this.output.amount * scale), doEmit);
            return true;
        }
        return false;
    }
}
