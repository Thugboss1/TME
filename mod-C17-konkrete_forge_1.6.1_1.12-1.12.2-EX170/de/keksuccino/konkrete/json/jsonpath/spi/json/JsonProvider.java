// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.json;

import java.util.Collection;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import de.keksuccino.konkrete.json.jsonpath.InvalidJsonException;

public interface JsonProvider
{
    public static final Object UNDEFINED = new Object();
    
    Object parse(final String p0) throws InvalidJsonException;
    
    default Object parse(final byte[] json) throws InvalidJsonException {
        return this.parse(new String(json, StandardCharsets.UTF_8));
    }
    
    Object parse(final InputStream p0, final String p1) throws InvalidJsonException;
    
    String toJson(final Object p0);
    
    Object createArray();
    
    Object createMap();
    
    boolean isArray(final Object p0);
    
    int length(final Object p0);
    
    Iterable<?> toIterable(final Object p0);
    
    Collection<String> getPropertyKeys(final Object p0);
    
    Object getArrayIndex(final Object p0, final int p1);
    
    @Deprecated
    Object getArrayIndex(final Object p0, final int p1, final boolean p2);
    
    void setArrayIndex(final Object p0, final int p1, final Object p2);
    
    Object getMapValue(final Object p0, final String p1);
    
    void setProperty(final Object p0, final Object p1, final Object p2);
    
    void removeProperty(final Object p0, final Object p1);
    
    boolean isMap(final Object p0);
    
    Object unwrap(final Object p0);
}
