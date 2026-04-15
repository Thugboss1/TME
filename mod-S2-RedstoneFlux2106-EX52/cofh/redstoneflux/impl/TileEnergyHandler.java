// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.impl;

import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.tileentity.TileEntity;

public class TileEnergyHandler extends TileEntity implements IEnergyReceiver, IEnergyProvider
{
    protected EnergyStorage storage;
    
    public TileEnergyHandler() {
        this.storage = new EnergyStorage(32000);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.storage.readFromNBT(nbt);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.storage.writeToNBT(nbt);
        return nbt;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return this.storage.receiveEnergy(maxReceive, simulate);
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return this.storage.extractEnergy(maxExtract, simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.storage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.storage.getMaxEnergyStored();
    }
}
