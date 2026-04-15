// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.advancements;

import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMUtils;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleAdvancementCompletionEvent implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqual(transformedName, ObfNameHelper.Classes.ADVANCEMENT_PROGRESS)) {
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            final String methodName = ObfNameHelper.Methods.ADVANCEMENT_PROGRESS_IS_DONE.getName();
            final String methodDesc = ObfNameHelper.Methods.ADVANCEMENT_PROGRESS_IS_DONE.getDescriptor();
            final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.addAdvancementAdvancementCompletionEventHook(method, transformedName)) {
                    ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                    return ASMHelper.writeClassToBytes(classNode, 3);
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
        return new String[] { ObfNameHelper.Classes.ADVANCEMENT_PROGRESS.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "advancementCompletionEvent";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean addAdvancementAdvancementCompletionEventHook(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findFirstInstruction(method);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_ADVANCEMENT_COMPLETION_EVENT.toInsnNode(184));
        toInject.add((AbstractInsnNode)new InsnNode(172));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
}
