// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure;

import java.util.HashMap;

public enum StructureHandler
{
    INSTANCE;
    
    private HashMap<String, StructureGenerator> map;
    
    private StructureHandler() {
        this.map = new HashMap<String, StructureGenerator>();
    }
    
    public void registerStructure(final String name, final StructureGenerator generator) {
        this.map.put(name, generator);
    }
    
    public StructureBuilder createStructure(final String name) {
        final StructureBuilder builder = new StructureBuilder();
        this.registerStructure(name, builder);
        return builder;
    }
    
    public StructureGenerator getStructure(final String name) {
        return this.map.get(name);
    }
}
