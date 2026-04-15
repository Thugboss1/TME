// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.tesla;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaProducer;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaProducer", modid = "tesla")
public class TeslaProducerWrapper implements ITeslaProducer
{
    private final EnergyManager energyManager;
    
    public TeslaProducerWrapper(final EnergyManager energyManager) {
        this.energyManager = energyManager;
    }
    
    @Optional.Method(modid = "tesla")
    public long takePower(final long power, final boolean simulated) {
        final int intPower = (int)Math.min(power, 2147483647L);
        return this.energyManager.extractEnergy(intPower, simulated);
    }
}
