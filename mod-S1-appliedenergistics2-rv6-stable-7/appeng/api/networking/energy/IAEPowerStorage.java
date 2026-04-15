// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import appeng.api.config.AccessRestriction;
import javax.annotation.Nonnull;
import appeng.api.config.Actionable;

public interface IAEPowerStorage extends IEnergySource
{
    double injectAEPower(final double p0, @Nonnull final Actionable p1);
    
    double getAEMaxPower();
    
    double getAECurrentPower();
    
    boolean isAEPublicPowerStorage();
    
    @Nonnull
    AccessRestriction getPowerFlow();
}
