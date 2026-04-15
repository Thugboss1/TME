// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.capability;

import java.util.function.Consumer;
import javax.annotation.Nullable;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.ilexiconn.llibrary.LLibrary;
import java.util.IdentityHashMap;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.Map;

public enum EntityDataHandler
{
    INSTANCE;
    
    private final Map<Entity, List<IEntityData>> queuedEntityData;
    
    private EntityDataHandler() {
        this.queuedEntityData = new IdentityHashMap<Entity, List<IEntityData>>();
    }
    
    @Deprecated
    public <T extends Entity> void registerExtendedEntityData(final T entity, final IEntityData<T> entityData) {
        final IEntityDataCapability dataCap = (IEntityDataCapability)entity.getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
        if (dataCap == null) {
            final List<IEntityData> data = this.queuedEntityData.computeIfAbsent((Entity)entity, e -> new ArrayList());
            data.add(entityData);
        }
        else {
            dataCap.registerData(entityData);
        }
    }
    
    @Nullable
    public <T extends Entity> IEntityData<T> getEntityData(final T entity, final String identifier) {
        final IEntityDataCapability dataCap = (IEntityDataCapability)entity.getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
        if (dataCap == null) {
            throw new IllegalStateException("Cannot get entity data on entity without data cap");
        }
        return dataCap.getData(identifier);
    }
    
    public <T extends Entity> List<IEntityData<T>> getEntityData(final T entity) {
        final IEntityDataCapability dataCap = (IEntityDataCapability)entity.getCapability((Capability)LLibrary.ENTITY_DATA_CAPABILITY, (EnumFacing)null);
        if (dataCap == null) {
            throw new IllegalStateException("Cannot get entity data on entity without data cap");
        }
        return dataCap.getData();
    }
    
    @Deprecated
    public void putQueuedData(final Entity entity, final IEntityDataCapability dataCap) {
        final List<IEntityData> queuedData = this.queuedEntityData.remove(entity);
        if (queuedData != null) {
            queuedData.forEach(dataCap::registerData);
        }
    }
    
    @Deprecated
    public void releaseQueuedData(final Entity entity) {
        this.queuedEntityData.remove(entity);
    }
}
