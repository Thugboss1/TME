// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.energy;

import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import net.minecraftforge.energy.IEnergyStorage;

public class ForgeEnergyConsumptionHandler implements IEnergyStorage
{
    private IEnergyBridgeInputAccessProvider energyBridge;
    
    public ForgeEnergyConsumptionHandler(final IEnergyBridgeInputAccessProvider energyBridge) {
        this.energyBridge = energyBridge;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        final double ratio = EnergyConvertersConfig.rfConversion;
        return (int)(this.energyBridge.addEnergyToBridge(maxReceive * ratio, simulate) / ratio);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return (int)(this.energyBridge.getBridgeEnergyStored() / EnergyConvertersConfig.feConversion);
    }
    
    public int getMaxEnergyStored() {
        return (int)(this.energyBridge.getBridgeEnergyStoredMax() / EnergyConvertersConfig.feConversion);
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return true;
    }
}
