// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.xalcon.energyconverters.common.energy.IEnergyBridgeOutputAccessProvider;

public abstract class TileEntityEnergyConvertersProducer extends TileEntityConverterBase implements IEnergyBridgeOutputAccessProvider
{
    @Override
    public double retrieveEnergyFromBridge(final double maxAmount, final boolean simulate) {
        final TileEntityEnergyBridge energyBridge = this.getEnergyBridge();
        if (energyBridge == null) {
            return 0.0;
        }
        return energyBridge.getEnergy(maxAmount, simulate);
    }
    
    public double getBridgeEnergyStored() {
        final TileEntityEnergyBridge energyBridge = this.getEnergyBridge();
        if (energyBridge == null) {
            return 0.0;
        }
        return energyBridge.getStoredEnergy();
    }
    
    public double getBridgeEnergyStoredMax() {
        final TileEntityEnergyBridge energyBridge = this.getEnergyBridge();
        if (energyBridge == null) {
            return 0.0;
        }
        return energyBridge.getStoredEnergyMax();
    }
}
