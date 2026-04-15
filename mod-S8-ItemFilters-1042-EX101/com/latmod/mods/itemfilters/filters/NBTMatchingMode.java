// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import java.util.HashMap;
import java.util.Map;

public enum NBTMatchingMode
{
    MATCH("match"), 
    IGNORE("ignore"), 
    CONTAIN("contain");
    
    public static final NBTMatchingMode[] VALUES;
    public static final Map<String, NBTMatchingMode> MAP;
    public final String id;
    
    public static NBTMatchingMode byName(final String n) {
        final NBTMatchingMode m = NBTMatchingMode.MAP.get(n);
        return (m == null) ? NBTMatchingMode.MATCH : m;
    }
    
    private NBTMatchingMode(final String i) {
        this.id = i;
    }
    
    static {
        VALUES = values();
        MAP = new HashMap<String, NBTMatchingMode>();
        for (final NBTMatchingMode mode : NBTMatchingMode.VALUES) {
            NBTMatchingMode.MAP.put(mode.id, mode);
        }
    }
}
