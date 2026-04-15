// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters.grid;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.transmitters.TransmitterImpl;
import net.minecraftforge.fml.common.FMLCommonHandler;
import mekanism.api.transmitters.IGridTransmitter;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.UnitDisplayUtils;
import java.util.Iterator;
import java.util.Collection;
import mekanism.api.IHeatTransfer;
import mekanism.api.transmitters.DynamicNetwork;

public class HeatNetwork extends DynamicNetwork<IHeatTransfer, HeatNetwork, Void>
{
    public double meanTemp;
    public double heatLost;
    public double heatTransferred;
    
    public HeatNetwork() {
        this.meanTemp = 0.0;
        this.heatLost = 0.0;
        this.heatTransferred = 0.0;
    }
    
    public HeatNetwork(final Collection<HeatNetwork> networks) {
        this.meanTemp = 0.0;
        this.heatLost = 0.0;
        this.heatTransferred = 0.0;
        for (final HeatNetwork net : networks) {
            if (net != null) {
                ((DynamicNetwork<ACCEPTOR, HeatNetwork, BUFFER>)this).adoptTransmittersAndAcceptorsFrom(net);
                net.deregister();
            }
        }
        this.register();
    }
    
    @Override
    public String getNeededInfo() {
        return "Not Applicable";
    }
    
    @Override
    public String getStoredInfo() {
        return MekanismUtils.getTemperatureDisplay(this.meanTemp, UnitDisplayUtils.TemperatureUnit.KELVIN) + " above ambient";
    }
    
    @Override
    public String getFlowInfo() {
        return MekanismUtils.getTemperatureDisplay(this.heatTransferred, UnitDisplayUtils.TemperatureUnit.KELVIN) + " transferred to acceptors, " + MekanismUtils.getTemperatureDisplay(this.heatLost, UnitDisplayUtils.TemperatureUnit.KELVIN) + " lost to environment, " + ((this.heatTransferred + this.heatLost == 0.0) ? "" : (this.heatTransferred / (this.heatTransferred + this.heatLost) * 100.0 + "% efficiency"));
    }
    
    @Override
    public void absorbBuffer(final IGridTransmitter<IHeatTransfer, HeatNetwork, Void> transmitter) {
    }
    
    @Override
    public void clampBuffer() {
    }
    
    @Override
    public void updateCapacity() {
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        double newSumTemp = 0.0;
        double newHeatLost = 0.0;
        double newHeatTransferred = 0.0;
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            for (final IGridTransmitter<IHeatTransfer, HeatNetwork, Void> transmitter : this.transmitters) {
                if (transmitter instanceof TransmitterImpl) {
                    final IHeatTransfer heatTransmitter = (IHeatTransfer)((TransmitterImpl)transmitter).getTileEntity().getCapability(Capabilities.HEAT_TRANSFER_CAPABILITY, null);
                    if (heatTransmitter == null) {
                        continue;
                    }
                    final double[] d = heatTransmitter.simulateHeat();
                    newHeatTransferred += d[0];
                    newHeatLost += d[1];
                    newSumTemp += heatTransmitter.applyTemperatureChange();
                }
            }
        }
        this.heatLost = newHeatLost;
        this.heatTransferred = newHeatTransferred;
        this.meanTemp = newSumTemp / this.transmitters.size();
    }
}
