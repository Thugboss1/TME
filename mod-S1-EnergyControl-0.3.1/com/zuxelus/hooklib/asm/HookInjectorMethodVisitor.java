// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import org.objectweb.asm.Label;
import com.zuxelus.hooklib.minecraft.MinecraftClassTransformer;
import com.zuxelus.hooklib.minecraft.HookLibPlugin;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.AdviceAdapter;

public abstract class HookInjectorMethodVisitor extends AdviceAdapter
{
    protected final AsmHook hook;
    protected final HookInjectorClassVisitor cv;
    public final String methodName;
    public final Type methodType;
    public final boolean isStatic;
    
    protected HookInjectorMethodVisitor(final MethodVisitor mv, final int access, final String name, final String desc, final AsmHook hook, final HookInjectorClassVisitor cv) {
        super(327680, mv, access, name, desc);
        this.hook = hook;
        this.cv = cv;
        this.isStatic = ((access & 0x8) != 0x0);
        this.methodName = name;
        this.methodType = Type.getMethodType(desc);
    }
    
    protected final void visitHook() {
        if (!this.cv.visitingHook) {
            this.cv.visitingHook = true;
            this.hook.inject(this);
            this.cv.visitingHook = false;
        }
    }
    
    MethodVisitor getBasicVisitor() {
        return this.mv;
    }
    
    public static class ByAnchor extends HookInjectorMethodVisitor
    {
        private Integer ordinal;
        
        public ByAnchor(final MethodVisitor mv, final int access, final String name, final String desc, final AsmHook hook, final HookInjectorClassVisitor cv) {
            super(mv, access, name, desc, hook, cv);
            this.ordinal = hook.getAnchorOrdinal();
        }
        
        public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean itf) {
            final String targetName = HookLibPlugin.getObfuscated() ? MinecraftClassTransformer.instance.getMethodNames().getOrDefault(MinecraftClassTransformer.getMethodId(name), name) : name;
            if (this.hook.getAnchorPoint() == InjectionPoint.METHOD_CALL && this.hook.getAnchorTarget().equals(targetName)) {
                switch (this.hook.getShift()) {
                    case BEFORE: {
                        this.visitOrderedHook();
                        super.visitMethodInsn(opcode, owner, name, desc, itf);
                        break;
                    }
                    case AFTER: {
                        super.visitMethodInsn(opcode, owner, name, desc, itf);
                        this.visitOrderedHook();
                        break;
                    }
                    case INSTEAD: {
                        if (this.visitOrderedHook()) {
                            for (int i = 0; i < Type.getArgumentTypes(desc).length + 1; ++i) {
                                this.visitInsn(87);
                            }
                            break;
                        }
                        super.visitMethodInsn(opcode, owner, name, desc, itf);
                        break;
                    }
                }
            }
            else {
                super.visitMethodInsn(opcode, owner, name, desc, itf);
            }
        }
        
        protected void onMethodEnter() {
            if (this.hook.getAnchorPoint() == InjectionPoint.HEAD) {
                this.visitHook();
            }
        }
        
        protected void onMethodExit(final int opcode) {
            if (this.hook.getAnchorPoint() == InjectionPoint.RETURN && opcode != 191) {
                this.visitOrderedHook();
            }
        }
        
        private boolean visitOrderedHook() {
            if (this.ordinal == 0) {
                this.visitHook();
                this.ordinal = -2;
                return true;
            }
            if (this.ordinal == -1) {
                this.visitHook();
                return true;
            }
            if (this.ordinal > 0) {
                --this.ordinal;
            }
            return false;
        }
    }
    
    public static class MethodEnter extends HookInjectorMethodVisitor
    {
        public MethodEnter(final MethodVisitor mv, final int access, final String name, final String desc, final AsmHook hook, final HookInjectorClassVisitor cv) {
            super(mv, access, name, desc, hook, cv);
        }
        
        protected void onMethodEnter() {
            this.visitHook();
        }
    }
    
    public static class MethodExit extends HookInjectorMethodVisitor
    {
        public MethodExit(final MethodVisitor mv, final int access, final String name, final String desc, final AsmHook hook, final HookInjectorClassVisitor cv) {
            super(mv, access, name, desc, hook, cv);
        }
        
        protected void onMethodExit(final int opcode) {
            if (opcode != 191) {
                this.visitHook();
            }
        }
    }
    
    public static class LineNumber extends HookInjectorMethodVisitor
    {
        private int lineNumber;
        
        public LineNumber(final MethodVisitor mv, final int access, final String name, final String desc, final AsmHook hook, final HookInjectorClassVisitor cv, final int lineNumber) {
            super(mv, access, name, desc, hook, cv);
            this.lineNumber = lineNumber;
        }
        
        public void visitLineNumber(final int line, final Label start) {
            super.visitLineNumber(line, start);
            if (this.lineNumber == line) {
                this.visitHook();
            }
        }
    }
}
