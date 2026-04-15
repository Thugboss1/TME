// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.entity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;

public class PropertiesTracker<T extends Entity>
{
    private int trackingTimer;
    private int trackingUpdateTimer;
    private boolean trackerReady;
    private boolean trackerDataChanged;
    private SensitiveTagCompound trackingTag;
    private T entity;
    private EntityProperties<T> properties;
    
    public PropertiesTracker(final T entity, final EntityProperties<T> properties) {
        this.trackingTimer = 0;
        this.trackingUpdateTimer = 0;
        this.trackerReady = false;
        this.trackerDataChanged = false;
        this.trackingTag = new SensitiveTagCompound();
        this.entity = entity;
        this.properties = properties;
    }
    
    public void updateTracker() {
        final int trackingFrequency = this.properties.getTrackingTime();
        if (trackingFrequency >= 0 && !this.trackerReady) {
            ++this.trackingTimer;
            if (this.trackingTimer >= trackingFrequency) {
                this.trackerReady = true;
            }
        }
        final int trackingUpdateFrequency = this.properties.getTrackingUpdateTime();
        if (this.trackingUpdateTimer < trackingUpdateFrequency) {
            ++this.trackingUpdateTimer;
        }
        if (this.trackingUpdateTimer >= trackingUpdateFrequency && !this.trackerDataChanged) {
            this.trackingUpdateTimer = 0;
            if (!this.trackingTag.hasChanged()) {
                this.properties.saveTrackingSensitiveData(this.trackingTag);
            }
            if (this.trackingTag.hasChanged()) {
                this.trackerDataChanged = true;
            }
        }
    }
    
    public void setReady() {
        this.trackerReady = true;
        this.trackerDataChanged = true;
    }
    
    public boolean isTrackerReady() {
        return this.properties.getTrackingTime() >= 0 && this.trackerReady && this.trackerDataChanged;
    }
    
    public void onSync() {
        this.properties.onSync();
    }
    
    public EntityProperties<T> getProperties() {
        return this.properties;
    }
    
    public T getEntity() {
        return this.entity;
    }
    
    public void removeTracker() {
        this.properties.getTrackers().remove(this);
    }
    
    public SensitiveTagCompound getTrackingTag() {
        return this.trackingTag;
    }
    
    public void reset() {
        this.trackingTimer = 0;
        this.trackerReady = false;
        this.trackerDataChanged = false;
        this.trackingTag.reset();
    }
}
