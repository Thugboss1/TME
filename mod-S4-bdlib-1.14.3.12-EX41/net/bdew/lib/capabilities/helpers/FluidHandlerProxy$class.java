// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;

public abstract class FluidHandlerProxy$class
{
    public static IFluidTankProperties[] getTankProperties(final FluidHandlerProxy $this) {
        return $this.base().getTankProperties();
    }
    
    public static FluidStack drain(final FluidHandlerProxy $this, final FluidStack resource, final boolean doDrain) {
        return $this.base().drain(resource, doDrain);
    }
    
    public static FluidStack drain(final FluidHandlerProxy $this, final int maxDrain, final boolean doDrain) {
        return $this.base().drain(maxDrain, doDrain);
    }
    
    public static int fill(final FluidHandlerProxy $this, final FluidStack resource, final boolean doFill) {
        return $this.base().fill(resource, doFill);
    }
    
    public static void $init$(final FluidHandlerProxy $this) {
    }
}
