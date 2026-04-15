// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.EnumFacing;

public interface IOutputFluidRoutingNode extends IFluidRoutingNode
{
    boolean isFluidOutput(final EnumFacing p0);
    
    IFluidFilter getOutputFluidFilterForSide(final EnumFacing p0);
}
