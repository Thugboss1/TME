// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.entityrenderer;

import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleEntityRenderer implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
        final String methodName = ObfNameHelper.Methods.HURT_CAMERA_EFFECT.getName();
        final String methodDesc = ObfNameHelper.Methods.HURT_CAMERA_EFFECT.getDescriptor();
        final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
        if (method != null) {
            ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
            if (this.hurtCameraEffectHookAndReturn(method, transformedName)) {
                ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                return ASMHelper.writeClassToBytes(classNode, 3);
            }
        }
        else {
            ASMDebugHelper.logNotFound(methodName, transformedName);
        }
        return basicClass;
    }
    
    @Override
    public boolean canBeDisabled() {
        return true;
    }
    
    @Override
    public String[] getClassesToTransform() {
        return new String[] { ObfNameHelper.Classes.ENTITY_RENDERER.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "hurtCameraEffectEvent";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean hurtCameraEffectHookAndReturn(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findFirstInstruction(method);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_HURT_CAMERA_EFFECT_EVENT.toInsnNode(184));
        toInject.add((AbstractInsnNode)new InsnNode(177));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
}
