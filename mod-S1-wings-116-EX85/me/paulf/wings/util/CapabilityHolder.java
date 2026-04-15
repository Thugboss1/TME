// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import java.util.function.Supplier;
import net.minecraftforge.common.capabilities.Capability;
import java.util.function.Function;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public final class CapabilityHolder<T extends ICapabilityProvider, R, S extends State<T, R>>
{
    private final Function<Capability<R>, S> presence;
    private S state;
    
    private CapabilityHolder(final Function<Capability<R>, S> presence, final S state) {
        this.presence = presence;
        this.state = state;
    }
    
    public S state() {
        return this.state;
    }
    
    public void inject(final Capability<R> capability) {
        this.state = this.presence.apply(capability);
    }
    
    public static <T extends ICapabilityProvider, R> CapabilityHolder<T, R, State<T, R>> create() {
        return create(() -> new SimpleAbsentState(), x$0 -> new SimplePresentState(x$0));
    }
    
    public static <T extends ICapabilityProvider, R, S extends State<T, R>> CapabilityHolder<T, R, S> create(final Supplier<S> absence, final Function<Capability<R>, S> presence) {
        return new CapabilityHolder<T, R, S>(presence, absence.get());
    }
    
    public abstract static class AbsentState<T extends ICapabilityProvider, R> implements State<T, R>
    {
        @Override
        public final boolean has(final T provider, @Nullable final EnumFacing side) {
            return false;
        }
        
        @Nullable
        @Override
        public final R get(final T provider, @Nullable final EnumFacing side) {
            return null;
        }
        
        @Override
        public final <U extends R> CapabilityProviders.NonSerializingSingleBuilder<U> providerBuilder(final U instance) {
            return CapabilityProviders.emptyBuilder();
        }
    }
    
    public abstract static class PresentState<T extends ICapabilityProvider, R> implements State<T, R>
    {
        protected final Capability<R> capability;
        
        protected PresentState(final Capability<R> capability) {
            this.capability = capability;
        }
        
        @Override
        public final boolean has(final T provider, @Nullable final EnumFacing side) {
            return provider.hasCapability((Capability)this.capability, side);
        }
        
        @Nullable
        @Override
        public final R get(final T provider, @Nullable final EnumFacing side) {
            return (R)provider.getCapability((Capability)this.capability, side);
        }
        
        @Override
        public final <U extends R> CapabilityProviders.NonSerializingSingleBuilder<U> providerBuilder(final U instance) {
            return CapabilityProviders.builder(this.capability, instance);
        }
    }
    
    private static final class SimpleAbsentState<T extends ICapabilityProvider, R> extends AbsentState<T, R>
    {
    }
    
    private static final class SimplePresentState<T extends ICapabilityProvider, R> extends PresentState<T, R>
    {
        private SimplePresentState(final Capability<R> capability) {
            super(capability);
        }
    }
    
    public interface State<T extends ICapabilityProvider, R>
    {
        boolean has(final T p0, @Nullable final EnumFacing p1);
        
        @Nullable
        R get(final T p0, @Nullable final EnumFacing p1);
        
         <U extends R> CapabilityProviders.NonSerializingSingleBuilder<U> providerBuilder(final U p0);
    }
}
