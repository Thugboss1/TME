// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.acclimatiser;

import forestry.api.genetics.IChromosomeType;

public interface IAcclimatiserManager
{
    void addTolerance(final IChromosomeType p0, final IToleranceType p1);
    
    IToleranceType getTemperatureToleranceType();
    
    IToleranceType getHumidityToleranceType();
}
