// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.energy;

import net.minecraft.nbt.NBTTagCompound;

public class PowerStorage implements IPowerStorage
{
    public int energy;
    public int capacity;
    public int maxReceive;
    public int maxExtract;
    
    public PowerStorage(final int capacity) {
        this(capacity, capacity, capacity);
    }
    
    public PowerStorage(final int capacity, final int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer);
    }
    
    public PowerStorage(final int capacity, final int maxReceive, final int maxExtract) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }
    
    public PowerStorage readFromNBT(final NBTTagCompound nbt) {
        this.energy = Math.min(nbt.func_74762_e("Energy"), this.capacity);
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Energy", Math.max(this.energy, 0));
        return nbt;
    }
    
    public PowerStorage setCapacity(final int capacity) {
        this.capacity = capacity;
        this.energy = Math.min(this.energy, capacity);
        return this;
    }
    
    public PowerStorage setMaxTransfer(final int maxTransfer) {
        this.setMaxReceive(maxTransfer);
        this.setMaxExtract(maxTransfer);
        return this;
    }
    
    public PowerStorage setMaxReceive(final int maxReceive) {
        this.maxReceive = maxReceive;
        return this;
    }
    
    public PowerStorage setMaxExtract(final int maxExtract) {
        this.maxExtract = maxExtract;
        return this;
    }
    
    public int getMaxReceive() {
        return this.maxReceive;
    }
    
    public int getMaxExtract() {
        return this.maxExtract;
    }
    
    public void setEnergyStored(final int energy) {
        this.energy = Math.max(Math.min(energy, this.capacity), 0);
    }
    
    public void modifyEnergyStored(final int energy) {
        this.energy = Math.max(Math.min(this.energy + energy, this.capacity), 0);
    }
    
    @Override
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        final int energyReceived = Math.min(this.capacity - this.energy, Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            this.energy += energyReceived;
        }
        return energyReceived;
    }
    
    @Override
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        final int energyExtracted = Math.min(this.energy, Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            this.energy -= energyExtracted;
        }
        return energyExtracted;
    }
    
    @Override
    public int getEnergyStored() {
        return this.energy;
    }
    
    @Override
    public int getMaxEnergyStored() {
        return this.capacity;
    }
}
