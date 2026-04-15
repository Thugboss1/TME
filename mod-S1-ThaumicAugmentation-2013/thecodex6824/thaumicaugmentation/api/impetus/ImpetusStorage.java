// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class ImpetusStorage implements IImpetusStorage, INBTSerializable<NBTTagCompound>
{
    protected long energy;
    protected long maxEnergy;
    protected long maxReceive;
    protected long maxExtract;
    
    public ImpetusStorage(final long maxEnergy) {
        this(maxEnergy, maxEnergy, maxEnergy, 0L);
    }
    
    public ImpetusStorage(final long maxEnergy, final long maxTransfer) {
        this(maxEnergy, maxTransfer, maxTransfer, 0L);
    }
    
    public ImpetusStorage(final long maxEnergy, final long maxReceive, final long maxExtract) {
        this(maxEnergy, maxReceive, maxExtract, 0L);
    }
    
    public ImpetusStorage(final long maxEnergy, final long maxReceive, final long maxExtract, final long initialEnergy) {
        this.energy = Math.max(0L, Math.min(maxEnergy, initialEnergy));
        this.maxEnergy = maxEnergy;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
    }
    
    @Override
    public boolean canExtract() {
        return this.maxExtract > 0L;
    }
    
    @Override
    public boolean canReceive() {
        return this.maxReceive > 0L;
    }
    
    @Override
    public long extractEnergy(final long maxToExtract, final boolean simulate) {
        if (this.canExtract()) {
            final long amount = Math.min(this.energy, Math.min(this.maxExtract, maxToExtract));
            if (!simulate) {
                this.energy -= amount;
            }
            return amount;
        }
        return 0L;
    }
    
    @Override
    public long receiveEnergy(final long maxToReceive, final boolean simulate) {
        if (this.canReceive()) {
            final long amount = Math.min(Math.min(this.maxReceive, maxToReceive), this.maxEnergy - this.energy);
            if (!simulate) {
                this.energy += amount;
            }
            return amount;
        }
        return 0L;
    }
    
    @Override
    public long getEnergyStored() {
        return this.energy;
    }
    
    @Override
    public long getMaxEnergyStored() {
        return this.maxEnergy;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74763_f("energy");
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74772_a("energy", this.energy);
        return tag;
    }
}
