// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.cache;

import de.keksuccino.konkrete.json.jsonpath.JsonPath;

public class NOOPCache implements Cache
{
    @Override
    public JsonPath get(final String key) {
        return null;
    }
    
    @Override
    public void put(final String key, final JsonPath value) {
    }
}
