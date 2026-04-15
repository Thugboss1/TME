// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import java.util.List;
import forestry.api.core.INbtWritable;

public interface IIndividual extends INbtWritable
{
    String getIdent();
    
    String getDisplayName();
    
    void addTooltip(final List<String> p0);
    
    boolean analyze();
    
    boolean isAnalyzed();
    
    boolean hasEffect();
    
    boolean isSecret();
    
    IGenome getGenome();
    
    boolean isGeneticEqual(final IIndividual p0);
    
    IIndividual copy();
    
    boolean isPureBred(final IChromosomeType p0);
}
