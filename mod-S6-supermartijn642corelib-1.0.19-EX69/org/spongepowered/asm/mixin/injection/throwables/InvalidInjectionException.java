// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.injection.throwables;

import org.spongepowered.asm.mixin.transformer.ActivityStack;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.spongepowered.asm.mixin.injection.struct.InjectionInfo;
import org.spongepowered.asm.mixin.transformer.throwables.InvalidMixinException;

public class InvalidInjectionException extends InvalidMixinException
{
    private static final long serialVersionUID = 2L;
    private final InjectionInfo info;
    
    public InvalidInjectionException(final IMixinContext context, final String message) {
        super(context, message);
        this.info = null;
    }
    
    public InvalidInjectionException(final IMixinContext context, final String message, final ActivityStack activityContext) {
        super(context, message, activityContext);
        this.info = null;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final String message) {
        super(info.getMixin(), message);
        this.info = info;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final String message, final ActivityStack activityContext) {
        super(info.getMixin(), message, activityContext);
        this.info = info;
    }
    
    public InvalidInjectionException(final IMixinContext context, final Throwable cause) {
        super(context, cause);
        this.info = null;
    }
    
    public InvalidInjectionException(final IMixinContext context, final Throwable cause, final ActivityStack activityContext) {
        super(context, cause, activityContext);
        this.info = null;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final Throwable cause) {
        super(info.getMixin(), cause);
        this.info = info;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final Throwable cause, final ActivityStack activityContext) {
        super(info.getMixin(), cause, activityContext);
        this.info = info;
    }
    
    public InvalidInjectionException(final IMixinContext context, final String message, final Throwable cause) {
        super(context, message, cause);
        this.info = null;
    }
    
    public InvalidInjectionException(final IMixinContext context, final String message, final Throwable cause, final ActivityStack activityContext) {
        super(context, message, cause, activityContext);
        this.info = null;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final String message, final Throwable cause) {
        super(info.getMixin(), message, cause);
        this.info = info;
    }
    
    public InvalidInjectionException(final InjectionInfo info, final String message, final Throwable cause, final ActivityStack activityContext) {
        super(info.getMixin(), message, cause, activityContext);
        this.info = info;
    }
    
    public InjectionInfo getInjectionInfo() {
        return this.info;
    }
}
