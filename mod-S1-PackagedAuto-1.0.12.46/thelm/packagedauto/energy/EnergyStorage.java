// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.energy;

import thelm.packagedauto.network.packet.PacketSyncEnergy;
import net.minecraft.nbt.NBTTagCompound;
import thelm.packagedauto.tile.TileBase;

public class EnergyStorage extends net.minecraftforge.energy.EnergyStorage
{
    public final TileBase tile;
    public int prevEnergy;
    
    public EnergyStorage(final TileBase tile, final int capacity) {
        this(tile, capacity, capacity, capacity, 0);
    }
    
    public EnergyStorage(final TileBase tile, final int capacity, final int maxTransfer) {
        this(tile, capacity, maxTransfer, maxTransfer, 0);
    }
    
    public EnergyStorage(final TileBase tile, final int capacity, final int maxReceive, final int maxExtract) {
        this(tile, capacity, maxReceive, maxExtract, 0);
    }
    
    public EnergyStorage(final TileBase tile, final int capacity, final int maxReceive, final int maxExtract, final int energy) {
        super(capacity, maxReceive, maxExtract, energy);
        this.tile = tile;
    }
    
    public EnergyStorage readFromNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74762_e("Energy");
        if (this.energy > this.capacity) {
            this.energy = this.capacity;
        }
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.energy < 0) {
            this.energy = 0;
        }
        nbt.func_74768_a("Energy", this.energy);
        return nbt;
    }
    
    public EnergyStorage setCapacity(final int capacity) {
        this.capacity = capacity;
        if (this.energy > capacity) {
            this.energy = capacity;
        }
        return this;
    }
    
    public EnergyStorage setMaxTransfer(final int maxTransfer) {
        this.setMaxReceive(maxTransfer);
        this.setMaxExtract(maxTransfer);
        return this;
    }
    
    public EnergyStorage setMaxReceive(final int maxReceive) {
        this.maxReceive = maxReceive;
        return this;
    }
    
    public EnergyStorage setMaxExtract(final int maxExtract) {
        this.maxExtract = maxExtract;
        return this;
    }
    
    public int getMaxReceive() {
        return this.maxReceive;
    }
    
    public int getMaxExtract() {
        return this.maxExtract;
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
    
    public void updateIfChanged() {
        final int currentEnergy = this.getEnergyStored();
        if (!this.tile.func_145831_w().field_72995_K && this.prevEnergy != currentEnergy) {
            PacketSyncEnergy.syncEnergy(this.tile.func_174877_v(), currentEnergy, this.tile.func_145831_w().field_73011_w.getDimension(), 8.0);
            this.tile.func_70296_d();
        }
        this.prevEnergy = currentEnergy;
    }
}
