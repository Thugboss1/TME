// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidStack;

public interface IFluidInterface
{
    int fill(final FluidStack p0, final boolean p1);
    
    FluidStack drain(final FluidStack p0, final boolean p1);
    
    FluidStack drain(final int p0, final boolean p1);
    
    FluidTankInfo[] getTankInfo();
}
