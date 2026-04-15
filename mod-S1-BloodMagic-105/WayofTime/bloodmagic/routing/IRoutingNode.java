// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.world.World;

public interface IRoutingNode
{
    void connectMasterToRemainingNode(final World p0, final List<BlockPos> p1, final IMasterRoutingNode p2);
    
    BlockPos getBlockPos();
    
    List<BlockPos> getConnected();
    
    BlockPos getMasterPos();
    
    boolean isConnectionEnabled(final BlockPos p0);
    
    boolean isMaster(final IMasterRoutingNode p0);
    
    void addConnection(final BlockPos p0);
    
    void removeConnection(final BlockPos p0);
    
    void removeAllConnections();
}
