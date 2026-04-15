// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public class AlleleSpeciesRegisterEvent<A extends IAlleleSpecies> extends AlleleRegisterEvent<A>
{
    private final ISpeciesRoot root;
    
    public AlleleSpeciesRegisterEvent(final ISpeciesRoot root, final Class<? extends A> alleleClass) {
        super(alleleClass);
        this.root = root;
    }
    
    public ISpeciesRoot getRoot() {
        return this.root;
    }
}
