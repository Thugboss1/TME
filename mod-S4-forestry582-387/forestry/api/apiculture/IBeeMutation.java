// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IMutation;

public interface IBeeMutation extends IMutation
{
    IBeeRoot getRoot();
    
    float getChance(final IBeeHousing p0, final IAlleleBeeSpecies p1, final IAlleleBeeSpecies p2, final IBeeGenome p3, final IBeeGenome p4);
}
