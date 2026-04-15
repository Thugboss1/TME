// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import java.util.Iterator;
import org.objectweb.asm.MethodVisitor;
import java.util.ArrayList;
import org.objectweb.asm.ClassWriter;
import java.util.List;
import org.objectweb.asm.ClassVisitor;

public class HookInjectorClassVisitor extends ClassVisitor
{
    List<AsmHook> hooks;
    List<AsmHook> injectedHooks;
    boolean visitingHook;
    HookClassTransformer transformer;
    String superName;
    
    public HookInjectorClassVisitor(final HookClassTransformer transformer, final ClassWriter cv, final List<AsmHook> hooks) {
        super(327680, (ClassVisitor)cv);
        this.injectedHooks = new ArrayList<AsmHook>(1);
        this.hooks = hooks;
        this.transformer = transformer;
    }
    
    public void visit(final int version, final int access, final String name, final String signature, final String superName, final String[] interfaces) {
        super.visit(version, access, name, signature, this.superName = superName, interfaces);
    }
    
    public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
        for (final AsmHook hook : this.hooks) {
            if (this.isTargetMethod(hook, name, desc) && !this.injectedHooks.contains(hook)) {
                mv = (MethodVisitor)hook.getInjectorFactory().createHookInjector(mv, access, name, desc, hook, this);
                this.injectedHooks.add(hook);
            }
        }
        return mv;
    }
    
    public void visitEnd() {
        for (final AsmHook hook : this.hooks) {
            if (hook.getCreateMethod() && !this.injectedHooks.contains(hook)) {
                hook.createMethod(this);
            }
        }
        super.visitEnd();
    }
    
    protected boolean isTargetMethod(final AsmHook hook, final String name, final String desc) {
        return hook.isTargetMethod(name, desc);
    }
}
