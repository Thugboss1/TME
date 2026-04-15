// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

public class InvalidExpressionException extends Exception
{
    private static final long serialVersionUID = 1288939405116211505L;
    
    public InvalidExpressionException(final String message) {
        super(message);
    }
    
    public InvalidExpressionException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public InvalidExpressionException(final Throwable cause) {
        super(cause);
    }
}
