// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraftforge.energy.IEnergyStorage;

public class ForgeEnergyProductionHandler implements IEnergyStorage
{
    private IEnergyBridgeOutputAccessProvider energyBridge;
    
    public ForgeEnergyProductionHandler(final IEnergyBridgeOutputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        final double ratio = EnergyConvertersConfig.feConversion;
        return (int)(this.energyBridge.retrieveEnergyFromBridge(maxExtract * ratio, simulate) / ratio);
    }
    
    public int getEnergyStored() {
        return (int)(this.energyBridge.getBridgeEnergyStored() / EnergyConvertersConfig.feConversion);
    }
    
    public int getMaxEnergyStored() {
        return (int)(this.energyBridge.getBridgeEnergyStoredMax() / EnergyConvertersConfig.feConversion);
    }
    
    public boolean canExtract() {
        return true;
    }
    
    public boolean canReceive() {
        return false;
    }
}
