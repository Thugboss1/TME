// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

public class SlimeknightException extends RuntimeException
{
    public SlimeknightException() {
    }
    
    public SlimeknightException(final String message) {
        super(message);
    }
    
    public SlimeknightException(final String message, final Object... params) {
        super(String.format(message, params));
    }
    
    public SlimeknightException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public SlimeknightException(final Throwable cause) {
        super(cause);
    }
    
    public SlimeknightException(final String message, final Throwable cause, final boolean enableSuppression, final boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
