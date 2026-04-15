// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.provider;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.IdentityHashMap;
import java.util.EnumMap;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class CapabilityBrokerDirectional implements ICapabilityProvider
{
    private final Map<EnumFacing, Map<Capability<?>, Object>> capabilities;
    private final Map<Capability<?>, Object> nonDirectionalCapabilities;
    
    public CapabilityBrokerDirectional() {
        this.capabilities = new EnumMap<EnumFacing, Map<Capability<?>, Object>>(EnumFacing.class);
        this.nonDirectionalCapabilities = new IdentityHashMap<Capability<?>, Object>();
    }
    
    public <T> CapabilityBrokerDirectional with(@Nullable final EnumFacing dir, final Capability<T> capability, final T aspect) {
        if (dir != null) {
            this.capabilities.computeIfAbsent(dir, k -> new IdentityHashMap()).put((Object)capability, (Object)aspect);
            return this;
        }
        return this.with(capability, aspect);
    }
    
    public <T> CapabilityBrokerDirectional with(final Capability<T> capability, final T aspect) {
        this.nonDirectionalCapabilities.put(capability, aspect);
        return this;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        if (facing != null) {
            final Map<Capability<?>, Object> dirCaps = this.capabilities.get(facing);
            if (dirCaps != null && dirCaps.containsKey(capability)) {
                return true;
            }
        }
        return this.nonDirectionalCapabilities.containsKey(capability);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (facing != null) {
            final Map<Capability<?>, Object> dirCaps = this.capabilities.get(facing);
            if (dirCaps != null) {
                final Object impl = dirCaps.get(capability);
                if (impl != null) {
                    return (T)impl;
                }
            }
        }
        return (T)this.nonDirectionalCapabilities.get(capability);
    }
}
