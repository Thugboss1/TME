// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.pathfinding;

import appeng.me.GridConnection;
import appeng.api.networking.IGridConnection;
import appeng.me.GridNode;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridConnectionVisitor;

public class AdHocChannelUpdater implements IGridConnectionVisitor
{
    private final int usedChannels;
    
    public AdHocChannelUpdater(final int used) {
        this.usedChannels = used;
    }
    
    @Override
    public boolean visitNode(final IGridNode n) {
        final GridNode gn = (GridNode)n;
        gn.setControllerRoute(null, true);
        gn.incrementChannelCount(this.usedChannels);
        gn.finalizeChannels();
        return true;
    }
    
    @Override
    public void visitConnection(final IGridConnection gcc) {
        final GridConnection gc = (GridConnection)gcc;
        gc.setControllerRoute(null, true);
        gc.incrementChannelCount(this.usedChannels);
        gc.finalizeChannels();
    }
}
