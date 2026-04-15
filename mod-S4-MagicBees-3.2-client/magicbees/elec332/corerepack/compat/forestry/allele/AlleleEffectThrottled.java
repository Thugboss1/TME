// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.ResourceLocation;

public abstract class AlleleEffectThrottled extends AlleleEffect
{
    private int throttle;
    protected boolean requiresWorkingQueen;
    
    public AlleleEffectThrottled(final ResourceLocation rl) {
        super(rl);
        this.throttle = 20;
        this.requiresWorkingQueen = false;
    }
    
    public AlleleEffectThrottled(final String s) {
        super(s);
        this.throttle = 20;
        this.requiresWorkingQueen = false;
    }
    
    public AlleleEffectThrottled(final String uid, final String unlocalizedName) {
        super(uid, unlocalizedName);
        this.throttle = 20;
        this.requiresWorkingQueen = false;
    }
    
    public AlleleEffectThrottled setThrottle(final int throttle) {
        this.throttle = throttle;
        return this;
    }
    
    public AlleleEffectThrottled setRequiresWorkingQueen() {
        this.requiresWorkingQueen = true;
        return this;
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
    
    public abstract IEffectData doEffectThrottled(final IBeeGenome p0, final IEffectData p1, final IBeeHousing p2);
}
