// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public interface WriteContext
{
    Configuration configuration();
    
     <T> T json();
    
    String jsonString();
    
    DocumentContext set(final String p0, final Object p1, final Predicate... p2);
    
    DocumentContext set(final JsonPath p0, final Object p1);
    
    DocumentContext map(final String p0, final MapFunction p1, final Predicate... p2);
    
    DocumentContext map(final JsonPath p0, final MapFunction p1);
    
    DocumentContext delete(final String p0, final Predicate... p1);
    
    DocumentContext delete(final JsonPath p0);
    
    DocumentContext add(final String p0, final Object p1, final Predicate... p2);
    
    DocumentContext add(final JsonPath p0, final Object p1);
    
    DocumentContext put(final String p0, final String p1, final Object p2, final Predicate... p3);
    
    DocumentContext put(final JsonPath p0, final String p1, final Object p2);
    
    DocumentContext renameKey(final String p0, final String p1, final String p2, final Predicate... p3);
    
    DocumentContext renameKey(final JsonPath p0, final String p1, final String p2);
}
