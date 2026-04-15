// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module;

import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;

public class ModuleItemRightClickEvent implements IClassTransformerModule
{
    @Override
    public String[] getClassesToTransform() {
        return new String[] { ObfNameHelper.Classes.ITEMSTACK.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "itemRightClickEvent";
    }
    
    @Override
    public boolean canBeDisabled() {
        return true;
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] bytes) {
        final ClassNode classNode = ASMHelper.readClassFromBytes(bytes);
        final String methodName = ObfNameHelper.Methods.USEITEMRIGHTCLICK.getName();
        final String methodDesc = ObfNameHelper.Methods.USEITEMRIGHTCLICK.getDescriptor();
        final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
        if (method != null) {
            ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
            if (this.redirectUseItemRightClick(method, transformedName)) {
                ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                return ASMHelper.writeClassToBytes(classNode);
            }
        }
        else {
            ASMDebugHelper.logNotFound(methodName, transformedName);
        }
        return bytes;
    }
    
    private boolean redirectUseItemRightClick(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.find(method.instructions, (AbstractInsnNode)ObfNameHelper.Methods.ONITEMRIGHTCLICK.toInsnNode(182));
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final MethodInsnNode replacement = ObfNameHelper.Methods.ONUSEITEMRIGHTCLICK.toInsnNode(184);
        method.instructions.set(target, (AbstractInsnNode)replacement);
        return true;
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
}
