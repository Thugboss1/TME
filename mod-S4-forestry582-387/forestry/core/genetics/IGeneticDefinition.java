// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;

public interface IGeneticDefinition
{
    IAllele[] getTemplate();
    
    IGenome getGenome();
    
    IIndividual getIndividual();
}
