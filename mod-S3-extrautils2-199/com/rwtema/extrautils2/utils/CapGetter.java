// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import java.util.ArrayList;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;
import java.util.IdentityHashMap;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.rwtema.extrautils2.transfernodes.IPipeConnect;
import net.minecraftforge.items.IItemHandler;

public class CapGetter<T>
{
    public static CapGetter<IItemHandler> ItemHandler;
    public static CapGetter<IPipeConnect> PipeConnect;
    public static CapGetter<IFluidHandler> FluidHandler;
    private static IdentityHashMap<String, Capability<?>> providers;
    public static CapGetter<IEnergyStorage> energyReceiver;
    public static CapGetter<IEnergyStorage> energyExtractor;
    public static ArrayList<CapGetter<?>> caps;
    final Class<T> clazz;
    final Converter<?, T>[] converters;
    boolean init;
    Capability<T> capability;
    
    @SafeVarargs
    public CapGetter(final Class<T> clazz, final Converter<?, T>... converters) {
        this.clazz = clazz;
        this.converters = converters;
    }
    
    static <T> Capability<T> getCapability(final Class<T> clazz) {
        final String intern = clazz.getName().intern();
        return (Capability<T>)CapGetter.providers.get(intern);
    }
    
    public <R> R cast(final T instance) {
        return (R)this.capability.cast((Object)instance);
    }
    
    public boolean hasInterface(final ICapabilityProvider provider, final EnumFacing side) {
        if (!this.init) {
            this.capability = getCapability(this.clazz);
            this.init = (this.capability != null || Loader.instance().hasReachedState(LoaderState.AVAILABLE));
        }
        if (provider == null) {
            return false;
        }
        if (this.capability != null && this.hasCapability(provider, side)) {
            return true;
        }
        if (this.clazz.isInstance(provider)) {
            return true;
        }
        for (final Converter<?, T> converter : this.converters) {
            if (converter.canHandle(provider, side)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean hasCapability(final ICapabilityProvider provider, final EnumFacing side) {
        return provider.hasCapability((Capability)this.capability, side);
    }
    
    public T getInterface(final ICapabilityProvider provider, final EnumFacing side) {
        if (!this.init) {
            this.capability = getCapability(this.clazz);
            this.init = (this.capability != null || Loader.instance().hasReachedState(LoaderState.AVAILABLE));
        }
        if (provider == null) {
            return null;
        }
        if (this.capability != null && this.hasCapability(provider, side)) {
            return (T)provider.getCapability((Capability)this.capability, side);
        }
        if (this.clazz.isInstance(provider)) {
            return (T)provider;
        }
        for (final Converter<?, T> converter : this.converters) {
            final T convert = converter.convert(provider, side);
            if (convert != null) {
                return convert;
            }
        }
        return null;
    }
    
    static {
        CapGetter.ItemHandler = new CapGetter<IItemHandler>(IItemHandler.class, (Converter<?, IItemHandler>[])new Converter[0]);
        CapGetter.PipeConnect = new CapGetter<IPipeConnect>(IPipeConnect.class, new Converter[0]) {
            @Override
            public boolean hasInterface(final ICapabilityProvider provider, final EnumFacing side) {
                return provider instanceof IPipeConnect && ((IPipeConnect)provider).forceConnect(side);
            }
            
            @Override
            public IPipeConnect getInterface(final ICapabilityProvider provider, final EnumFacing side) {
                return null;
            }
        };
        CapGetter.FluidHandler = new CapGetter<IFluidHandler>(IFluidHandler.class, (Converter<?, IFluidHandler>[])new Converter[0]);
        CapGetter.providers = (IdentityHashMap)ObfuscationReflectionHelper.getPrivateValue((Class)CapabilityManager.class, (Object)CapabilityManager.INSTANCE, new String[] { "providers" });
        CapGetter.energyReceiver = new CapGetter<IEnergyStorage>(IEnergyStorage.class, new Converter[0]) {
            @Override
            protected boolean hasCapability(final ICapabilityProvider provider, final EnumFacing side) {
                if (!provider.hasCapability((Capability)this.capability, side)) {
                    return false;
                }
                final IEnergyStorage capability = (IEnergyStorage)provider.getCapability((Capability)this.capability, side);
                return capability != null && capability.canReceive();
            }
            
            @Override
            public IEnergyStorage getInterface(final ICapabilityProvider provider, final EnumFacing side) {
                final IEnergyStorage anInterface = super.getInterface(provider, side);
                return (anInterface != null && anInterface.canReceive()) ? anInterface : null;
            }
        };
        CapGetter.energyExtractor = new CapGetter<IEnergyStorage>(IEnergyStorage.class, new Converter[0]) {
            @Override
            protected boolean hasCapability(final ICapabilityProvider provider, final EnumFacing side) {
                if (!provider.hasCapability((Capability)this.capability, side)) {
                    return false;
                }
                final IEnergyStorage capability = (IEnergyStorage)provider.getCapability((Capability)this.capability, side);
                return capability != null && capability.canExtract();
            }
            
            @Override
            public IEnergyStorage getInterface(final ICapabilityProvider provider, final EnumFacing side) {
                final IEnergyStorage anInterface = super.getInterface(provider, side);
                return (anInterface != null && anInterface.canReceive()) ? anInterface : null;
            }
        };
        CapGetter.caps = Lists.newArrayList((Object[])new CapGetter[] { CapGetter.ItemHandler, CapGetter.PipeConnect, CapGetter.FluidHandler, CapGetter.energyReceiver });
    }
    
    public abstract static class Converter<S, T>
    {
        final Class<S> toConvert;
        
        protected Converter(final Class<S> toConvert) {
            this.toConvert = toConvert;
        }
        
        public T convert(final Object type, final EnumFacing side) {
            return this.canHandle(type, side) ? this.convertInstance(type, side) : null;
        }
        
        public boolean canHandle(final Object type, final EnumFacing side) {
            return this.toConvert.isInstance(type);
        }
        
        protected abstract T convertInstance(final S p0, final EnumFacing p1);
    }
}
