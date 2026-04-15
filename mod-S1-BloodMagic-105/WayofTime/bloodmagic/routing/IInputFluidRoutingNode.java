// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.EnumFacing;

public interface IInputFluidRoutingNode extends IFluidRoutingNode
{
    boolean isFluidInput(final EnumFacing p0);
    
    IFluidFilter getInputFluidFilterForSide(final EnumFacing p0);
}
