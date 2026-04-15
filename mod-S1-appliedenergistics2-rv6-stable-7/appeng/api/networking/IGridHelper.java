// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import appeng.api.exceptions.FailedConnectionException;
import javax.annotation.Nonnull;

public interface IGridHelper
{
    @Nonnull
    IGridNode createGridNode(@Nonnull final IGridBlock p0);
    
    @Nonnull
    IGridConnection createGridConnection(@Nonnull final IGridNode p0, @Nonnull final IGridNode p1) throws FailedConnectionException;
}
