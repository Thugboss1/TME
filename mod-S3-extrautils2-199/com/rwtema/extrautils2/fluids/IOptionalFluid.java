// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import net.minecraftforge.fluids.FluidStack;

public interface IOptionalFluid
{
    boolean isPresent();
    
    FluidStack createStack(final int p0);
    
    boolean matches(final FluidStack p0);
}
