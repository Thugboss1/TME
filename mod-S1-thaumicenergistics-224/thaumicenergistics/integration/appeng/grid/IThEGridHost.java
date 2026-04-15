// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.grid;

import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridHost;

public interface IThEGridHost extends IGridHost
{
    DimensionalCoord getLocation();
    
    void gridChanged();
}
