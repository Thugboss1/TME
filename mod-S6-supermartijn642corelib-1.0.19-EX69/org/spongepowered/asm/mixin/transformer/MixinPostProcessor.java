// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.mixin.transformer;

import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.Type;
import org.spongepowered.asm.mixin.transformer.throwables.MixinTransformerError;
import org.objectweb.asm.tree.AnnotationNode;
import org.spongepowered.asm.util.Annotations;
import org.spongepowered.asm.mixin.transformer.meta.MixinProxy;
import org.spongepowered.asm.mixin.gen.Invoker;
import java.lang.annotation.Annotation;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.util.Bytecode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;
import java.util.Iterator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class MixinPostProcessor implements MixinConfig.IListener
{
    private final String sessionId;
    private final Set<String> syntheticInnerClasses;
    private final Map<String, MixinInfo> accessorMixins;
    private final Set<String> loadable;
    
    MixinPostProcessor(final String sessionId) {
        this.syntheticInnerClasses = new HashSet<String>();
        this.accessorMixins = new HashMap<String, MixinInfo>();
        this.loadable = new HashSet<String>();
        this.sessionId = sessionId;
    }
    
    @Override
    public void onInit(final MixinInfo mixin) {
        for (final String innerClass : mixin.getSyntheticInnerClasses()) {
            this.registerSyntheticInner(innerClass.replace('/', '.'));
        }
    }
    
    @Override
    public void onPrepare(final MixinInfo mixin) {
        final String className = mixin.getClassName();
        if (mixin.isLoadable()) {
            this.registerLoadable(className);
        }
        if (mixin.isAccessor()) {
            this.registerAccessor(mixin);
        }
    }
    
    void registerSyntheticInner(final String className) {
        this.syntheticInnerClasses.add(className);
    }
    
    void registerLoadable(final String className) {
        this.loadable.add(className);
    }
    
    void registerAccessor(final MixinInfo mixin) {
        this.registerLoadable(mixin.getClassName());
        this.accessorMixins.put(mixin.getClassName(), mixin);
    }
    
    boolean canProcess(final String className) {
        return this.syntheticInnerClasses.contains(className) || this.loadable.contains(className);
    }
    
    public boolean processClass(final String name, final ClassNode classNode) {
        if (this.syntheticInnerClasses.contains(name)) {
            this.processSyntheticInner(classNode);
            return true;
        }
        if (this.accessorMixins.containsKey(name)) {
            final MixinInfo mixin = this.accessorMixins.get(name);
            return this.processAccessor(classNode, mixin);
        }
        return false;
    }
    
    private void processSyntheticInner(final ClassNode classNode) {
        classNode.access |= 0x1;
        for (final FieldNode field : classNode.fields) {
            if ((field.access & 0x6) == 0x0) {
                final FieldNode fieldNode = field;
                fieldNode.access |= 0x1;
            }
        }
        for (final MethodNode method : classNode.methods) {
            if ((method.access & 0x6) == 0x0) {
                final MethodNode methodNode = method;
                methodNode.access |= 0x1;
            }
        }
    }
    
    private boolean processAccessor(final ClassNode classNode, final MixinInfo mixin) {
        if (!MixinEnvironment.getCompatibilityLevel().supports(1)) {
            return false;
        }
        boolean transformed = false;
        final MixinInfo.MixinClassNode mixinClassNode = mixin.getClassNode(0);
        final ClassInfo targetClass = mixin.getTargets().get(0);
        if (!Bytecode.hasFlag(mixinClassNode, 1)) {
            Bytecode.setVisibility(mixinClassNode, Bytecode.Visibility.PUBLIC);
            transformed = true;
        }
        for (final MixinInfo.MixinMethodNode methodNode : mixinClassNode.mixinMethods) {
            if (!Bytecode.hasFlag(methodNode, 8)) {
                continue;
            }
            final AnnotationNode accessor = methodNode.getVisibleAnnotation(Accessor.class);
            final AnnotationNode invoker = methodNode.getVisibleAnnotation(Invoker.class);
            if (accessor == null && invoker == null) {
                continue;
            }
            final ClassInfo.Method method = this.getAccessorMethod(mixin, methodNode, targetClass);
            createProxy(methodNode, targetClass, method);
            Annotations.setVisible(methodNode, MixinProxy.class, "sessionId", this.sessionId);
            classNode.methods.add(methodNode);
            transformed = true;
        }
        if (!transformed) {
            return false;
        }
        Bytecode.replace(mixinClassNode, classNode);
        return true;
    }
    
    private ClassInfo.Method getAccessorMethod(final MixinInfo mixin, final MethodNode methodNode, final ClassInfo targetClass) throws MixinTransformerError {
        final ClassInfo.Method method = mixin.getClassInfo().findMethod(methodNode, 10);
        if (!method.isConformed()) {
            final String uniqueName = targetClass.getMethodMapper().getUniqueName(methodNode, this.sessionId, true);
            method.conform(uniqueName);
        }
        return method;
    }
    
    private static void createProxy(final MethodNode methodNode, final ClassInfo targetClass, final ClassInfo.Method method) {
        methodNode.access |= 0x1000;
        methodNode.instructions.clear();
        final Type[] args = Type.getArgumentTypes(methodNode.desc);
        final Type returnType = Type.getReturnType(methodNode.desc);
        Bytecode.loadArgs(args, methodNode.instructions, 0);
        methodNode.instructions.add((AbstractInsnNode)new MethodInsnNode(184, targetClass.getName(), method.getName(), methodNode.desc, false));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(returnType.getOpcode(172)));
        methodNode.maxStack = Bytecode.getFirstNonArgLocalIndex(args, false);
        methodNode.maxLocals = 0;
    }
}
