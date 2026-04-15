// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraftforge.fluids.FluidStack;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;

public final class FluidHandlerNull$ implements IFluidHandler
{
    public static final FluidHandlerNull$ MODULE$;
    
    static {
        new FluidHandlerNull$();
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return (IFluidTankProperties[])Array$.MODULE$.empty(ClassTag$.MODULE$.apply((Class)IFluidTankProperties.class));
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        return null;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return null;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    private FluidHandlerNull$() {
        MODULE$ = this;
    }
}
