// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.energy;

import cofh.redstoneflux.impl.EnergyStorage;

public class EnergyStorageCore extends EnergyStorage
{
    public EnergyStorageCore(final int capacity) {
        this(capacity, capacity, capacity);
    }
    
    public EnergyStorageCore(final int capacity, final int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer);
    }
    
    public EnergyStorageCore(final int capacity, final int maxReceive, final int maxExtract) {
        super(capacity, maxReceive, maxExtract);
    }
    
    public int getSpace() {
        return (this.energy >= this.capacity) ? 0 : (this.capacity - this.energy);
    }
    
    public int receiveEnergyNoLimit(final int maxReceive, final boolean simulate) {
        final int energyReceived = Math.min(this.capacity - this.energy, maxReceive);
        if (!simulate) {
            this.energy += energyReceived;
        }
        return energyReceived;
    }
    
    public int extractEnergyNoLimit(final int maxExtract, final boolean simulate) {
        final int energyExtracted = Math.min(this.energy, maxExtract);
        if (!simulate) {
            this.energy -= energyExtracted;
        }
        return energyExtracted;
    }
}
