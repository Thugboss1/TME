// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public final class NullCapabilityProvider$ implements ICapabilityProvider
{
    public static final NullCapabilityProvider$ MODULE$;
    
    static {
        new NullCapabilityProvider$();
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return false;
    }
    
    private NullCapabilityProvider$() {
        MODULE$ = this;
    }
}
