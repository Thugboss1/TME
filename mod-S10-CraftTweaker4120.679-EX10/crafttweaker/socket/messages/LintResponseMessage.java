// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket.messages;

import crafttweaker.socket.SingleError;
import java.util.List;

public class LintResponseMessage extends SocketMessage<LintResponseMessage>
{
    public static final String MESSAGE_TYPE = "LintResponse";
    public List<SingleError> errors;
    public boolean loadSuccessful;
    
    public LintResponseMessage(final List<SingleError> errors, final boolean loadSuccessful) {
        super("LintResponse");
        this.errors = errors;
        this.loadSuccessful = loadSuccessful;
    }
    
    @Override
    public String toString() {
        return "LintResponseMessage{errors=" + this.errors + '}';
    }
}
