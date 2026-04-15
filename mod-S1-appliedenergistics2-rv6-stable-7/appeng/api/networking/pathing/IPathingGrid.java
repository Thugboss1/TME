// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.pathing;

import javax.annotation.Nonnull;
import appeng.api.networking.IGridCache;

public interface IPathingGrid extends IGridCache
{
    boolean isNetworkBooting();
    
    @Nonnull
    ControllerState getControllerState();
    
    void repath();
}
