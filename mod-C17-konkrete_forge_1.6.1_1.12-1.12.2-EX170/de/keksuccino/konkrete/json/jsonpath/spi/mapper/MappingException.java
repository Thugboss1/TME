// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.mapper;

import de.keksuccino.konkrete.json.jsonpath.JsonPathException;

public class MappingException extends JsonPathException
{
    public MappingException(final Throwable cause) {
        super(cause);
    }
    
    public MappingException(final String message) {
        super(message);
    }
}
