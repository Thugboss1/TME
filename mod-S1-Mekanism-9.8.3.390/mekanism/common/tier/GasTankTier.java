// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.config.MekanismConfig;
import mekanism.common.config.TierConfig;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum GasTankTier implements ITier, IStringSerializable
{
    BASIC(64000, 256), 
    ADVANCED(128000, 512), 
    ELITE(256000, 1028), 
    ULTIMATE(512000, 2056), 
    CREATIVE(Integer.MAX_VALUE, 1073741823);
    
    private final int baseStorage;
    private final int baseOutput;
    private final BaseTier baseTier;
    
    private GasTankTier(final int s, final int o) {
        this.baseStorage = s;
        this.baseOutput = o;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    public int getStorage() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).GasTankStorage.val();
    }
    
    public int getOutput() {
        return MekanismConfig.current().general.tiers.get(this.baseTier).GasTankOutput.val();
    }
    
    public int getBaseStorage() {
        return this.baseStorage;
    }
    
    public int getBaseOutput() {
        return this.baseOutput;
    }
}
