// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

public class TileDataOptions<D>
{
    public boolean saveToNBT;
    public boolean saveToItem;
    public boolean syncViaTile;
    public boolean syncViaContainer;
    public boolean triggerUpdate;
    public D managedData;
    
    public TileDataOptions(final D managedData) {
        this.saveToNBT = false;
        this.saveToItem = false;
        this.syncViaTile = false;
        this.syncViaContainer = false;
        this.triggerUpdate = false;
        this.managedData = managedData;
    }
    
    public TileDataOptions<D> saveToTile() {
        this.saveToNBT = true;
        return this;
    }
    
    public TileDataOptions<D> saveToItem() {
        this.saveToItem = true;
        return this;
    }
    
    public TileDataOptions<D> syncViaTile() {
        this.syncViaTile = true;
        return this;
    }
    
    public TileDataOptions<D> syncViaContainer() {
        this.syncViaContainer = true;
        return this;
    }
    
    public TileDataOptions<D> trigerUpdate() {
        this.triggerUpdate = true;
        return this;
    }
    
    public D finish() {
        return this.managedData;
    }
}
