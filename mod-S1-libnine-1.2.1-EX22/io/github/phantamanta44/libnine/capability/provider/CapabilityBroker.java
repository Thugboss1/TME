// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.provider;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import java.util.IdentityHashMap;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class CapabilityBroker implements ICapabilityProvider
{
    private final Map<Capability<?>, Object> capabilities;
    
    public CapabilityBroker() {
        this.capabilities = new IdentityHashMap<Capability<?>, Object>();
    }
    
    public <T> CapabilityBroker with(final Capability<T> capability, final T aspect) {
        this.capabilities.put(capability, aspect);
        return this;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.capabilities.containsKey(capability);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)this.capabilities.get(capability);
    }
}
