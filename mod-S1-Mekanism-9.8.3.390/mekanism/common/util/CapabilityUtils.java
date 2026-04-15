// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.function.Consumer;
import org.jetbrains.annotations.Contract;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public final class CapabilityUtils
{
    @Contract("null, _, _ -> false; _, null, _ -> false")
    public static boolean hasCapability(final ICapabilityProvider provider, final Capability<?> cap, final EnumFacing side) {
        return provider != null && cap != null && provider.hasCapability((Capability)cap, side);
    }
    
    @Contract("null, _, _ -> null; _, null, _ -> null")
    public static <T> T getCapability(final ICapabilityProvider provider, final Capability<T> cap, final EnumFacing side) {
        if (provider == null || cap == null) {
            return null;
        }
        return (T)provider.getCapability((Capability)cap, side);
    }
    
    public static <T> void runIfCap(final ICapabilityProvider provider, final Capability<T> cap, final EnumFacing side, final Consumer<T> action) {
        final T capability = getCapability(provider, cap, side);
        if (capability != null) {
            action.accept(capability);
        }
    }
    
    public static <T> OptionalCapability withCapability(final ICapabilityProvider provider, final Capability<T> cap, final EnumFacing side, final Consumer<T> consumer) {
        return new OptionalCapability(provider).orElseWith(cap, side, consumer);
    }
    
    public static <T> OptionalCapability withCapability(final boolean testResult, final ICapabilityProvider provider, final Capability<T> cap, final EnumFacing side, final Consumer<T> consumer) {
        return new OptionalCapability(provider).orElseWith(testResult, cap, side, consumer);
    }
    
    public static class OptionalCapability
    {
        private final ICapabilityProvider provider;
        
        OptionalCapability(final ICapabilityProvider provider) {
            this.provider = provider;
        }
        
        public <T> OptionalCapability orElseWith(final Capability<T> capability, final EnumFacing side, final Consumer<T> consumer) {
            final T cap = (T)this.provider.getCapability((Capability)capability, side);
            if (cap != null) {
                consumer.accept(cap);
                return NoOpOptionalCapability.INSTANCE;
            }
            return this;
        }
        
        public <T> OptionalCapability orElseWith(final boolean testResult, final Capability<T> capability, final EnumFacing side, final Consumer<T> consumer) {
            if (!testResult) {
                return this;
            }
            return this.orElseWith(capability, side, consumer);
        }
    }
    
    public static class NoOpOptionalCapability extends OptionalCapability
    {
        public static final NoOpOptionalCapability INSTANCE;
        
        private NoOpOptionalCapability() {
            super(null);
        }
        
        @Override
        public <T> OptionalCapability orElseWith(final Capability<T> capability, final EnumFacing side, final Consumer<T> consumer) {
            return this;
        }
        
        @Override
        public <T> OptionalCapability orElseWith(final boolean testResult, final Capability<T> capability, final EnumFacing side, final Consumer<T> consumer) {
            return this;
        }
        
        static {
            INSTANCE = new NoOpOptionalCapability();
        }
    }
}
