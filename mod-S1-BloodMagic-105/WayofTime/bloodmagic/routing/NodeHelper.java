// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class NodeHelper
{
    public static boolean isNodeConnectionEnabled(final World world, final IRoutingNode node, final BlockPos testPos) {
        if (!node.isConnectionEnabled(testPos)) {
            return false;
        }
        final TileEntity tile = world.func_175625_s(testPos);
        if (!(tile instanceof IRoutingNode)) {
            return false;
        }
        final IRoutingNode testNode = (IRoutingNode)tile;
        return testNode.isConnectionEnabled(node.getBlockPos());
    }
}
