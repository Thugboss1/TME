// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.transformer.throwables;

import org.spongepowered.asm.mixin.transformer.ActivityStack;
import org.spongepowered.asm.mixin.throwables.MixinException;

public class MixinPreProcessorException extends MixinException
{
    private static final long serialVersionUID = 1L;
    
    public MixinPreProcessorException(final String message, final ActivityStack context) {
        super(message, context);
    }
    
    public MixinPreProcessorException(final String message, final Throwable cause, final ActivityStack context) {
        super(message, cause, context);
    }
}
