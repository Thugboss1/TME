// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.capabilities;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.math.MathHelper;
import net.minecraftforge.energy.EnergyStorage;

public class FEEnergyStorage extends EnergyStorage
{
    public FEEnergyStorage(final int capacity, final int maxTransfer) {
        super(capacity, maxTransfer);
    }
    
    public FEEnergyStorage(final int capacity) {
        super(capacity);
    }
    
    public FEEnergyStorage(final int capacity, final int maxReceive, final int maxExtract) {
        super(capacity, maxReceive, maxExtract);
    }
    
    public int getMaxExtract() {
        return this.maxExtract;
    }
    
    public int getMaxReceive() {
        return this.maxReceive;
    }
    
    public void setEnergyStored(final int fe) {
        this.energy = fe;
        this.stabilize();
    }
    
    public void setCapacity(final int fe) {
        this.capacity = fe;
        this.stabilize();
    }
    
    public void stabilize() {
        this.energy = MathHelper.clip(this.energy, 0, this.capacity);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.energy < 0) {
            this.energy = 0;
        }
        nbt.func_74768_a("Energy", this.energy);
        return nbt;
    }
    
    public FEEnergyStorage readFromNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74762_e("Energy");
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        return this;
    }
}
