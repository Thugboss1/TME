// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum TransporterTier implements ITier
{
    BASIC(1, 5), 
    ADVANCED(16, 10), 
    ELITE(32, 20), 
    ULTIMATE(64, 50);
    
    private final int basePull;
    private final int baseSpeed;
    private final BaseTier baseTier;
    
    private TransporterTier(final int pull, final int s) {
        this.basePull = pull;
        this.baseSpeed = s;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    public static TransporterTier get(final BaseTier tier) {
        for (final TransporterTier transmitter : values()) {
            if (transmitter.getBaseTier() == tier) {
                return transmitter;
            }
        }
        return TransporterTier.BASIC;
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getPullAmount() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).TransporterPullAmount.val();
    }
    
    public int getSpeed() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).TransporterSpeed.val();
    }
    
    public int getBasePull() {
        return this.basePull;
    }
    
    public int getBaseSpeed() {
        return this.baseSpeed;
    }
}
