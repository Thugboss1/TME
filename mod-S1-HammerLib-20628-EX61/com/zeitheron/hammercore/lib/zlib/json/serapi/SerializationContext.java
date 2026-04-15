// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.json.serapi;

import java.util.HashMap;
import java.util.Map;

public class SerializationContext
{
    public Map<String, Object> objects;
    
    public SerializationContext() {
        this.objects = new HashMap<String, Object>();
    }
    
    public void set(final String s, final Object o) {
        this.objects.put(s, o);
    }
}
