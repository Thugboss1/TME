// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

public class TransformerException extends RuntimeException
{
    static final long serialVersionUID = 8662483059149649920L;
    
    public TransformerException() {
    }
    
    public TransformerException(final String message) {
        super(message);
    }
    
    public TransformerException(final Throwable cause) {
        super(cause);
    }
    
    public TransformerException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public TransformerException(final String message, final Throwable cause, final boolean enableSuppression, final boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
