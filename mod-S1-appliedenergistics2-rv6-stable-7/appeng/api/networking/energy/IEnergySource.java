// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.energy;

import appeng.api.config.PowerMultiplier;
import javax.annotation.Nonnull;
import appeng.api.config.Actionable;
import javax.annotation.Nonnegative;

public interface IEnergySource
{
    @Nonnegative
    double extractAEPower(@Nonnegative final double p0, @Nonnull final Actionable p1, @Nonnull final PowerMultiplier p2);
}
