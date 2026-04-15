// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import java.io.IOException;

public class ConfigParseException extends IOException
{
    public ConfigParseException(final String message) {
        super(message);
    }
    
    public ConfigParseException(final String format, final Object... data) {
        this(String.format(format, data));
    }
    
    public ConfigParseException(final Throwable cause, final String message) {
        super(message, cause);
    }
    
    public ConfigParseException(final Throwable cause) {
        super(cause);
    }
}
