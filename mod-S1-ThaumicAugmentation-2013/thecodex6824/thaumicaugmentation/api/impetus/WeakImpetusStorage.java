// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

import net.minecraft.nbt.NBTBase;
import java.lang.ref.WeakReference;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class WeakImpetusStorage implements IImpetusStorage, INBTSerializable<NBTTagCompound>
{
    protected WeakReference<IImpetusStorage> wrapped;
    
    public WeakImpetusStorage() {
        this.wrapped = new WeakReference<IImpetusStorage>(null);
    }
    
    public WeakImpetusStorage(final IImpetusStorage storage) {
        this.bind(storage);
    }
    
    public void bind(final IImpetusStorage storage) {
        this.wrapped = new WeakReference<IImpetusStorage>(storage);
    }
    
    public boolean isValid() {
        return this.wrapped.get() != null;
    }
    
    @Override
    public boolean canExtract() {
        final IImpetusStorage s = this.wrapped.get();
        return s != null && s.canExtract();
    }
    
    @Override
    public boolean canReceive() {
        final IImpetusStorage s = this.wrapped.get();
        return s != null && s.canReceive();
    }
    
    @Override
    public long extractEnergy(final long maxToExtract, final boolean simulate) {
        final IImpetusStorage s = this.wrapped.get();
        return (s != null) ? s.extractEnergy(maxToExtract, simulate) : 0L;
    }
    
    @Override
    public long receiveEnergy(final long maxToReceive, final boolean simulate) {
        final IImpetusStorage s = this.wrapped.get();
        return (s != null) ? s.extractEnergy(maxToReceive, simulate) : 0L;
    }
    
    @Override
    public long getEnergyStored() {
        final IImpetusStorage s = this.wrapped.get();
        return (s != null) ? s.getEnergyStored() : 0L;
    }
    
    @Override
    public long getMaxEnergyStored() {
        final IImpetusStorage s = this.wrapped.get();
        return (s != null) ? s.getMaxEnergyStored() : 0L;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
    }
    
    public NBTTagCompound serializeNBT() {
        return new NBTTagCompound();
    }
}
