// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.HashMap;
import java.util.Map;

public enum cz
{
    CUBOID("cuboid"), 
    POLYGON("polygon2d"), 
    ELLIPSOID("ellipsoid"), 
    CYLINDER("cylinder"), 
    POLYHEDRON("polyhedron");
    
    private final String selection;
    private static final Map<String, cz> BY_SELECTION;
    
    private cz(final String selection) {
        this.selection = selection;
    }
    
    public String a() {
        return this.selection;
    }
    
    public static cz a(final String selection) {
        if (cz.BY_SELECTION.containsKey(selection)) {
            return cz.BY_SELECTION.get(selection);
        }
        for (final cz sel : values()) {
            if (sel.a().equals(selection)) {
                cz.BY_SELECTION.put(selection, sel);
                return a(selection);
            }
        }
        cz.BY_SELECTION.put(selection, null);
        return a(selection);
    }
    
    static {
        BY_SELECTION = new HashMap<String, cz>();
    }
}
