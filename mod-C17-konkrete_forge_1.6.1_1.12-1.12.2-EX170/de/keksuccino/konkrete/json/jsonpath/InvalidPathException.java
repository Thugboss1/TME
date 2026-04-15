// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class InvalidPathException extends JsonPathException
{
    public InvalidPathException() {
    }
    
    public InvalidPathException(final String message) {
        super(message);
    }
    
    public InvalidPathException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public InvalidPathException(final Throwable cause) {
        super(cause);
    }
}
