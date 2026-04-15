// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridHost;

public interface IGridProxyable extends IGridHost
{
    AENetworkProxy getProxy();
    
    DimensionalCoord getLocation();
    
    void gridChanged();
}
