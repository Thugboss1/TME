// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class InvalidJsonException extends JsonPathException
{
    private final String json;
    
    public InvalidJsonException() {
        this.json = null;
    }
    
    public InvalidJsonException(final String message) {
        super(message);
        this.json = null;
    }
    
    public InvalidJsonException(final String message, final Throwable cause) {
        super(message, cause);
        this.json = null;
    }
    
    public InvalidJsonException(final Throwable cause) {
        super(cause);
        this.json = null;
    }
    
    public InvalidJsonException(final Throwable cause, final String json) {
        super(cause);
        this.json = json;
    }
    
    public String getJson() {
        return this.json;
    }
}
