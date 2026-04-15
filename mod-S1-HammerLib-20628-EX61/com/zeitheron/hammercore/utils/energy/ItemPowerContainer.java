// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.energy;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemPowerContainer extends Item implements IPowerContainerItem
{
    protected int capacity;
    protected int maxReceive;
    protected int maxExtract;
    
    public ItemPowerContainer() {
    }
    
    public ItemPowerContainer(final int capacity) {
        this(capacity, capacity, capacity);
    }
    
    public ItemPowerContainer(final int capacity, final int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer);
    }
    
    public ItemPowerContainer(final int capacity, final int maxReceive, final int maxExtract) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }
    
    public ItemPowerContainer setCapacity(final int capacity) {
        this.capacity = capacity;
        return this;
    }
    
    public ItemPowerContainer setMaxTransfer(final int maxTransfer) {
        this.setMaxReceive(maxTransfer);
        this.setMaxExtract(maxTransfer);
        return this;
    }
    
    public ItemPowerContainer setMaxReceive(final int maxReceive) {
        this.maxReceive = maxReceive;
        return this;
    }
    
    public ItemPowerContainer setMaxExtract(final int maxExtract) {
        this.maxExtract = maxExtract;
        return this;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (!container.func_77942_o()) {
            container.func_77982_d(new NBTTagCompound());
        }
        int energy = container.func_77978_p().func_74762_e("Energy");
        final int energyReceived = Math.min(this.capacity - energy, Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            energy += energyReceived;
            container.func_77978_p().func_74768_a("Energy", energy);
        }
        return energyReceived;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null || !container.func_77978_p().func_74764_b("Energy")) {
            return 0;
        }
        int energy = container.func_77978_p().func_74762_e("Energy");
        final int energyExtracted = Math.min(energy, Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            energy -= energyExtracted;
            container.func_77978_p().func_74768_a("Energy", energy);
        }
        return energyExtracted;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null || !container.func_77978_p().func_74764_b("Energy")) {
            return 0;
        }
        return container.func_77978_p().func_74762_e("Energy");
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return this.capacity;
    }
}
