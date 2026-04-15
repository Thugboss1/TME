// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IAlleleSpecies;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import forestry.api.genetics.IAlleleSpeciesBuilder;

public interface IAlleleFlowerSpeciesBuilder extends IAlleleSpeciesBuilder
{
    IAlleleFlowerSpecies build();
    
    IAlleleFlowerSpeciesBuilder setPH(final EnumAcidity p0);
    
    IAlleleFlowerSpeciesBuilder setMoisture(final EnumMoisture p0);
}
