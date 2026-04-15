// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.struct;

import org.spongepowered.asm.mixin.transformer.ClassInfo;
import org.spongepowered.asm.util.asm.MethodNodeEx;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.mixin.refmap.IMixinContext;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.transformer.MixinTargetContext;
import org.objectweb.asm.tree.ClassNode;

public class SpecialMethodInfo extends AnnotatedMethodInfo
{
    protected final String annotationType;
    protected final ClassNode classNode;
    protected final String methodName;
    protected final MixinTargetContext mixin;
    
    public SpecialMethodInfo(final MixinTargetContext mixin, final MethodNode method, final AnnotationNode annotation) {
        super(mixin, method, annotation);
        this.mixin = mixin;
        this.annotationType = ((this.annotation != null) ? ("@" + Bytecode.getSimpleName(this.annotation)) : "Undecorated injector");
        this.classNode = mixin.getTargetClassNode();
        this.methodName = MethodNodeEx.getName(method);
    }
    
    public final ClassNode getClassNode() {
        return this.classNode;
    }
    
    public final ClassInfo getClassInfo() {
        return this.mixin.getClassInfo();
    }
    
    public String getMethodName() {
        return this.methodName;
    }
}
