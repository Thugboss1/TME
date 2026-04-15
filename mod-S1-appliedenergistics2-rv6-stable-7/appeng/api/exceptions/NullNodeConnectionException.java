// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.exceptions;

public class NullNodeConnectionException extends FailedConnectionException
{
    private static final long serialVersionUID = -2143719383495321764L;
    private static final String DEFAULT_MESSAGE = "Connection forged between null entities.";
    
    public NullNodeConnectionException() {
        super("Connection forged between null entities.");
    }
    
    public NullNodeConnectionException(final String message) {
        super(message);
    }
}
