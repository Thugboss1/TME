// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class ToolType
{
    private static final Pattern VALID_NAME;
    private static final Map<String, ToolType> VALUES;
    public static final ToolType AXE;
    public static final ToolType HOE;
    public static final ToolType PICKAXE;
    public static final ToolType SHOVEL;
    private final String name;
    
    public static ToolType get(final String name) {
        return ToolType.VALUES.computeIfAbsent(name, k -> {
            if (ToolType.VALID_NAME.matcher(name).find()) {
                new IllegalArgumentException("ToolType.get() called with invalid name: " + name);
                throw;
            }
            else {
                return new ToolType(name);
            }
        });
    }
    
    private ToolType(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    static {
        VALID_NAME = Pattern.compile("[^a-z_]");
        VALUES = new ConcurrentHashMap<String, ToolType>();
        AXE = get("axe");
        HOE = get("hoe");
        PICKAXE = get("pickaxe");
        SHOVEL = get("shovel");
    }
}
