// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.xalcon.energyconverters.common.energy.IEnergyBridgeInputAccessProvider;

public abstract class TileEntityEnergyConvertersConsumer extends TileEntityConverterBase implements IEnergyBridgeInputAccessProvider
{
    @Override
    public double addEnergyToBridge(final double amount, final boolean simulate) {
        final TileEntityEnergyBridge energyBridge = this.getEnergyBridge();
        if (energyBridge == null) {
            return 0.0;
        }
        return energyBridge.addEnergy(amount, simulate);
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
