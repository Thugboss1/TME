// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum CableTier implements ITier
{
    BASIC(3200), 
    ADVANCED(12800), 
    ELITE(64000), 
    ULTIMATE(320000);
    
    private final int baseCapacity;
    private final BaseTier baseTier;
    
    private CableTier(final int capacity) {
        this.baseCapacity = capacity;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    public static CableTier get(final BaseTier tier) {
        for (final CableTier transmitter : values()) {
            if (transmitter.getBaseTier() == tier) {
                return transmitter;
            }
        }
        return CableTier.BASIC;
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getCableCapacity() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).CableCapacity.val();
    }
    
    public int getBaseCapacity() {
        return this.baseCapacity;
    }
}
