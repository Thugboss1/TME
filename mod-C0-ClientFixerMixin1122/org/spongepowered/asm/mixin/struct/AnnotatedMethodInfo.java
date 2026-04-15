// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.struct;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.injection.IInjectionPointContext;

public class AnnotatedMethodInfo implements IInjectionPointContext
{
    protected static final Logger logger;
    private final IMixinContext context;
    protected final MethodNode method;
    protected final AnnotationNode annotation;
    
    public AnnotatedMethodInfo(final IMixinContext mixin, final MethodNode method, final AnnotationNode annotation) {
        this.context = mixin;
        this.method = method;
        this.annotation = annotation;
    }
    
    @Override
    public final IMixinContext getContext() {
        return this.context;
    }
    
    @Override
    public final MethodNode getMethod() {
        return this.method;
    }
    
    @Override
    public final AnnotationNode getAnnotation() {
        return this.annotation;
    }
    
    @Override
    public void addMessage(final String format, final Object... args) {
        if (this.context.getOption(MixinEnvironment.Option.DEBUG_VERBOSE)) {
            AnnotatedMethodInfo.logger.warn(String.format(format, args));
        }
    }
    
    static {
        logger = LogManager.getLogger("mixin");
    }
}
