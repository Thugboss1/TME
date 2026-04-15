// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import java.util.Collection;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;

public interface IClimateHelper
{
    boolean isWithinLimits(final EnumTemperature p0, final EnumHumidity p1, final EnumTemperature p2, final EnumTolerance p3, final EnumHumidity p4, final EnumTolerance p5);
    
    boolean isWithinLimits(final EnumTemperature p0, final EnumTemperature p1, final EnumTolerance p2);
    
    boolean isWithinLimits(final EnumHumidity p0, final EnumHumidity p1, final EnumTolerance p2);
    
    Collection<EnumHumidity> getToleratedHumidity(final EnumHumidity p0, final EnumTolerance p1);
    
    Collection<EnumTemperature> getToleratedTemperature(final EnumTemperature p0, final EnumTolerance p1);
    
    String toDisplay(final EnumTemperature p0);
    
    String toDisplay(final EnumHumidity p0);
}
