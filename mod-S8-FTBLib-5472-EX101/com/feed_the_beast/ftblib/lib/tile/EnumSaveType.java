// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.tile;

public enum EnumSaveType
{
    SAVE(true, true, false), 
    NET_FULL(false, true, false), 
    NET_UPDATE(false, false, false), 
    ITEM(true, true, true);
    
    public final boolean save;
    public final boolean full;
    public final boolean item;
    
    private EnumSaveType(final boolean s, final boolean f, final boolean i) {
        this.save = s;
        this.full = f;
        this.item = i;
    }
}
