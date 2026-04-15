// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics.alleles;

import forestry.api.lepidopterology.IEntityButterfly;
import forestry.api.genetics.IEffectData;
import forestry.api.lepidopterology.IAlleleButterflyEffect;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleButterflyEffect extends AlleleCategorized implements IAlleleButterflyEffect
{
    protected AlleleButterflyEffect(final String valueName, final boolean isDominant) {
        super("forestry", "bf", valueName, isDominant);
    }
    
    @Override
    public boolean isCombinable() {
        return true;
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        return storedData;
    }
    
    @Override
    public IEffectData doEffect(final IEntityButterfly butterfly, final IEffectData storedData) {
        return storedData;
    }
}
