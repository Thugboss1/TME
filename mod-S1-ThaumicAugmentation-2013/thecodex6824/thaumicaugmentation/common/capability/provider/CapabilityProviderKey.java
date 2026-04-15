// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability.provider;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.item.CapabilityWardAuthenticator;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.common.capability.WardAuthenticatorKey;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class CapabilityProviderKey implements ICapabilitySerializable<NBTTagCompound>
{
    protected WardAuthenticatorKey cap;
    
    public CapabilityProviderKey(final WardAuthenticatorKey k) {
        this.cap = k;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.cap.deserializeNBT(nbt);
    }
    
    public NBTTagCompound serializeNBT() {
        return this.cap.serializeNBT();
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityWardAuthenticator.WARD_AUTHENTICATOR;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityWardAuthenticator.WARD_AUTHENTICATOR) ? CapabilityWardAuthenticator.WARD_AUTHENTICATOR.cast((Object)this.cap) : null);
    }
}
