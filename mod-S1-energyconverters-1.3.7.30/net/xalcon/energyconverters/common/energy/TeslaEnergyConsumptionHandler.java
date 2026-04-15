// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraftforge.fml.common.Optional;
import net.darkhax.tesla.api.ITeslaConsumer;

@Optional.Interface(iface = "net.darkhax.tesla.api.ITeslaConsumer", modid = "tesla")
public class TeslaEnergyConsumptionHandler implements ITeslaConsumer
{
    private IEnergyBridgeInputAccessProvider energyBridge;
    
    public TeslaEnergyConsumptionHandler(final IEnergyBridgeInputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    @Optional.Method(modid = "tesla")
    public long givePower(final long power, final boolean simulated) {
        final double ratio = EnergyConvertersConfig.teslaConversion;
        return (long)(this.energyBridge.addEnergyToBridge(power * ratio, simulated) / ratio);
    }
}
