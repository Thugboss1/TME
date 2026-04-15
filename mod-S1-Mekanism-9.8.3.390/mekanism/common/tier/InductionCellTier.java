// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum InductionCellTier implements ITier
{
    BASIC(1.0E9), 
    ADVANCED(8.0E9), 
    ELITE(6.4E10), 
    ULTIMATE(5.12E11);
    
    private final double baseMaxEnergy;
    private final BaseTier baseTier;
    
    private InductionCellTier(final double max) {
        this.baseMaxEnergy = max;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public double getMaxEnergy() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).InductionCellMaxEnergy.val();
    }
    
    public double getBaseMaxEnergy() {
        return this.baseMaxEnergy;
    }
}
