// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum PipeTier implements ITier
{
    BASIC(1000, 100), 
    ADVANCED(4000, 400), 
    ELITE(16000, 1600), 
    ULTIMATE(64000, 6400);
    
    private final int baseCapacity;
    private final int basePull;
    private final BaseTier baseTier;
    
    private PipeTier(final int capacity, final int pullAmount) {
        this.baseCapacity = capacity;
        this.basePull = pullAmount;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    public static PipeTier get(final BaseTier tier) {
        for (final PipeTier transmitter : values()) {
            if (transmitter.getBaseTier() == tier) {
                return transmitter;
            }
        }
        return PipeTier.BASIC;
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getPipeCapacity() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).PipeCapacity.val();
    }
    
    public int getPipePullAmount() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).PipePullAmount.val();
    }
    
    public int getBaseCapacity() {
        return this.baseCapacity;
    }
    
    public int getBasePull() {
        return this.basePull;
    }
}
