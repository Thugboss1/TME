// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class InvalidCriteriaException extends JsonPathException
{
    public InvalidCriteriaException() {
    }
    
    public InvalidCriteriaException(final String message) {
        super(message);
    }
    
    public InvalidCriteriaException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public InvalidCriteriaException(final Throwable cause) {
        super(cause);
    }
}
