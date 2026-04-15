// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import javax.annotation.Nonnull;
import appeng.api.config.Actionable;
import javax.annotation.Nonnegative;
import appeng.api.networking.IGridCache;

public interface IEnergyGrid extends IGridCache, IEnergySource, IEnergyGridProvider
{
    @Nonnegative
    double getIdlePowerUsage();
    
    @Nonnegative
    double getAvgPowerUsage();
    
    @Nonnegative
    double getAvgPowerInjection();
    
    boolean isNetworkPowered();
    
    @Nonnegative
    double injectPower(@Nonnegative final double p0, @Nonnull final Actionable p1);
    
    @Nonnegative
    double getStoredPower();
    
    @Nonnegative
    double getMaxStoredPower();
    
    @Nonnegative
    double getEnergyDemand(@Nonnegative final double p0);
}
