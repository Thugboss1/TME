// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import java.util.Map;
import javax.annotation.Nonnull;

public interface IGridCacheRegistry
{
    void registerGridCache(@Nonnull final Class<? extends IGridCache> p0, @Nonnull final Class<? extends IGridCache> p1);
    
    Map<Class<? extends IGridCache>, IGridCache> createCacheInstance(final IGrid p0);
}
