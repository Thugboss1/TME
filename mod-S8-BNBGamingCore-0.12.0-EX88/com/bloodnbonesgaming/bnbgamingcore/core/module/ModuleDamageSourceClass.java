// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module;

import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;

public class ModuleDamageSourceClass implements IClassTransformerModule
{
    @Override
    public String[] getClassesToTransform() {
        return new String[] { ObfNameHelper.Classes.DAMAGESOURCE.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "buildDamageSourceList";
    }
    
    @Override
    public boolean canBeDisabled() {
        return true;
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
        final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);
        final String methodName = ObfNameHelper.Methods.DAMAGESOURCE_INIT.getName();
        final String methodDesc = ObfNameHelper.Methods.DAMAGESOURCE_INIT.getDescriptor();
        final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
        if (method != null) {
            ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
            if (this.injectListCall(method, transformedName)) {
                ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                return ASMHelper.writeClassToBytes(classNode);
            }
        }
        else {
            ASMDebugHelper.logNotFound(methodName, transformedName);
        }
        return bytes;
    }
    
    private boolean injectListCall(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findLastInstructionWithOpcode(method, 177);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ONINITDAMAGESOURCE.toInsnNode(184));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
}
