// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import appeng.api.util.AEPartLocation;
import javax.annotation.Nonnull;

public interface IGridConnection
{
    @Nonnull
    IGridNode getOtherSide(final IGridNode p0);
    
    @Nonnull
    AEPartLocation getDirection(final IGridNode p0);
    
    void destroy();
    
    @Nonnull
    IGridNode a();
    
    @Nonnull
    IGridNode b();
    
    boolean hasDirection();
    
    int getUsedChannels();
}
