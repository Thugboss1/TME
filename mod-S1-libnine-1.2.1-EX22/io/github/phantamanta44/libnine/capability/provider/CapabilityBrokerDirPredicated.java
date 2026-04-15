// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.provider;

import java.util.Iterator;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import java.util.IdentityHashMap;
import java.util.function.BiPredicate;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import java.util.Collection;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class CapabilityBrokerDirPredicated implements ICapabilityProvider
{
    private final Map<Capability<?>, Collection<IPair<BiPredicate, ?>>> capabilities;
    
    public CapabilityBrokerDirPredicated() {
        this.capabilities = new IdentityHashMap<Capability<?>, Collection<IPair<BiPredicate, ?>>>();
    }
    
    public <T> CapabilityBrokerDirPredicated with(final Capability<T> capability, final T aspect, final BiPredicate<T, EnumFacing> condition) {
        this.capabilities.computeIfAbsent((net.minecraftforge.common.capabilities.Capability<?>)capability, k -> new ArrayList()).add((Object)IPair.of(condition, aspect));
        return this;
    }
    
    public <T> CapabilityBrokerDirPredicated with(final Capability<T> capability, final T aspect) {
        return this.with(capability, aspect, (a, f) -> true);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        final Collection<IPair<BiPredicate, ?>> impls = this.capabilities.get(capability);
        if (impls == null) {
            return false;
        }
        for (final IPair<BiPredicate, ?> entry : impls) {
            if (entry.getA().test(entry.getB(), facing)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        final Collection<IPair<BiPredicate, ?>> impls = this.capabilities.get(capability);
        if (impls == null) {
            return null;
        }
        for (final IPair<BiPredicate, ?> entry : impls) {
            if (entry.getA().test(entry.getB(), facing)) {
                return (T)entry.getB();
            }
        }
        return null;
    }
}
