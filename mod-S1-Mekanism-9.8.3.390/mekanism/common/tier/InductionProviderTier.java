// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum InductionProviderTier implements ITier
{
    BASIC(64000.0), 
    ADVANCED(512000.0), 
    ELITE(4096000.0), 
    ULTIMATE(3.2768E7);
    
    private final double baseOutput;
    private final BaseTier baseTier;
    
    private InductionProviderTier(final double out) {
        this.baseOutput = out;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public double getOutput() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).InductionProviderOutput.val();
    }
    
    public double getBaseOutput() {
        return this.baseOutput;
    }
}
