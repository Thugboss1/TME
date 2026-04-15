// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.exceptions;

public class SecurityConnectionException extends FailedConnectionException
{
    private static final long serialVersionUID = 5048714900434215426L;
    private static final String DEFAULT_MESSAGE = "Connection failed due to different security realms.";
    
    public SecurityConnectionException() {
        super("Connection failed due to different security realms.");
    }
    
    public SecurityConnectionException(final String message) {
        super(message);
    }
}
