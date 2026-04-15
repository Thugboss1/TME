// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.cache;

import de.keksuccino.konkrete.json.jsonpath.JsonPath;

public interface Cache
{
    JsonPath get(final String p0);
    
    void put(final String p0, final JsonPath p1);
}
