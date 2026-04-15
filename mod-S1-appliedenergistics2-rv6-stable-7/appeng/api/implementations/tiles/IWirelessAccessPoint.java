// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.tiles;

import appeng.api.networking.IGrid;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.security.IActionHost;

public interface IWirelessAccessPoint extends IActionHost
{
    DimensionalCoord getLocation();
    
    double getRange();
    
    boolean isActive();
    
    IGrid getGrid();
}
