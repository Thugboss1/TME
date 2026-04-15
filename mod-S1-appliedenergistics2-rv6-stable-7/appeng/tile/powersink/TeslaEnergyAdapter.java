// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.powersink;

import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import net.darkhax.tesla.api.ITeslaConsumer;

class TeslaEnergyAdapter implements ITeslaConsumer
{
    private final IExternalPowerSink sink;
    
    TeslaEnergyAdapter(final IExternalPowerSink sink) {
        this.sink = sink;
    }
    
    public long givePower(final long power, final boolean simulated) {
        final double offeredPower = (double)power;
        final double overflow = this.sink.injectExternalPower(PowerUnits.RF, offeredPower, simulated ? Actionable.SIMULATE : Actionable.MODULATE);
        return (long)(power - overflow);
    }
}
