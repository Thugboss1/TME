// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum FluidTankTier implements ITier
{
    BASIC(14000, 400), 
    ADVANCED(28000, 800), 
    ELITE(56000, 1600), 
    ULTIMATE(112000, 3200), 
    CREATIVE(Integer.MAX_VALUE, 1073741823);
    
    private final int baseStorage;
    private final int baseOutput;
    private final BaseTier baseTier;
    
    private FluidTankTier(final int s, final int o) {
        this.baseStorage = s;
        this.baseOutput = o;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getStorage() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).FluidTankStorage.val();
    }
    
    public int getOutput() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).FluidTankOutput.val();
    }
    
    public int getBaseStorage() {
        return this.baseStorage;
    }
    
    public int getBaseOutput() {
        return this.baseOutput;
    }
}
