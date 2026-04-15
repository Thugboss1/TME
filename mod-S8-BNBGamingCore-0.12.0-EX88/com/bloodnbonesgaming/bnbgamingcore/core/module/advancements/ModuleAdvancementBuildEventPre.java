// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.advancements;

import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.AbstractInsnNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMUtils;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleAdvancementBuildEventPre implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqual(transformedName, ObfNameHelper.Classes.ADVANCEMENTMANAGER)) {
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            final String methodName = ObfNameHelper.Methods.ADVANCEMENTMANAGERRELOAD.getName();
            final String methodDesc = ObfNameHelper.Methods.ADVANCEMENTMANAGERRELOAD.getDescriptor();
            final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.addAdvancementBuildEventPreHook(method, transformedName)) {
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
        return new String[] { ObfNameHelper.Classes.ADVANCEMENTMANAGER.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "advancementBuildEventPre";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean addAdvancementBuildEventPreHook(final MethodNode method, final String transformedName) {
        AbstractInsnNode target = ASMHelper.find(method.instructions, (AbstractInsnNode)ObfNameHelper.Methods.LOADADVANCEMENTS.toInsnNode(182));
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " pre", transformedName);
            return false;
        }
        target = ASMHelper.move(target, -2);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " pre2", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 1));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ONADVANCEMENTBUILDPRE.toInsnNode(184));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
}
