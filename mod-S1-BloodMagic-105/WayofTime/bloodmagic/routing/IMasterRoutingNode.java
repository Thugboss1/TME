// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.math.BlockPos;
import java.util.List;

public interface IMasterRoutingNode extends IRoutingNode
{
    boolean isConnected(final List<BlockPos> p0, final BlockPos p1);
    
    void addNodeToList(final IRoutingNode p0);
    
    void addConnections(final BlockPos p0, final List<BlockPos> p1);
    
    void addConnection(final BlockPos p0, final BlockPos p1);
    
    void removeConnection(final BlockPos p0, final BlockPos p1);
}
