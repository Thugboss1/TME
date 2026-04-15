// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.INbtWritable;

public interface IGenome extends INbtWritable
{
    IAlleleSpecies getPrimary();
    
    IAlleleSpecies getSecondary();
    
    IChromosome[] getChromosomes();
    
    IAllele getActiveAllele(final IChromosomeType p0);
    
    IAllele getInactiveAllele(final IChromosomeType p0);
    
    boolean isGeneticEqual(final IGenome p0);
    
    ISpeciesRoot getSpeciesRoot();
}
