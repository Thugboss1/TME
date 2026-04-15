// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript;

import stanhebben.zenscript.util.ZenPosition;
import java.util.ArrayList;
import crafttweaker.socket.SingleError;
import java.util.List;

public class CrtStoringErrorLogger extends CrTErrorLogger
{
    private List<SingleError> errors;
    
    public CrtStoringErrorLogger() {
        this.errors = new ArrayList<SingleError>();
    }
    
    public void clear() {
        this.errors.clear();
    }
    
    public List<SingleError> getErrors() {
        return this.errors;
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        super.error(position, message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.ERROR));
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        super.warning(position, message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.WARN));
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        super.info(position, message);
        this.errors.add(new SingleError(position.getFileName(), position.getLine(), position.getLineOffset(), message, SingleError.Level.INFO));
    }
}
