// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.api.genetics.IFlowerProvider;
import forestry.api.genetics.IAlleleFlowers;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleFlowers extends AlleleCategorized implements IAlleleFlowers
{
    private final IFlowerProvider provider;
    
    public AlleleFlowers(final String modId, final String category, final String name, final IFlowerProvider provider, final boolean isDominant) {
        super(modId, category, name, isDominant);
        this.provider = provider;
    }
    
    @Override
    public IFlowerProvider getProvider() {
        return this.provider;
    }
    
    @Override
    public String getName() {
        return this.getProvider().getDescription();
    }
    
    @Override
    public String getAlleleName() {
        return this.getProvider().getDescription();
    }
}
