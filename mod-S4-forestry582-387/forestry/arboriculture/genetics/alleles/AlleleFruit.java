// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics.alleles;

import forestry.api.genetics.IAlleleProperty;
import javax.annotation.Nullable;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleFruit extends AlleleCategorized implements IAlleleFruit
{
    private final IFruitProvider provider;
    
    public AlleleFruit(final String name, final IFruitProvider provider) {
        this(name, provider, false);
    }
    
    public AlleleFruit(final String name, final IFruitProvider provider, final boolean isDominant) {
        super("forestry", "fruit", name, isDominant);
        this.provider = provider;
    }
    
    @Override
    public IFruitProvider getProvider() {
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
    
    @Nullable
    @Override
    public String getModelName() {
        return this.getProvider().getModelName();
    }
    
    @Override
    public String getModID() {
        return this.getProvider().getModID();
    }
    
    @Override
    public int compareTo(final IAlleleFruit o) {
        return 0;
    }
}
