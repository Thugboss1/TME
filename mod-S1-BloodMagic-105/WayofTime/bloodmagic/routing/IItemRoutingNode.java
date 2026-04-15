// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.EnumFacing;

public interface IItemRoutingNode extends IRoutingNode
{
    boolean isInventoryConnectedToSide(final EnumFacing p0);
    
    int getPriority(final EnumFacing p0);
}
