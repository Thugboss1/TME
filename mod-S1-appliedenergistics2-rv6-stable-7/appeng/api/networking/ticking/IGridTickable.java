// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.ticking;

import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;

public interface IGridTickable
{
    @Nonnull
    TickingRequest getTickingRequest(@Nonnull final IGridNode p0);
    
    @Nonnull
    TickRateModulation tickingRequest(@Nonnull final IGridNode p0, final int p1);
}
