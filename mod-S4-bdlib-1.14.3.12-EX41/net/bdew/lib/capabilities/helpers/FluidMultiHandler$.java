// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.collection.immutable.List;

public final class FluidMultiHandler$
{
    public static final FluidMultiHandler$ MODULE$;
    
    static {
        new FluidMultiHandler$();
    }
    
    public IFluidHandler wrap(final List<IFluidHandler> handlers) {
        return (IFluidHandler)((handlers.length() == 1) ? handlers.head() : new FluidMultiHandler(handlers));
    }
    
    private FluidMultiHandler$() {
        MODULE$ = this;
    }
}
