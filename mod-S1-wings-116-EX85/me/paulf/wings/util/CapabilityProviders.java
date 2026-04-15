// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraftforge.common.util.INBTSerializable;
import java.util.function.Consumer;
import com.google.common.collect.UnmodifiableIterator;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public final class CapabilityProviders
{
    private CapabilityProviders() {
    }
    
    public static ICapabilityProvider empty() {
        return (ICapabilityProvider)EmptyProvider.INSTANCE;
    }
    
    public static <T> NonSerializingSingleBuilder<T> emptyBuilder() {
        return (NonSerializingSingleBuilder<T>)EmptySingleBuilder.INSTANCE;
    }
    
    public static <T> NonSerializingSingleBuilder<T> builder(final Capability<? super T> capability, final T instance) {
        return new NonSerializingSingleBuilderImpl<T>((Capability)capability, (Object)instance);
    }
    
    public static <T> SingleBuilder<T> builder(final Capability<T> capability) {
        return new NonSerializingSingleBuilderImpl((Capability)capability, capability.getDefaultInstance()).serializedBy((NBTSerializer)new NBTSerializer<T, NBTBase>() {
            @Override
            public NBTBase serialize(final T instance) {
                return capability.writeNBT((Object)instance, (EnumFacing)null);
            }
            
            @Override
            public T deserialize(final NBTBase compound) {
                final T instance = (T)capability.getDefaultInstance();
                capability.readNBT((Object)instance, (EnumFacing)null, compound);
                return instance;
            }
        });
    }
    
    public static CompositeBuilder builder() {
        return new CompositeBuilderImpl();
    }
    
    private static final class CompositeBuilderImpl implements CompositeBuilder
    {
        private final ImmutableList.Builder<ICapabilityProvider> providers;
        
        private CompositeBuilderImpl() {
            this((ImmutableList.Builder<ICapabilityProvider>)ImmutableList.builder());
        }
        
        private CompositeBuilderImpl(final ImmutableList.Builder<ICapabilityProvider> providers) {
            this.providers = providers;
        }
        
        @Override
        public CompositeBuilder add(final ICapabilityProvider provider) {
            this.providers.add((Object)provider);
            return this;
        }
        
        @Override
        public ICapabilityProvider build() {
            final ImmutableList<ICapabilityProvider> providers = (ImmutableList<ICapabilityProvider>)this.providers.build();
            switch (providers.size()) {
                case 0: {
                    return CapabilityProviders.empty();
                }
                case 1: {
                    return (ICapabilityProvider)Iterables.getOnlyElement((Iterable)providers);
                }
                default: {
                    return (ICapabilityProvider)new CompositeProvider((ImmutableList)providers);
                }
            }
        }
    }
    
    private static final class CompositeProvider implements ICapabilityProvider
    {
        private final ImmutableList<ICapabilityProvider> providers;
        
        private CompositeProvider(final ImmutableList<ICapabilityProvider> providers) {
            this.providers = providers;
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            for (final ICapabilityProvider provider : this.providers) {
                if (provider.hasCapability((Capability)capability, facing)) {
                    return true;
                }
            }
            return false;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            for (final ICapabilityProvider provider : this.providers) {
                final T instance = (T)provider.getCapability((Capability)capability, facing);
                if (instance != null) {
                    return instance;
                }
            }
            return null;
        }
    }
    
    private static final class EmptySingleBuilder<T> implements NonSerializingSingleBuilder<T>
    {
        private static final EmptySingleBuilder<?> INSTANCE;
        
        @Override
        public <N extends NBTBase> SingleBuilder<T> serializedBy(final NBTSerializer<T, N> serializer) {
            return this;
        }
        
        @Override
        public SingleBuilder<T> peek(final Consumer<T> consumer) {
            return this;
        }
        
        @Override
        public ICapabilityProvider build() {
            return CapabilityProviders.empty();
        }
        
        static {
            INSTANCE = new EmptySingleBuilder<Object>();
        }
    }
    
    private static final class EmptyProvider implements ICapabilityProvider
    {
        private static final EmptyProvider INSTANCE;
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return false;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            return null;
        }
        
        static {
            INSTANCE = new EmptyProvider();
        }
    }
    
    private abstract static class SingleProvider<T> implements ICapabilityProvider
    {
        final Capability<? super T> capability;
        T instance;
        
        private SingleProvider(final Capability<? super T> capability, final T instance) {
            this.capability = capability;
            this.instance = instance;
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return this.capability == capability;
        }
        
        @Nullable
        public <C> C getCapability(@Nonnull final Capability<C> capability, @Nullable final EnumFacing facing) {
            return (C)((this.capability == capability) ? this.capability.cast((Object)this.instance) : null);
        }
    }
    
    private static final class SimpleSingleProvider<T> extends SingleProvider<T>
    {
        private SimpleSingleProvider(final Capability<? super T> capability, final T instance) {
            super((Capability)capability, (Object)instance);
        }
    }
    
    private static final class SerializingSingleProvider<T, N extends NBTBase> extends SingleProvider<T> implements INBTSerializable<N>
    {
        final NBTSerializer<T, N> serializer;
        
        private SerializingSingleProvider(final Capability<? super T> capability, final T instance, final NBTSerializer<T, N> serializer) {
            super((Capability)capability, (Object)instance);
            this.serializer = serializer;
        }
        
        public N serializeNBT() {
            return this.serializer.serialize((T)this.instance);
        }
        
        public void deserializeNBT(final N compound) {
            this.instance = (T)this.serializer.deserialize(compound);
        }
    }
    
    private abstract static class AbstractSingleBuilder<T> implements SingleBuilder<T>
    {
        final Capability<? super T> capability;
        final T instance;
        
        AbstractSingleBuilder(final Capability<? super T> capability, final T instance) {
            this.capability = capability;
            this.instance = instance;
        }
    }
    
    private static final class NonSerializingSingleBuilderImpl<T> extends AbstractSingleBuilder<T> implements NonSerializingSingleBuilder<T>
    {
        private NonSerializingSingleBuilderImpl(final Capability<? super T> capability, final T instance) {
            super(capability, instance);
        }
        
        @Override
        public <N extends NBTBase> SerializingSingleBuilderImpl<T, N> serializedBy(final NBTSerializer<T, N> serializer) {
            return new SerializingSingleBuilderImpl<T, N>((Capability)this.capability, (Object)this.instance, (NBTSerializer)serializer);
        }
        
        @Override
        public NonSerializingSingleBuilder<T> peek(final Consumer<T> consumer) {
            consumer.accept(this.instance);
            return this;
        }
        
        @Override
        public ICapabilityProvider build() {
            return (ICapabilityProvider)new SimpleSingleProvider((Capability)this.capability, (Object)this.instance);
        }
    }
    
    private static final class SerializingSingleBuilderImpl<T, N extends NBTBase> extends AbstractSingleBuilder<T> implements SingleBuilder<T>
    {
        private final NBTSerializer<T, N> serializer;
        
        private SerializingSingleBuilderImpl(final Capability<? super T> capability, final T instance, final NBTSerializer<T, N> serializer) {
            super(capability, instance);
            this.serializer = serializer;
        }
        
        @Override
        public SerializingSingleBuilderImpl<T, N> peek(final Consumer<T> consumer) {
            consumer.accept((T)this.instance);
            return this;
        }
        
        @Override
        public ICapabilityProvider build() {
            return (ICapabilityProvider)new SerializingSingleProvider((Capability)this.capability, (Object)this.instance, (NBTSerializer)this.serializer);
        }
    }
    
    public interface SingleBuilder<T>
    {
        SingleBuilder<T> peek(final Consumer<T> p0);
        
        ICapabilityProvider build();
    }
    
    public interface NonSerializingSingleBuilder<T> extends SingleBuilder<T>
    {
         <N extends NBTBase> SingleBuilder<T> serializedBy(final NBTSerializer<T, N> p0);
    }
    
    public interface CompositeBuilder
    {
        CompositeBuilder add(final ICapabilityProvider p0);
        
        ICapabilityProvider build();
    }
}
