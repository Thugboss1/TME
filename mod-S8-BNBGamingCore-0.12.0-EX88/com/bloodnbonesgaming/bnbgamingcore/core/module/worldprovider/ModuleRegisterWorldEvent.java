// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.worldprovider;

import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMUtils;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleRegisterWorldEvent implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqual(transformedName, ObfNameHelper.Classes.WORLDPROVIDER)) {
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            final String methodName = ObfNameHelper.Methods.SETWORLD.getName();
            final String methodDesc = ObfNameHelper.Methods.SETWORLD.getDescriptor();
            final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.addRegisterWorldPostHook(method, transformedName) && this.addRegisterWorldPreHook(method, transformedName)) {
                    ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                    return ASMHelper.writeClassToBytes(classNode);
                }
            }
            else {
                ASMDebugHelper.logNotFound(methodName, transformedName);
            }
        }
        return basicClass;
    }
    
    @Override
    public boolean canBeDisabled() {
        return true;
    }
    
    @Override
    public String[] getClassesToTransform() {
        return new String[] { ObfNameHelper.Classes.WORLDPROVIDER.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "registerWorldEvent";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean addRegisterWorldPostHook(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.find(method.instructions, (AbstractInsnNode)new InsnNode(177));
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " post", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ONREGISTERWORLDPOST.toInsnNode(184));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
    
    private boolean addRegisterWorldPreHook(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findFirstInstruction(method);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " pre", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 1));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ONREGISTERWORLDPRE.toInsnNode(184));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
}
