// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import com.brandon3055.brandonscore.lib.EnergyHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.TileDataOptions;
import cofh.redstoneflux.impl.EnergyStorage;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;

public class TileEnergyInventoryBase extends TileInventoryBase
{
    public ManagedInt energySync;
    public EnergyStorage energyStorage;
    
    public TileEnergyInventoryBase() {
        this.energySync = null;
        this.energyStorage = new EnergyStorage(0, 0, 0);
    }
    
    @Override
    public void update() {
        super.update();
        if (this.energySync != null) {
            if (this.field_145850_b.field_72995_K) {
                this.energyStorage.setEnergyStored(this.energySync.value);
            }
            else {
                this.energySync.value = this.energyStorage.getEnergyStored();
            }
        }
    }
    
    public TileDataOptions<ManagedInt> setEnergySyncMode() {
        final TileDataOptions<ManagedInt> options = this.dataManager.register("anInt", new ManagedInt(0));
        this.energySync = options.finish();
        return options;
    }
    
    protected void setCapacityAndTransfer(final int capacity, final int receive, final int extract) {
        this.energyStorage.setCapacity(capacity);
        this.energyStorage.setMaxReceive(receive);
        this.energyStorage.setMaxExtract(extract);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return this.energyStorage.extractEnergy(maxExtract, simulate);
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return this.energyStorage.receiveEnergy(maxReceive, simulate);
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    @Override
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        super.writeToItemStack(tileCompound, willHarvest);
        if (this.energyStorage.getEnergyStored() > 0) {
            this.energyStorage.writeToNBT(tileCompound);
        }
    }
    
    @Override
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        super.readFromItemStack(tileCompound);
        this.energyStorage.readFromNBT(tileCompound);
    }
    
    @Override
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        this.energyStorage.writeToNBT(compound);
    }
    
    @Override
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        this.energyStorage.readFromNBT(compound);
    }
    
    protected int getEnergyStored() {
        return this.energyStorage.getEnergyStored();
    }
    
    protected int getMaxEnergyStored() {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public int sendEnergyToAll() {
        if (this.getEnergyStored() <= 0) {
            return 0;
        }
        int i = 0;
        for (final EnumFacing direction : EnumFacing.field_82609_l) {
            i += this.sendEnergyTo(direction);
        }
        return i;
    }
    
    public int sendEnergyTo(final EnumFacing side) {
        if (this.getEnergyStored() == 0) {
            return 0;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(side));
        if (tile != null && EnergyHelper.canReceiveEnergy(tile, side.func_176734_d())) {
            return EnergyHelper.insertEnergy(tile, this.getEnergyStored(), side.func_176734_d(), false);
        }
        return 0;
    }
    
    public static int sendEnergyTo(final IBlockAccess world, final BlockPos pos, final int maxSend, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos.func_177972_a(side));
        if (tile != null && EnergyHelper.canReceiveEnergy(tile, side.func_176734_d())) {
            return EnergyHelper.insertEnergy(tile, maxSend, side.func_176734_d(), false);
        }
        return 0;
    }
    
    public static int sendEnergyToAll(final IBlockAccess world, final BlockPos pos, final int maxSend) {
        int i = 0;
        for (final EnumFacing direction : EnumFacing.field_82609_l) {
            i += sendEnergyTo(world, pos, maxSend - i, direction);
        }
        return i;
    }
    
    public int extractEnergyFromItem(final ItemStack stack, final int maxExtract, final boolean simulate) {
        if (EnergyHelper.isEnergyStack(stack)) {
            return EnergyHelper.extractEnergy(stack, maxExtract, simulate);
        }
        return 0;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new EnergyHandlerWrapper(this, facing));
        }
        return super.getCapability(capability, facing);
    }
}
