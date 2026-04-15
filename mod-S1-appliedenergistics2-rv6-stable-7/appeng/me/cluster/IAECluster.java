// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster;

import appeng.api.networking.IGridHost;
import java.util.Iterator;

public interface IAECluster
{
    void updateStatus(final boolean p0);
    
    void destroy();
    
    Iterator<IGridHost> getTiles();
}
