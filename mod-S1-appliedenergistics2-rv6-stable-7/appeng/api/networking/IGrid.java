// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import appeng.api.util.IReadOnlyCollection;
import appeng.api.networking.events.MENetworkEvent;
import javax.annotation.Nonnull;

public interface IGrid
{
    @Nonnull
     <C extends IGridCache> C getCache(@Nonnull final Class<? extends IGridCache> p0);
    
    @Nonnull
    MENetworkEvent postEvent(@Nonnull final MENetworkEvent p0);
    
    @Nonnull
    MENetworkEvent postEventTo(@Nonnull final IGridNode p0, @Nonnull final MENetworkEvent p1);
    
    @Nonnull
    IReadOnlyCollection<Class<? extends IGridHost>> getMachinesClasses();
    
    @Nonnull
    IMachineSet getMachines(@Nonnull final Class<? extends IGridHost> p0);
    
    @Nonnull
    IReadOnlyCollection<IGridNode> getNodes();
    
    boolean isEmpty();
    
    @Nonnull
    IGridNode getPivot();
}
