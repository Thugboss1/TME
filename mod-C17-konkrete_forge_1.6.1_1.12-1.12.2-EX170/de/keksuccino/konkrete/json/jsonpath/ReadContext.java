// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public interface ReadContext
{
    Configuration configuration();
    
     <T> T json();
    
    String jsonString();
    
     <T> T read(final String p0, final Predicate... p1);
    
     <T> T read(final String p0, final Class<T> p1, final Predicate... p2);
    
     <T> T read(final JsonPath p0);
    
     <T> T read(final JsonPath p0, final Class<T> p1);
    
     <T> T read(final JsonPath p0, final TypeRef<T> p1);
    
     <T> T read(final String p0, final TypeRef<T> p1);
    
    ReadContext limit(final int p0);
    
    ReadContext withListeners(final EvaluationListener... p0);
}
