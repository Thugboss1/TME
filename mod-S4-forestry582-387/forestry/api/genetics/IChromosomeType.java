// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public interface IChromosomeType
{
    Class<? extends IAllele> getAlleleClass();
    
    String getName();
    
    ISpeciesRoot getSpeciesRoot();
    
    int ordinal();
}
