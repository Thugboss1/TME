// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.energy;

import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import thelm.packageddraconic.tile.TileMarkedInjector;
import net.minecraftforge.energy.IEnergyStorage;

public class EnergyStorageMarkedInjector implements IEnergyStorage
{
    public final TileMarkedInjector tile;
    protected long energy;
    
    public EnergyStorageMarkedInjector(final TileMarkedInjector tile) {
        this.tile = tile;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        this.tile.validateCraftingInventory();
        final IFusionCraftingInventory inv = this.tile.getCraftingInventory();
        if (inv != null) {
            final long ingCost = inv.getIngredientEnergyCost();
            final long storageMaxReceive = ingCost / (300 - this.tile.getPedestalTier() * 80);
            final int energyReceived = (int)Math.min(ingCost - this.energy, Math.min(storageMaxReceive, maxReceive));
            if (!simulate) {
                this.energy += energyReceived;
                this.tile.func_70296_d();
            }
            return energyReceived;
        }
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return (int)Math.min(2147483647L, this.getExtendedEnergyStored());
    }
    
    public long getExtendedEnergyStored() {
        return this.energy;
    }
    
    public int getMaxEnergyStored() {
        return (int)Math.min(2147483647L, this.getExtendedMaxEnergyStored());
    }
    
    public long getExtendedMaxEnergyStored() {
        this.tile.validateCraftingInventory();
        final IFusionCraftingInventory inv = this.tile.getCraftingInventory();
        return (inv != null) ? inv.getIngredientEnergyCost() : 0L;
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return true;
    }
    
    public EnergyStorageMarkedInjector readFromNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74763_f("Energy");
        return this;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.energy < 0L) {
            this.energy = 0L;
        }
        nbt.func_74772_a("Energy", this.energy);
        return nbt;
    }
    
    public void setEnergyStored(final long energy) {
        this.energy = energy;
        if (this.energy < 0L) {
            this.energy = 0L;
        }
    }
    
    public void modifyEnergyStored(final long energy) {
        this.energy += energy;
        if (this.energy < 0L) {
            this.energy = 0L;
        }
    }
}
