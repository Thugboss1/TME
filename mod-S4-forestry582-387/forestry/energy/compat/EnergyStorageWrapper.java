// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat;

import forestry.energy.EnergyTransferMode;
import forestry.energy.EnergyManager;
import net.minecraftforge.energy.IEnergyStorage;

public class EnergyStorageWrapper implements IEnergyStorage
{
    private final EnergyManager energyManager;
    private final EnergyTransferMode mode;
    
    public EnergyStorageWrapper(final EnergyManager energyManager, final EnergyTransferMode mode) {
        this.energyManager = energyManager;
        this.mode = mode;
    }
    
    public boolean canExtract() {
        return this.mode.canExtract() && this.energyManager.canExtract();
    }
    
    public boolean canReceive() {
        return this.mode.canReceive() && this.energyManager.canReceive();
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        if (this.mode.canReceive()) {
            return this.energyManager.receiveEnergy(maxReceive, simulate);
        }
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        if (this.mode.canExtract()) {
            return this.energyManager.extractEnergy(maxExtract, simulate);
        }
        return 0;
    }
    
    public int getEnergyStored() {
        return this.energyManager.getEnergyStored();
    }
    
    public int getMaxEnergyStored() {
        return this.energyManager.getMaxEnergyStored();
    }
}
