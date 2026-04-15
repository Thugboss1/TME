// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class PathNotFoundException extends InvalidPathException
{
    public PathNotFoundException() {
    }
    
    public PathNotFoundException(final String message) {
        super(message);
    }
    
    public PathNotFoundException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public PathNotFoundException(final Throwable cause) {
        super(cause);
    }
    
    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
