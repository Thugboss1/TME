// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

public class CustomNPCsException extends RuntimeException
{
    public CustomNPCsException(final String message, final Object... obs) {
        super(String.format(message, obs));
    }
    
    public CustomNPCsException(final Exception ex, final String message, final Object... obs) {
        super(String.format(message, obs), ex);
    }
}
