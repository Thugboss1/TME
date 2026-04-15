// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.energy.EnergyStorage;

public class XUEnergyStorage extends EnergyStorage implements INBTSerializable<NBTTagInt>
{
    public XUEnergyStorage(final int capacity) {
        super(capacity);
    }
    
    public XUEnergyStorage(final int capacity, final int maxTransfer) {
        super(capacity, maxTransfer);
    }
    
    public XUEnergyStorage(final int capacity, final int maxReceive, final int maxExtract) {
        super(capacity, maxReceive, maxExtract);
    }
    
    public NBTTagInt serializeNBT() {
        if (this.energy < 0) {
            this.energy = 0;
        }
        return new NBTTagInt(this.energy);
    }
    
    public void deserializeNBT(final NBTTagInt nbt) {
        this.energy = nbt.func_150287_d();
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
    }
    
    public XUEnergyStorage setCapacity(final int capacity) {
        this.capacity = capacity;
        if (this.energy > capacity) {
            this.energy = capacity;
        }
        return this;
    }
    
    public XUEnergyStorage setMaxTransfer(final int maxTransfer) {
        this.setMaxReceive(maxTransfer);
        this.setMaxExtract(maxTransfer);
        return this;
    }
    
    public int getMaxReceive() {
        return this.maxReceive;
    }
    
    public XUEnergyStorage setMaxReceive(final int maxReceive) {
        this.maxReceive = maxReceive;
        return this;
    }
    
    public int getMaxExtract() {
        return this.maxExtract;
    }
    
    public XUEnergyStorage setMaxExtract(final int maxExtract) {
        this.maxExtract = maxExtract;
        return this;
    }
    
    public void setEnergyStored(final int energy) {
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
}
