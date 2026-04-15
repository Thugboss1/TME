// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaProducer;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaProducer", modid = "tesla")
public class TeslaEnergyProductionHandler implements ITeslaProducer
{
    private IEnergyBridgeOutputAccessProvider energyBridge;
    
    public TeslaEnergyProductionHandler(final IEnergyBridgeOutputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    @Optional.Method(modid = "tesla")
    public long takePower(final long power, final boolean simulated) {
        final double ratio = EnergyConvertersConfig.teslaConversion;
        return (long)(this.energyBridge.retrieveEnergyFromBridge(power * ratio, simulated) / ratio);
    }
}
