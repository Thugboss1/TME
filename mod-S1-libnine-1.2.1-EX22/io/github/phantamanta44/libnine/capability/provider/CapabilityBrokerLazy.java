// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.provider;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import java.util.HashSet;
import java.util.Set;
import net.minecraftforge.common.capabilities.Capability;
import java.util.function.Function;

public class CapabilityBrokerLazy extends CapabilityBroker
{
    private final Function<Capability<?>, Object> factory;
    private final Set<Capability<?>> closedSet;
    
    public CapabilityBrokerLazy(final Function<Capability<?>, Object> factory) {
        this.factory = factory;
        this.closedSet = new HashSet<Capability<?>>();
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return super.hasCapability(capability, facing) || (!this.closedSet.contains(capability) && this.tryLateResolve(capability) != null);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        final T aspect = super.getCapability(capability, facing);
        return (aspect != null) ? aspect : (this.closedSet.contains(capability) ? null : this.tryLateResolve(capability));
    }
    
    @Nullable
    private <T> T tryLateResolve(final Capability<T> capability) {
        this.closedSet.add(capability);
        final T aspect = (T)this.factory.apply(capability);
        if (aspect != null) {
            this.with(capability, aspect);
        }
        return aspect;
    }
}
