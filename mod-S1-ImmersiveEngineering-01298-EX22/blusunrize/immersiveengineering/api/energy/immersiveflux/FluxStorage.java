// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.immersiveflux;

import net.minecraft.nbt.NBTTagCompound;

public class FluxStorage implements IFluxStorage
{
    protected int energy;
    protected int capacity;
    protected int limitReceive;
    protected int limitExtract;
    
    public FluxStorage(final int capacity, final int limitReceive, final int limitExtract) {
        this.capacity = capacity;
        this.limitReceive = limitReceive;
        this.limitExtract = limitExtract;
    }
    
    public FluxStorage(final int capacity, final int limitTransfer) {
        this(capacity, limitTransfer, limitTransfer);
    }
    
    public FluxStorage(final int capacity) {
        this(capacity, capacity, capacity);
    }
    
    public FluxStorage readFromNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74762_e("ifluxEnergy");
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.energy < 0) {
            this.energy = 0;
        }
        nbt.func_74768_a("ifluxEnergy", this.energy);
        return nbt;
    }
    
    public void setCapacity(final int capacity) {
        this.capacity = capacity;
        if (this.energy > capacity) {
            this.energy = capacity;
        }
    }
    
    public void setLimitTransfer(final int limitTransfer) {
        this.setLimitReceive(limitTransfer);
        this.setMaxExtract(limitTransfer);
    }
    
    public void setLimitReceive(final int limitReceive) {
        this.limitReceive = limitReceive;
    }
    
    public void setMaxExtract(final int limitExtract) {
        this.limitExtract = limitExtract;
    }
    
    public int getLimitReceive() {
        return this.limitReceive;
    }
    
    public int getLimitExtract() {
        return this.limitExtract;
    }
    
    public void setEnergy(final int energy) {
        this.energy = energy;
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        else if (this.energy < 0) {
            this.energy = 0;
        }
    }
    
    public void modifyEnergyStored(final int energy) {
        this.energy += energy;
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        else if (this.energy < 0) {
            this.energy = 0;
        }
    }
    
    @Override
    public int receiveEnergy(final int energy, final boolean simulate) {
        final int received = Math.min(this.capacity - this.energy, Math.min(this.limitReceive, energy));
        if (!simulate) {
            this.energy += received;
        }
        return received;
    }
    
    @Override
    public int extractEnergy(final int energy, final boolean simulate) {
        final int extracted = Math.min(this.energy, Math.min(this.limitExtract, energy));
        if (!simulate) {
            this.energy -= extracted;
        }
        return extracted;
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
