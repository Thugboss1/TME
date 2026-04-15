// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.INbtWritable;

public interface IChromosome extends INbtWritable
{
    IAllele getPrimaryAllele();
    
    IAllele getSecondaryAllele();
    
    IAllele getInactiveAllele();
    
    IAllele getActiveAllele();
}
