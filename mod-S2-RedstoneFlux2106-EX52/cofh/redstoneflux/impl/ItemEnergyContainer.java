// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.impl;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.Item;

public class ItemEnergyContainer extends Item implements IEnergyContainerItem
{
    public static final String ENERGY = "Energy";
    protected int capacity;
    protected int maxReceive;
    protected int maxExtract;
    
    public ItemEnergyContainer() {
    }
    
    public ItemEnergyContainer(final int capacity) {
        this(capacity, capacity, capacity);
    }
    
    public ItemEnergyContainer(final int capacity, final int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer);
    }
    
    public ItemEnergyContainer(final int capacity, final int maxReceive, final int maxExtract) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }
    
    public ItemEnergyContainer setCapacity(final int capacity) {
        this.capacity = capacity;
        return this;
    }
    
    public ItemEnergyContainer setMaxTransfer(final int maxTransfer) {
        this.setMaxReceive(maxTransfer);
        this.setMaxExtract(maxTransfer);
        return this;
    }
    
    public ItemEnergyContainer setMaxReceive(final int maxReceive) {
        this.maxReceive = maxReceive;
        return this;
    }
    
    public ItemEnergyContainer setMaxExtract(final int maxExtract) {
        this.maxExtract = maxExtract;
        return this;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (!container.func_77942_o()) {
            container.func_77982_d(new NBTTagCompound());
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int energyReceived = Math.min(this.capacity - stored, Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            stored += energyReceived;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return energyReceived;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null || !container.func_77978_p().func_74764_b("Energy")) {
            return 0;
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int energyExtracted = Math.min(stored, Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            stored -= energyExtracted;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return energyExtracted;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null || !container.func_77978_p().func_74764_b("Energy")) {
            return 0;
        }
        return Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return this.capacity;
    }
}
