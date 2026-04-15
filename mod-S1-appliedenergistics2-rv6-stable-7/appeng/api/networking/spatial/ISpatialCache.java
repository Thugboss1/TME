// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.spatial;

import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridCache;

public interface ISpatialCache extends IGridCache
{
    boolean hasRegion();
    
    boolean isValidRegion();
    
    DimensionalCoord getMin();
    
    DimensionalCoord getMax();
    
    long requiredPower();
    
    float currentEfficiency();
}
