// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.capabilities;

import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class ItemCapabilityProvider implements ICapabilityProvider
{
    public Map<Capability<?>, Object> CAPS;
    
    public ItemCapabilityProvider() {
        this.CAPS = new HashMap<Capability<?>, Object>();
    }
    
    public <T> void putCapability(final Capability<T> cap, final T instance) {
        this.CAPS.put(cap, instance);
    }
    
    public void clearCaps(final EnumFacing... facings) {
        this.CAPS.clear();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return this.CAPS.containsKey(capability);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)this.CAPS.get(capability);
    }
}
