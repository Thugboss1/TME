// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public interface IFilterData
{
    ISpeciesRoot getRoot();
    
    IIndividual getIndividual();
    
    ISpeciesType getType();
    
    boolean isPresent();
}
