// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IAllele;

public interface IAlleleHelper
{
     <T extends Enum<T> & IChromosomeType> void set(final IAllele[] p0, final T p1, final IAllele p2);
    
     <T extends Enum<T> & IChromosomeType> void set(final IAllele[] p0, final T p1, final IAlleleValue p2);
    
     <T extends Enum<T> & IChromosomeType> void set(final IAllele[] p0, final T p1, final boolean p2);
    
     <T extends Enum<T> & IChromosomeType> void set(final IAllele[] p0, final T p1, final int p2);
}
