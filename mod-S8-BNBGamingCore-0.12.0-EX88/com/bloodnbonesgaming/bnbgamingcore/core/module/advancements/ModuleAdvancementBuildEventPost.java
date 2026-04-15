// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.advancements;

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

public class ModuleAdvancementBuildEventPost implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqual(transformedName, ObfNameHelper.Classes.ADVANCEMENTMANAGER)) {
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            final String methodName = ObfNameHelper.Methods.ADVANCEMENTMANAGERRELOAD.getName();
            final String methodDesc = ObfNameHelper.Methods.ADVANCEMENTMANAGERRELOAD.getDescriptor();
            final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.addAdvancementBuildEventPostHook(method, transformedName)) {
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
        return "advancementBuildEventPost";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean addAdvancementBuildEventPostHook(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.find(method.instructions, (AbstractInsnNode)ObfNameHelper.Methods.LOADADVANCEMENTS.toInsnNode(182));
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " post", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)ObfNameHelper.Fields.ADVANCEMENTMANAGER_ADVANCEMENTLIST.toInsnNode(178));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ONADVANCEMENTBUILDPOST.toInsnNode(184));
        method.instructions.insert(target, toInject);
        return true;
    }
}
