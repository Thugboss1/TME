// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

public class ObjectMappingException extends Exception
{
    public ObjectMappingException() {
    }
    
    public ObjectMappingException(final String message) {
        super(message);
    }
    
    public ObjectMappingException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public ObjectMappingException(final Throwable cause) {
        super(cause);
    }
    
    protected ObjectMappingException(final String message, final Throwable cause, final boolean enableSuppression, final boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
