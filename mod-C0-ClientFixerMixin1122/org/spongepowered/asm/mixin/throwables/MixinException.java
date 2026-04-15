// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.throwables;

import org.spongepowered.asm.mixin.transformer.ActivityStack;

public class MixinException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    private String activityDescriptor;
    
    public MixinException(final String message) {
        super(message);
    }
    
    public MixinException(final String message, final ActivityStack context) {
        super(message);
        this.activityDescriptor = ((context != null) ? context.toString() : null);
    }
    
    public MixinException(final Throwable cause) {
        super(cause);
    }
    
    public MixinException(final Throwable cause, final ActivityStack context) {
        super(cause);
        this.activityDescriptor = ((context != null) ? context.toString() : null);
    }
    
    public MixinException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public MixinException(final String message, final Throwable cause, final ActivityStack context) {
        super(message, cause);
        this.activityDescriptor = ((context != null) ? context.toString() : null);
    }
    
    public void prepend(final ActivityStack upstreamContext) {
        final String strContext = upstreamContext.toString();
        this.activityDescriptor = ((this.activityDescriptor != null) ? (strContext + " -> " + this.activityDescriptor) : (" -> " + strContext));
    }
    
    @Override
    public String getMessage() {
        final String message = super.getMessage();
        return (this.activityDescriptor != null) ? (message + " [" + this.activityDescriptor + "]") : message;
    }
}
