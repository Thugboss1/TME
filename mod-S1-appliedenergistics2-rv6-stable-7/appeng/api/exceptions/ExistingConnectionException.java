// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.exceptions;

public class ExistingConnectionException extends FailedConnectionException
{
    private static final long serialVersionUID = 2975450379720353182L;
    private static final String DEFAULT_MESSAGE = "Connection between both nodes already exists.";
    
    public ExistingConnectionException() {
        super("Connection between both nodes already exists.");
    }
    
    public ExistingConnectionException(final String message) {
        super(message);
    }
}
