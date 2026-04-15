// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.minecraftserver;

import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMDebugHelper;
import squeek.asmhelper.com.bloodnbonesgaming.bnbgamingcore.ASMHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMUtils;
import com.bloodnbonesgaming.bnbgamingcore.core.util.ObfNameHelper;
import com.bloodnbonesgaming.bnbgamingcore.core.module.IClassTransformerModule;

public class ModuleMinecraftServerTickEvent implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqual(transformedName, ObfNameHelper.Classes.MINECRAFT_SERVER)) {
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            final String methodName = ObfNameHelper.Methods.MINECRAFT_SERVER_UPDATE_TIME_LIGHT_ENTITIES.getName();
            final String methodDesc = ObfNameHelper.Methods.MINECRAFT_SERVER_UPDATE_TIME_LIGHT_ENTITIES.getDescriptor();
            final MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.addMinecraftServerForgeEventWrapper(method, transformedName) && this.addMinecraftServerForgeEventWrapper2(method, transformedName)) {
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
        return new String[] { ObfNameHelper.Classes.MINECRAFT_SERVER.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "minecraftServerPostTickEvent";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean addMinecraftServerForgeEventWrapper(final MethodNode method, final String transformedName) {
        final InsnList toFind = new InsnList();
        toFind.add((AbstractInsnNode)ObfNameHelper.Methods.FML_COMMON_HANDLER_INSTANCE.toInsnNode(184));
        toFind.add((AbstractInsnNode)new VarInsnNode(25, 6));
        toFind.add((AbstractInsnNode)ObfNameHelper.Methods.FML_COMMON_HANDLER_PRE_WORLD_TICK.toInsnNode(182));
        final AbstractInsnNode start = ASMHelper.find(method.instructions, toFind);
        if (start == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " 1", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_WORLD_SERVER_FORGE_POST_EVENT.toInsnNode(184));
        final LabelNode label = new LabelNode();
        toInject.add((AbstractInsnNode)new JumpInsnNode(154, label));
        method.instructions.insertBefore(start, toInject);
        final AbstractInsnNode end = ASMHelper.move(start, 2);
        method.instructions.insert(end, (AbstractInsnNode)label);
        return true;
    }
    
    private boolean addMinecraftServerForgeEventWrapper2(final MethodNode method, final String transformedName) {
        final InsnList toFind = new InsnList();
        toFind.add((AbstractInsnNode)ObfNameHelper.Methods.FML_COMMON_HANDLER_INSTANCE.toInsnNode(184));
        toFind.add((AbstractInsnNode)new VarInsnNode(25, 6));
        toFind.add((AbstractInsnNode)ObfNameHelper.Methods.FML_COMMON_HANDLER_POST_WORLD_TICK.toInsnNode(182));
        final AbstractInsnNode start = ASMHelper.find(method.instructions, toFind);
        if (start == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name + " 2", transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_WORLD_SERVER_FORGE_POST_EVENT.toInsnNode(184));
        final LabelNode label = new LabelNode();
        toInject.add((AbstractInsnNode)new JumpInsnNode(154, label));
        method.instructions.insertBefore(start, toInject);
        final AbstractInsnNode end = ASMHelper.move(start, 2);
        method.instructions.insert(end, (AbstractInsnNode)label);
        return true;
    }
}
