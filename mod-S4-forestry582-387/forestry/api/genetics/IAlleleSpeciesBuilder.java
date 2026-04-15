// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;

public interface IAlleleSpeciesBuilder
{
    IAlleleSpecies build();
    
    IAlleleSpeciesBuilder setTemperature(final EnumTemperature p0);
    
    IAlleleSpeciesBuilder setHumidity(final EnumHumidity p0);
    
    IAlleleSpeciesBuilder setHasEffect();
    
    IAlleleSpeciesBuilder setIsSecret();
    
    IAlleleSpeciesBuilder setIsNotCounted();
    
    void setComplexity(final int p0);
}
