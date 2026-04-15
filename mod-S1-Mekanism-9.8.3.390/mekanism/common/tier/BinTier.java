// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;

public enum BinTier implements ITier
{
    BASIC(4096), 
    ADVANCED(8192), 
    ELITE(32768), 
    ULTIMATE(262144), 
    CREATIVE(Integer.MAX_VALUE);
    
    private final int baseStorage;
    private final BaseTier baseTier;
    
    private BinTier(final int s) {
        this.baseStorage = s;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public int getStorage() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).BinStorage.val();
    }
    
    public int getBaseStorage() {
        return this.baseStorage;
    }
}
