// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.core.util.helpers.MathHelper;
import net.minecraftforge.fluids.FluidStack;
import gnu.trove.map.hash.TObjectIntHashMap;
import cofh.core.fluid.FluidTankCore;

public class FluidTankGrid extends FluidTankCore
{
    public int fluidThroughput;
    public int fluidPerDuct;
    public GridFluid myMaster;
    static TObjectIntHashMap<String> fluidFlowrate;
    
    public FluidTankGrid(final int capacity, final GridFluid theGrid) {
        super(capacity);
        this.fluidThroughput = 120;
        this.fluidPerDuct = 3000;
        this.myMaster = theGrid;
    }
    
    public void setCapacity(final int capacity) {
        this.capacity = capacity;
        if (this.fluid != null) {
            this.fluid.amount = Math.min(this.fluid.amount, capacity);
        }
    }
    
    public void setFluid(final FluidStack fluid) {
        if (fluid != null) {
            this.setFluidData(fluid);
        }
        super.setFluid(fluid);
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (this.fluid == null && resource != null) {
            this.setFluidData(resource);
        }
        return this.myMaster.trackIn(super.fill(resource, doFill), !doFill);
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        final FluidStack drain = super.drain(maxDrain, doDrain);
        if (doDrain && drain != null) {
            this.myMaster.trackOut(drain.amount, false);
        }
        return drain;
    }
    
    public void setFluidData(final FluidStack fluid) {
        if (fluid != null) {
            final int viscosity = Math.max(fluid.getFluid().getViscosity(), 100);
            this.fluidThroughput = MathHelper.clamp(120000 / viscosity, 80, 600);
            if (FluidTankGrid.fluidFlowrate.containsKey((Object)fluid.getFluid().getName())) {
                this.fluidThroughput = FluidTankGrid.fluidFlowrate.get((Object)fluid.getFluid().getName());
            }
            this.fluidThroughput *= (int)this.myMaster.getThroughPutModifier();
            this.fluidPerDuct = Math.min(25 * this.fluidThroughput, this.myMaster.getMaxFluidPerDuct());
        }
        this.myMaster.fluidChanged();
    }
    
    static {
        (FluidTankGrid.fluidFlowrate = (TObjectIntHashMap<String>)new TObjectIntHashMap()).put((Object)"steam", 600);
    }
}
