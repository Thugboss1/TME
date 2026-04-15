// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IIndividual;

public interface IClimatePlugin<T extends IIndividual>
{
    EnumTolerance getTemperatureTolerance(final T p0);
    
    EnumTolerance getHumidityTolerance(final T p0);
    
    boolean showHumiditySection();
}
