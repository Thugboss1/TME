// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import net.minecraftforge.fluids.FluidTank;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class FluidOutput extends MachineOutput<FluidOutput>
{
    public FluidStack output;
    
    public FluidOutput(final FluidStack stack) {
        this.output = stack;
    }
    
    public FluidOutput() {
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.output = FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("output"));
    }
    
    @Override
    public FluidOutput copy() {
        return new FluidOutput(this.output.copy());
    }
    
    public boolean applyOutputs(final FluidTank fluidTank, final boolean doEmit) {
        if (fluidTank.fill(this.output, false) > 0) {
            fluidTank.fill(this.output, doEmit);
            return true;
        }
        return false;
    }
}
