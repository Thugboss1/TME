// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

import de.keksuccino.konkrete.json.jsonpath.spi.mapper.MappingException;

public interface Predicate
{
    boolean apply(final PredicateContext p0);
    
    public interface PredicateContext
    {
        Object item();
        
         <T> T item(final Class<T> p0) throws MappingException;
        
        Object root();
        
        Configuration configuration();
    }
}
