// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.tesla;

import forestry.energy.EnergyManager;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaConsumer;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaConsumer", modid = "tesla")
public class TeslaConsumerWrapper implements ITeslaConsumer
{
    private final EnergyManager energyManager;
    
    public TeslaConsumerWrapper(final EnergyManager energyManager) {
        this.energyManager = energyManager;
    }
    
    @Optional.Method(modid = "tesla")
    public long givePower(final long power, final boolean simulated) {
        final int intPower = (int)Math.min(power, 2147483647L);
        return this.energyManager.receiveEnergy(intPower, simulated);
    }
}
