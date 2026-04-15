// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class SimpleCapabilityProvider<C> implements ICapabilitySerializable<NBTTagCompound>
{
    protected C instance;
    protected Capability<C> cap;
    
    public SimpleCapabilityProvider(final C inst, final Capability<C> c) {
        this.cap = c;
        this.instance = inst;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.cap.readNBT((Object)this.instance, (EnumFacing)null, (NBTBase)nbt);
    }
    
    public NBTTagCompound serializeNBT() {
        return (NBTTagCompound)this.cap.writeNBT((Object)this.instance, (EnumFacing)null);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == this.cap;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (this.cap != null && capability == this.cap) {
            return (T)this.cap.cast((Object)this.instance);
        }
        return null;
    }
}
