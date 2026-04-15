// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.nbt.NBTBase;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import mekanism.api.energy.IStrictEnergyStorage;

public class DefaultStrictEnergyStorage implements IStrictEnergyStorage, INBTSerializable<NBTTagCompound>
{
    private double energyStored;
    private double maxEnergy;
    
    public DefaultStrictEnergyStorage() {
        this(0.0);
    }
    
    public DefaultStrictEnergyStorage(final double capacity) {
        this.energyStored = 0.0;
        this.maxEnergy = capacity;
    }
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IStrictEnergyStorage.class, (Capability.IStorage)new DefaultStorageHelper.DefaultStorage(), (Callable)DefaultStrictEnergyStorage::new);
    }
    
    @Override
    public double getEnergy() {
        return this.energyStored;
    }
    
    @Override
    public void setEnergy(final double energy) {
        this.energyStored = energy;
    }
    
    @Override
    public double getMaxEnergy() {
        return this.maxEnergy;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74780_a("maxEnergy", this.getMaxEnergy());
        tag.func_74780_a("energyStored", this.getEnergy());
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.setEnergy(nbt.func_74769_h("energyStored"));
        this.maxEnergy = nbt.func_74769_h("maxEnergy");
    }
}
