// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.pathfinding;

import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import appeng.api.util.IReadOnlyCollection;

public interface IPathItem
{
    IPathItem getControllerRoute();
    
    void setControllerRoute(final IPathItem p0, final boolean p1);
    
    boolean canSupportMoreChannels();
    
    IReadOnlyCollection<IPathItem> getPossibleOptions();
    
    void incrementChannelCount(final int p0);
    
    EnumSet<GridFlags> getFlags();
    
    void finalizeChannels();
}
