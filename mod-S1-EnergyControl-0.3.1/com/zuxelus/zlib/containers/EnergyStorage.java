// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.containers;

public class EnergyStorage extends net.minecraftforge.energy.EnergyStorage
{
    public EnergyStorage(final int capacity, final int maxReceive, final int maxExtract, final int energy) {
        super(capacity, maxReceive, maxExtract, energy);
    }
    
    public void setEnergy(final int value) {
        this.energy = Math.min(value, this.capacity);
    }
    
    public void setMax(final int value) {
        this.maxReceive = value;
        this.maxExtract = value;
    }
}
