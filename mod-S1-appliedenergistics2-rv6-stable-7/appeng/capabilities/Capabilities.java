// 
// Decompiled by Procyon v0.6.0
// 

package appeng.capabilities;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import appeng.integration.IntegrationType;
import appeng.integration.IntegrationRegistry;
import net.minecraftforge.common.capabilities.CapabilityInject;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.energy.IEnergyStorage;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;
import appeng.api.storage.ISpatialDimension;
import appeng.api.storage.IStorageMonitorableAccessor;
import net.minecraftforge.common.capabilities.Capability;

public final class Capabilities
{
    public static Capability<IStorageMonitorableAccessor> STORAGE_MONITORABLE_ACCESSOR;
    public static Capability<ISpatialDimension> SPATIAL_DIMENSION;
    public static Capability<ITeslaConsumer> TESLA_CONSUMER;
    public static Capability<ITeslaHolder> TESLA_HOLDER;
    public static Capability<IEnergyStorage> FORGE_ENERGY;
    
    private Capabilities() {
    }
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IStorageMonitorableAccessor.class, (Capability.IStorage)createNullStorage(), (Callable)NullMENetworkAccessor::new);
        CapabilityManager.INSTANCE.register((Class)ISpatialDimension.class, (Capability.IStorage)createNullStorage(), (Callable)NullSpatialDimension::new);
    }
    
    @CapabilityInject(IStorageMonitorableAccessor.class)
    private static void capIStorageMonitorableAccessorRegistered(final Capability<IStorageMonitorableAccessor> cap) {
        Capabilities.STORAGE_MONITORABLE_ACCESSOR = cap;
    }
    
    @CapabilityInject(ISpatialDimension.class)
    private static void capISpatialDimensionRegistered(final Capability<ISpatialDimension> cap) {
        Capabilities.SPATIAL_DIMENSION = cap;
    }
    
    @CapabilityInject(ITeslaConsumer.class)
    private static void capITeslaConsumerRegistered(final Capability<ITeslaConsumer> cap) {
        if (IntegrationRegistry.INSTANCE.isEnabled(IntegrationType.TESLA)) {
            Capabilities.TESLA_CONSUMER = cap;
        }
    }
    
    @CapabilityInject(ITeslaHolder.class)
    private static void capITeslaHolderRegistered(final Capability<ITeslaHolder> cap) {
        if (IntegrationRegistry.INSTANCE.isEnabled(IntegrationType.TESLA)) {
            Capabilities.TESLA_HOLDER = cap;
        }
    }
    
    @CapabilityInject(IEnergyStorage.class)
    private static void capIEnergyStorageRegistered(final Capability<IEnergyStorage> cap) {
        Capabilities.FORGE_ENERGY = cap;
    }
    
    private static <T> Capability.IStorage<T> createNullStorage() {
        return (Capability.IStorage<T>)new Capability.IStorage<T>() {
            public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
                return null;
            }
            
            public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase nbt) {
            }
        };
    }
}
