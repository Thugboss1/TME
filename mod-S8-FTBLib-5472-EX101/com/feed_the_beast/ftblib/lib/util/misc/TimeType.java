// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

public enum TimeType
{
    TICKS, 
    MILLIS;
    
    public static final NameMap<TimeType> NAME_MAP;
    
    static {
        NAME_MAP = NameMap.create(TimeType.TICKS, values());
    }
}
