// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import appeng.api.config.Actionable;
import javax.annotation.Nonnegative;
import javax.annotation.Nonnull;
import java.util.Collection;

public interface IEnergyGridProvider
{
    @Nonnull
    Collection<IEnergyGridProvider> providers();
    
    @Nonnegative
    double extractProviderPower(@Nonnegative final double p0, @Nonnull final Actionable p1);
    
    @Nonnegative
    double injectProviderPower(@Nonnegative final double p0, @Nonnull final Actionable p1);
    
    @Nonnegative
    double getProviderEnergyDemand(@Nonnegative final double p0);
    
    @Nonnegative
    double getProviderStoredEnergy();
    
    @Nonnegative
    double getProviderMaxEnergy();
}
