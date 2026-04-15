// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.stream.Stream;
import net.ilexiconn.llibrary.server.capability.IEntityData;
import java.util.Iterator;
import net.ilexiconn.llibrary.server.capability.EntityDataHandler;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import net.ilexiconn.llibrary.LLibrary;
import java.util.IdentityHashMap;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.Map;

public enum EntityPropertiesHandler
{
    INSTANCE;
    
    private Map<Class<? extends EntityProperties>, String> propertiesIDMap;
    private Map<Class<? extends Entity>, List<Class<? extends EntityProperties<?>>>> registeredProperties;
    private Map<Class<? extends Entity>, List<String>> entityPropertiesCache;
    private Map<EntityPlayerMP, List<PropertiesTracker<?>>> trackerMap;
    
    private EntityPropertiesHandler() {
        this.propertiesIDMap = new HashMap<Class<? extends EntityProperties>, String>();
        this.registeredProperties = new HashMap<Class<? extends Entity>, List<Class<? extends EntityProperties<?>>>>();
        this.entityPropertiesCache = new HashMap<Class<? extends Entity>, List<String>>();
        this.trackerMap = new IdentityHashMap<EntityPlayerMP, List<PropertiesTracker<?>>>();
    }
    
    public <E extends Entity, T extends EntityProperties<E>> void registerProperties(final Class<T> propertiesClass) {
        T properties;
        try {
            final Constructor<T> constructor = propertiesClass.getConstructor((Class<?>[])new Class[0]);
            properties = constructor.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.fatal("Failed to register entity properties", (Throwable)e);
            return;
        }
        if (this.propertiesIDMap.containsValue(properties.getID())) {
            LLibrary.LOGGER.fatal("Duplicate entity properties with ID {}", (Object)properties.getID());
            return;
        }
        this.propertiesIDMap.put(propertiesClass, properties.getID());
        final Class<E> entityClass = properties.getEntityClass();
        final List<Class<? extends EntityProperties<?>>> list = this.registeredProperties.computeIfAbsent((Class<? extends Entity>)entityClass, k -> new ArrayList());
        list.add(propertiesClass);
    }
    
    public <T extends EntityProperties<?>> T getProperties(final Entity entity, final Class<T> propertiesClass) {
        if (entity != null) {
            final String identifier = this.propertiesIDMap.get(propertiesClass);
            if (identifier != null) {
                return (T)(EntityProperties)EntityDataHandler.INSTANCE.getEntityData(entity, identifier);
            }
        }
        return null;
    }
    
    public <T extends Entity> void addTracker(final EntityPlayerMP player, final T entity) {
        final List<String> entityProperties = this.entityPropertiesCache.get(entity.getClass());
        if (entityProperties != null) {
            final List<PropertiesTracker<?>> trackerList = this.getEntityTrackers(player);
            for (final String propID : entityProperties) {
                final IEntityData extendedProperties = EntityDataHandler.INSTANCE.getEntityData(entity, propID);
                if (extendedProperties instanceof EntityProperties) {
                    final EntityProperties properties = (EntityProperties)extendedProperties;
                    if (properties.getTrackingTime() < 0) {
                        continue;
                    }
                    final PropertiesTracker<T> tracker = properties.createTracker(entity);
                    tracker.setReady();
                    trackerList.add(tracker);
                }
            }
        }
    }
    
    public void removeTracker(final EntityPlayerMP player, final Entity entity) {
        final List<PropertiesTracker<?>> trackerList = this.getEntityTrackers(player);
        if (trackerList != null && !trackerList.isEmpty()) {
            final Iterator<PropertiesTracker<?>> iterator = trackerList.iterator();
            while (iterator.hasNext()) {
                final PropertiesTracker<?> tracker = iterator.next();
                if (((Entity)tracker.getEntity()).equals(entity)) {
                    iterator.remove();
                    tracker.removeTracker();
                }
            }
        }
    }
    
    public boolean hasEntityInCache(final Class<? extends Entity> entityClass) {
        return this.entityPropertiesCache.containsKey(entityClass);
    }
    
    public void addEntityToCache(final Class<? extends Entity> entityClass, final List<String> propertyIDs) {
        this.entityPropertiesCache.put(entityClass, propertyIDs);
    }
    
    public Stream<Map.Entry<Class<? extends Entity>, List<Class<? extends EntityProperties<?>>>>> getRegisteredProperties() {
        return this.registeredProperties.entrySet().stream();
    }
    
    public List<PropertiesTracker<?>> getEntityTrackers(final EntityPlayerMP player) {
        return this.trackerMap.computeIfAbsent(player, p -> new ArrayList());
    }
    
    public Iterator<Map.Entry<EntityPlayerMP, List<PropertiesTracker<?>>>> getTrackerIterator() {
        return this.trackerMap.entrySet().iterator();
    }
    
    @SubscribeEvent
    public void onPlayerLogOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            this.trackerMap.remove(event.player);
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        final EntityPlayer player = event.getOriginal();
        if (player instanceof EntityPlayerMP) {
            this.trackerMap.remove(player);
        }
    }
}
