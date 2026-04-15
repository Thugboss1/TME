// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import net.minecraftforge.fluids.FluidStack;

public interface IFilterFluid
{
    public static final IFilterFluid nullFilter = fluid -> true;
    
    boolean allowFluid(final FluidStack p0);
}
