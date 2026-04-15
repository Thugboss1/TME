// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block.filter;

import net.minecraft.entity.Entity;

public abstract class AbstractFilter<T extends Entity> implements IFilter<T>
{
    private final int sizeX;
    private final int sizeY;
    private final int locX;
    private final int locY;
    private GhostSlot[] filter;
    
    protected AbstractFilter(final int locX, final int locY, final int sizeX, final int sizeY) {
        this.locX = locX;
        this.locY = locY;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.filter = new GhostSlot[sizeX * sizeY];
        int pos = 0;
        for (int y = 0; y < sizeY; ++y) {
            for (int x = 0; x < sizeX; ++x) {
                this.filter[pos] = new GhostSlot(pos, locX + x * 18, locY + y * 18);
                ++pos;
            }
        }
    }
    
    @Override
    public GhostSlot[] getFilter() {
        return this.filter;
    }
    
    public int getSizeX() {
        return this.sizeX;
    }
    
    public int getSizeY() {
        return this.sizeY;
    }
    
    public int getLocX() {
        return this.locX;
    }
    
    public int getLocY() {
        return this.locY;
    }
}
