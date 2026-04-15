// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import forestry.api.core.ILocatable;

public interface IClimateFactory
{
    IClimateTransformer createTransformer(final IClimateHousing p0);
    
    IClimateListener createListener(final ILocatable p0);
}
