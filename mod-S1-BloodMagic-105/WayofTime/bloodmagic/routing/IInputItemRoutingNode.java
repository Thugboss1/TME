// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.EnumFacing;

public interface IInputItemRoutingNode extends IItemRoutingNode
{
    boolean isInput(final EnumFacing p0);
    
    IItemFilter getInputFilterForSide(final EnumFacing p0);
}
