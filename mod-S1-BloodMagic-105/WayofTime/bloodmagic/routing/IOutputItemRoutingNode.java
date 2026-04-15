// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.EnumFacing;

public interface IOutputItemRoutingNode extends IItemRoutingNode
{
    boolean isOutput(final EnumFacing p0);
    
    IItemFilter getOutputFilterForSide(final EnumFacing p0);
}
