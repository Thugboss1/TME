// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import forestry.api.genetics.IAlleleProperty;
import javax.annotation.Nullable;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleETFruit extends AlleleCategorized implements IAlleleFruit
{
    private final IFruitProvider provider;
    
    public AlleleETFruit(final String name, final IFruitProvider provider) {
        super("extratrees", "fruit", name, true);
        this.provider = provider;
    }
    
    public IFruitProvider getProvider() {
        return this.provider;
    }
    
    public String getName() {
        return this.getProvider().getDescription();
    }
    
    public String getAlleleName() {
        return this.getProvider().getDescription();
    }
    
    @Nullable
    public String getModelName() {
        return this.getProvider().getModelName();
    }
    
    public String getModID() {
        return this.getProvider().getModID();
    }
    
    public int compareTo(final IAlleleFruit o) {
        return 0;
    }
}
