// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class JsonPathException extends RuntimeException
{
    public JsonPathException() {
    }
    
    public JsonPathException(final String message) {
        super(message);
    }
    
    public JsonPathException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public JsonPathException(final Throwable cause) {
        super(cause);
    }
}
