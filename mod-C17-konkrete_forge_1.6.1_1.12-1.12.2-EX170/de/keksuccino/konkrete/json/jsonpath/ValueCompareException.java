// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

public class ValueCompareException extends JsonPathException
{
    public ValueCompareException() {
    }
    
    public ValueCompareException(final Object left, final Object right) {
        super(String.format("Can not compare a %1s with a %2s", left.getClass().getName(), right.getClass().getName()));
    }
    
    public ValueCompareException(final String message) {
        super(message);
    }
    
    public ValueCompareException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
