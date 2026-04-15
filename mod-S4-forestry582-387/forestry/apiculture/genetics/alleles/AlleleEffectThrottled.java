// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.core.genetics.EffectData;
import forestry.api.genetics.IEffectData;

public abstract class AlleleEffectThrottled extends AlleleEffect
{
    private boolean isCombinable;
    private final int throttle;
    private boolean requiresWorkingQueen;
    
    protected AlleleEffectThrottled(final String name, final boolean isDominant, final int throttle, final boolean requiresWorking, final boolean isCombinable) {
        super(name, isDominant);
        this.isCombinable = false;
        this.requiresWorkingQueen = false;
        this.throttle = throttle;
        this.isCombinable = isCombinable;
        this.requiresWorkingQueen = requiresWorking;
    }
    
    @Override
    public boolean isCombinable() {
        return this.isCombinable;
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        if (storedData instanceof EffectData) {
            return storedData;
        }
        return new EffectData(1, 0);
    }
    
    @Override
    public final IEffectData doEffect(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        if (this.isThrottled(storedData, housing)) {
            return storedData;
        }
        return this.doEffectThrottled(genome, storedData, housing);
    }
    
    private boolean isThrottled(final IEffectData storedData, final IBeeHousing housing) {
        if (this.requiresWorkingQueen && housing.getErrorLogic().hasErrors()) {
            return true;
        }
        int time = storedData.getInteger(0);
        ++time;
        storedData.setInteger(0, time);
        if (time < this.throttle) {
            return true;
        }
        storedData.setInteger(0, 0);
        return false;
    }
    
    abstract IEffectData doEffectThrottled(final IBeeGenome p0, final IEffectData p1, final IBeeHousing p2);
}
