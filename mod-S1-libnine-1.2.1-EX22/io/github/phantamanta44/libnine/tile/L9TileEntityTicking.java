// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.tile;

import net.minecraft.util.ITickable;

public abstract class L9TileEntityTicking extends L9TileEntity implements ITickable
{
    private boolean shouldDispatchUpdate;
    private boolean initialized;
    
    public L9TileEntityTicking() {
        this.shouldDispatchUpdate = false;
        this.initialized = false;
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
    
    public void setInitialized() {
        this.initialized = true;
    }
    
    @Override
    protected void setDirty() {
        this.shouldDispatchUpdate = true;
    }
    
    public void func_73660_a() {
        if (this.shouldDispatchUpdate) {
            this.func_70296_d();
            this.dispatchTileUpdate();
            this.shouldDispatchUpdate = false;
        }
        if (this.isInitialized()) {
            this.tick();
        }
    }
    
    protected abstract void tick();
}
