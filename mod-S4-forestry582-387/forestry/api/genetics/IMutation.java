// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import java.util.Collection;

public interface IMutation
{
    ISpeciesRoot getRoot();
    
    IAlleleSpecies getAllele0();
    
    IAlleleSpecies getAllele1();
    
    IAllele[] getTemplate();
    
    float getBaseChance();
    
    Collection<String> getSpecialConditions();
    
    boolean isPartner(final IAllele p0);
    
    IAllele getPartner(final IAllele p0);
    
    boolean isSecret();
}
