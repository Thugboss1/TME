// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.energy.IEnergyStorage;

public class EnergyContainerWrapper implements IEnergyStorage, ICapabilityProvider
{
    private ItemStack stack;
    
    public EnergyContainerWrapper(final ItemStack stack) {
        this.stack = stack;
    }
    
    private boolean isStackValid() {
        return !this.stack.func_190926_b() && this.stack.func_77973_b() instanceof IEnergyContainerItem;
    }
    
    private IEnergyContainerItem getContainer() {
        return (IEnergyContainerItem)this.stack.func_77973_b();
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        if (this.isStackValid()) {
            return this.getContainer().receiveEnergy(this.stack, maxReceive, simulate);
        }
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        if (this.isStackValid()) {
            return this.getContainer().extractEnergy(this.stack, maxExtract, simulate);
        }
        return 0;
    }
    
    public int getEnergyStored() {
        return this.isStackValid() ? this.getContainer().getEnergyStored(this.stack) : 0;
    }
    
    public int getMaxEnergyStored() {
        return this.isStackValid() ? this.getContainer().getMaxEnergyStored(this.stack) : 0;
    }
    
    public boolean canExtract() {
        return this.isStackValid();
    }
    
    public boolean canReceive() {
        return this.isStackValid();
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY;
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this);
        }
        return null;
    }
}
