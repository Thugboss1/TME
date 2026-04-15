// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.impl;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.component.reservoir.IIntReservoir;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraftforge.energy.IEnergyStorage;

public class L9AspectEnergy implements IEnergyStorage, ISerializable
{
    private final IIntReservoir reservoir;
    
    public L9AspectEnergy(final IIntReservoir reservoir) {
        this.reservoir = reservoir;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return this.reservoir.offer(maxReceive, !simulate);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return this.reservoir.draw(maxExtract, !simulate);
    }
    
    public int getEnergyStored() {
        return this.reservoir.getQuantity();
    }
    
    public int getMaxEnergyStored() {
        return this.reservoir.getCapacity();
    }
    
    public boolean canExtract() {
        return true;
    }
    
    public boolean canReceive() {
        return true;
    }
    
    public void serNBT(final NBTTagCompound tag) {
        this.reservoir.serNBT(tag);
    }
    
    public void deserNBT(final NBTTagCompound tag) {
        this.reservoir.deserNBT(tag);
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        this.reservoir.serBytes(data);
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        this.reservoir.deserBytes(data);
    }
}
