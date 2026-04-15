// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.capabilities;

import java.util.function.BiFunction;
import java.util.HashMap;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class SidedCapabilityProvider implements ICapabilityProvider
{
    public Map<EnumFacing, Map<Capability<?>, Object>> CAPS;
    
    public SidedCapabilityProvider() {
        this.CAPS = new HashMap<EnumFacing, Map<Capability<?>, Object>>();
    }
    
    public <T> void putCapability(final Capability<T> cap, final T instance) {
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            this.putCapability(f, cap, instance);
        }
    }
    
    public <T> void putCapability(final EnumFacing side, final Capability<T> cap, final T instance) {
        this.CAPS.computeIfAbsent(side, k -> new HashMap()).put((Object)cap, (Object)instance);
    }
    
    public void clearCaps(final EnumFacing... facings) {
        for (final EnumFacing facing : facings) {
            this.CAPS.remove(facing);
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        final Map<Capability<?>, ?> SIDED = this.CAPS.get(facing);
        return SIDED != null && SIDED.containsKey(capability);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        final Map<Capability<?>, ?> SIDED = this.CAPS.get(facing);
        if (SIDED != null) {
            return (T)SIDED.get(capability);
        }
        return null;
    }
    
    public <T> T getCapabilityOr(final Capability<T> capability, final EnumFacing facing, final BiFunction<Capability<T>, EnumFacing, T> def) {
        if (!this.hasCapability(capability, facing)) {
            return def.apply(capability, facing);
        }
        return this.getCapability(capability, facing);
    }
}
