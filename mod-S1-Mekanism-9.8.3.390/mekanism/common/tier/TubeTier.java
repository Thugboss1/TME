// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum TubeTier implements ITier
{
    BASIC(256, 64), 
    ADVANCED(1024, 256), 
    ELITE(4096, 1024), 
    ULTIMATE(16384, 4096);
    
    private final int baseCapacity;
    private final int basePull;
    private final BaseTier baseTier;
    
    private TubeTier(final int capacity, final int pullAmount) {
        this.baseCapacity = capacity;
        this.basePull = pullAmount;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    public static TubeTier get(final BaseTier tier) {
        for (final TubeTier transmitter : values()) {
            if (transmitter.getBaseTier() == tier) {
                return transmitter;
            }
        }
        return TubeTier.BASIC;
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getTubeCapacity() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).TubeCapacity.val();
    }
    
    public int getTubePullAmount() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).TubePullAmount.val();
    }
    
    public int getBaseCapacity() {
        return this.baseCapacity;
    }
    
    public int getBasePull() {
        return this.basePull;
    }
}
