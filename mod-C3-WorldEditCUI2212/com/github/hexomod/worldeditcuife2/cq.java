// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.HashMap;
import java.util.Map;

public enum cq
{
    SELECTION("s", 1), 
    POINT("p", 5, 6), 
    POINT2D("p2", 4, 5), 
    ELLIPSOID("e", 4), 
    CYLINDER("cyl", 5), 
    MINMAX("mm", 2), 
    UPDATE("u", 1), 
    POLYGON("poly", 3, Integer.MAX_VALUE);
    
    private final String command;
    private final int minParams;
    private final int maxParams;
    private static final Map<String, cq> BY_COMMAND;
    
    private cq(final String command, final int minParams, final int maxParams) {
        this.command = command;
        this.minParams = minParams;
        this.maxParams = maxParams;
    }
    
    private cq(final String command, final int paramCount) {
        this.command = command;
        this.minParams = paramCount;
        this.maxParams = paramCount;
    }
    
    public String a() {
        return this.command;
    }
    
    public int b() {
        return this.maxParams;
    }
    
    public int c() {
        return this.minParams;
    }
    
    public static cq a(final String command) {
        if (cq.BY_COMMAND.containsKey(command)) {
            return cq.BY_COMMAND.get(command);
        }
        for (final cq cmd : values()) {
            if (cmd.a().equals(command)) {
                cq.BY_COMMAND.put(command, cmd);
                return a(command);
            }
        }
        cq.BY_COMMAND.put(command, null);
        return a(command);
    }
    
    static {
        BY_COMMAND = new HashMap<String, cq>();
    }
}
