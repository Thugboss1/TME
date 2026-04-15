// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraftforge.fluids.FluidStack;

public interface ISustainedTank
{
    void setFluidStack(final FluidStack p0, final Object... p1);
    
    FluidStack getFluidStack(final Object... p0);
    
    boolean hasTank(final Object... p0);
}
