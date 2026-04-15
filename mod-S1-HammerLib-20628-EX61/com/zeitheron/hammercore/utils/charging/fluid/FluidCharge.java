// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.fluid;

import net.minecraftforge.fluids.FluidStack;
import com.zeitheron.hammercore.utils.charging.AbstractCharge;

public class FluidCharge extends AbstractCharge
{
    public FluidStack fluid;
    
    public FluidCharge(final FluidStack fluid) {
        this.fluid = fluid;
    }
    
    public FluidCharge discharge(final int amt) {
        final FluidCharge fc = this.copy();
        if (fc.fluid != null) {
            final FluidStack fluid = fc.fluid;
            fluid.amount -= amt;
        }
        return fc;
    }
    
    @Override
    public boolean containsCharge() {
        return this.fluid != null && this.fluid.amount > 0;
    }
    
    @Override
    public FluidCharge copy() {
        return new FluidCharge((this.fluid == null) ? null : this.fluid.copy());
    }
}
