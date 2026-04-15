// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

public class WTFException extends RuntimeException
{
    public WTFException() {
    }
    
    public WTFException(final String message) {
        super(message);
    }
    
    public WTFException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public WTFException(final Throwable cause) {
        super(cause);
    }
    
    public WTFException(final String message, final Throwable cause, final boolean enableSuppression, final boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
