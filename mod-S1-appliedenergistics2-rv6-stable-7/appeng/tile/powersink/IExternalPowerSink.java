// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.powersink;

import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import appeng.api.networking.energy.IAEPowerStorage;

public interface IExternalPowerSink extends IAEPowerStorage
{
    double injectExternalPower(final PowerUnits p0, final double p1, final Actionable p2);
    
    double getExternalPowerDemand(final PowerUnits p0, final double p1);
}
