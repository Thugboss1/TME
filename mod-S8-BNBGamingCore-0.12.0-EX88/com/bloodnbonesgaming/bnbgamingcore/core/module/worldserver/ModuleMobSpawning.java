// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.worldserver;

import org.objectweb.asm.tree.AbstractInsnNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleMobSpawning implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
        final String methodName = ObfNameHelper.Methods.WORLD_SERVER_TICK.getName();
        final String methodDesc = ObfNameHelper.Methods.WORLD_SERVER_TICK.getDescriptor();
        final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
        if (method != null) {
            ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
            if (this.findChunksForSpawningReplacement(method, transformedName)) {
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
        return new String[] { ObfNameHelper.Classes.WORLD_SERVER.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "mobSpawningEvent";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean findChunksForSpawningReplacement(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.find(method.instructions, (AbstractInsnNode)ObfNameHelper.Methods.FIND_CHUNKS_FOR_SPAWNING.toInsnNode(182));
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        method.instructions.set(target, (AbstractInsnNode)ObfNameHelper.Methods.ON_MOB_SPAWNING_EVENT.toInsnNode(184));
        return true;
    }
}
