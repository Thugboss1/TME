// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAlleleSpeciesBuilder;

public interface IAlleleButterflySpeciesBuilder extends IAlleleSpeciesBuilder
{
    IAlleleButterflySpecies build();
    
    IAlleleButterflySpeciesBuilder setRarity(final float p0);
    
    IAlleleButterflySpeciesBuilder setFlightDistance(final float p0);
    
    IAlleleButterflySpeciesBuilder setNocturnal();
}
