// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.Set;
import net.minecraft.world.World;
import net.ilexiconn.llibrary.server.capability.IEntityData;
import net.minecraft.entity.Entity;

public abstract class EntityProperties<T extends Entity> implements IEntityData<T>
{
    private World world;
    private T entity;
    private Set<PropertiesTracker<?>> trackers;
    
    public EntityProperties() {
        this.trackers = Collections.newSetFromMap(new WeakHashMap<PropertiesTracker<?>, Boolean>());
    }
    
    @Override
    public final void init(final T entity, final World world) {
        this.entity = entity;
        this.world = world;
        this.init();
    }
    
    public Set<PropertiesTracker<?>> getTrackers() {
        return this.trackers;
    }
    
    public void sync() {
        this.trackers.forEach(PropertiesTracker::setReady);
    }
    
    public final World getWorld() {
        return this.world;
    }
    
    public final T getEntity() {
        return this.entity;
    }
    
    public abstract void init();
    
    @Override
    public abstract String getID();
    
    public abstract Class<T> getEntityClass();
    
    public int getTrackingTime() {
        return -1;
    }
    
    public int getTrackingUpdateTime() {
        return 0;
    }
    
    public void saveTrackingSensitiveData(final NBTTagCompound compound) {
        this.saveNBTData(compound);
    }
    
    public void loadTrackingSensitiveData(final NBTTagCompound compound) {
        this.loadNBTData(compound);
    }
    
    public void onSync() {
    }
    
    public PropertiesTracker<T> createTracker(final T entity) {
        final PropertiesTracker<T> tracker = new PropertiesTracker<T>(entity, this);
        this.trackers.add(tracker);
        return tracker;
    }
}
