// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.ticking;

import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridCache;

public interface ITickManager extends IGridCache
{
    boolean alertDevice(@Nonnull final IGridNode p0);
    
    boolean sleepDevice(@Nonnull final IGridNode p0);
    
    boolean wakeDevice(@Nonnull final IGridNode p0);
}
