// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api;

import appeng.api.exceptions.FailedConnectionException;
import appeng.me.GridConnection;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.IGridConnection;
import appeng.me.GridNode;
import appeng.util.Platform;
import com.google.common.base.Preconditions;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridBlock;
import appeng.api.networking.IGridHelper;

public class ApiGrid implements IGridHelper
{
    @Override
    public IGridNode createGridNode(final IGridBlock blk) {
        Preconditions.checkNotNull((Object)blk);
        if (Platform.isClient()) {
            throw new IllegalStateException("Grid features for " + blk + " are server side only.");
        }
        return new GridNode(blk);
    }
    
    @Override
    public IGridConnection createGridConnection(final IGridNode a, final IGridNode b) throws FailedConnectionException {
        Preconditions.checkNotNull((Object)a);
        Preconditions.checkNotNull((Object)b);
        return GridConnection.create(a, b, AEPartLocation.INTERNAL);
    }
}
