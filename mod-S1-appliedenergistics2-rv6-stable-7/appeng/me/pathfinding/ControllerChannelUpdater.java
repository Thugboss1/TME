// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.pathfinding;

import appeng.me.GridConnection;
import appeng.api.networking.IGridConnection;
import appeng.me.GridNode;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridConnectionVisitor;

public class ControllerChannelUpdater implements IGridConnectionVisitor
{
    @Override
    public boolean visitNode(final IGridNode n) {
        final GridNode gn = (GridNode)n;
        gn.finalizeChannels();
        return true;
    }
    
    @Override
    public void visitConnection(final IGridConnection gcc) {
        final GridConnection gc = (GridConnection)gcc;
        gc.finalizeChannels();
    }
}
