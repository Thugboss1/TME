// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.mapper;

import de.keksuccino.konkrete.json.jsonpath.TypeRef;
import de.keksuccino.konkrete.json.jsonpath.Configuration;

public interface MappingProvider
{
     <T> T map(final Object p0, final Class<T> p1, final Configuration p2);
    
     <T> T map(final Object p0, final TypeRef<T> p1, final Configuration p2);
}
