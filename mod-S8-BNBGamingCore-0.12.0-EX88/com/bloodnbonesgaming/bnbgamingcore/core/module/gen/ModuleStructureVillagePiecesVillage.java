// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module.gen;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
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

public class ModuleStructureVillagePiecesVillage implements IClassTransformerModule
{
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (ASMUtils.doesClassEqualOrExtend(transformedName, ObfNameHelper.Classes.STRUCTURE_VILLAGE_PIECES$VILLAGE, basicClass)) {
            boolean modified = false;
            final ClassNode classNode = ASMHelper.readClassFromBytes(basicClass);
            String methodName = ObfNameHelper.Methods.VILLAGE_REPLACE_AIR_AND_LIQUID_DOWNWARDS.getName();
            String methodDesc = ObfNameHelper.Methods.VILLAGE_REPLACE_AIR_AND_LIQUID_DOWNWARDS.getDescriptor();
            MethodNode method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.inject(method, transformedName)) {
                    modified = true;
                    ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                }
            }
            else {
                ASMDebugHelper.logNotFound(methodName, transformedName);
            }
            methodName = ObfNameHelper.Methods.VILLAGE_GET_AVERAGE_GROUND_LEVEL.getName();
            methodDesc = ObfNameHelper.Methods.VILLAGE_GET_AVERAGE_GROUND_LEVEL.getDescriptor();
            method = ASMHelper.findMethodNodeOfClass(classNode, methodName, methodDesc);
            if (method != null) {
                ASMDebugHelper.logAttemptingTransform(methodName, transformedName);
                if (this.injectGetAverageGroundLevel(method, transformedName)) {
                    modified = true;
                    ASMDebugHelper.logSuccessfulTransform(methodName, transformedName);
                }
            }
            else {
                ASMDebugHelper.logNotFound(methodName, transformedName);
            }
            if (modified) {
                return ASMHelper.writeClassToBytes(classNode);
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
        return new String[] { ObfNameHelper.Classes.STRUCTURE_VILLAGE_PIECES$VILLAGE.getName() };
    }
    
    @Override
    public String getModuleName() {
        return "transformStructureVillagePiecesVillage";
    }
    
    @Override
    public void registerAdditions(final ASMAdditionRegistry arg0) {
    }
    
    private boolean inject(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findFirstInstruction(method);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 1));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 2));
        toInject.add((AbstractInsnNode)new VarInsnNode(21, 3));
        toInject.add((AbstractInsnNode)new VarInsnNode(21, 4));
        toInject.add((AbstractInsnNode)new VarInsnNode(21, 5));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 6));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_STRUCTURE_VILLAGE_FILL_BLOCKS_DOWN_EVENT.toInsnNode(184));
        final LabelNode label = new LabelNode();
        toInject.add((AbstractInsnNode)new JumpInsnNode(153, label));
        toInject.add((AbstractInsnNode)new InsnNode(177));
        toInject.add((AbstractInsnNode)label);
        toInject.add((AbstractInsnNode)new FrameNode(3, 0, (Object[])null, 0, (Object[])null));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
    
    private boolean injectGetAverageGroundLevel(final MethodNode method, final String transformedName) {
        final AbstractInsnNode target = ASMHelper.findFirstInstruction(method);
        if (target == null) {
            ASMDebugHelper.unexpectedMethodInstructionPattern(method.name, transformedName);
            return false;
        }
        final InsnList toInject = new InsnList();
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 0));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 1));
        toInject.add((AbstractInsnNode)new VarInsnNode(25, 2));
        toInject.add((AbstractInsnNode)ObfNameHelper.Methods.ON_VILLAGE_GET_AVERAGE_GROUND_LEVEL_EVENT.toInsnNode(184));
        toInject.add((AbstractInsnNode)new VarInsnNode(54, 3));
        toInject.add((AbstractInsnNode)new VarInsnNode(21, 3));
        toInject.add((AbstractInsnNode)new InsnNode(2));
        final LabelNode label = new LabelNode();
        toInject.add((AbstractInsnNode)new JumpInsnNode(161, label));
        toInject.add((AbstractInsnNode)new VarInsnNode(21, 3));
        toInject.add((AbstractInsnNode)new InsnNode(172));
        toInject.add((AbstractInsnNode)label);
        toInject.add((AbstractInsnNode)new FrameNode(1, 1, new Object[] { Opcodes.INTEGER }, 0, (Object[])null));
        method.instructions.insertBefore(target, toInject);
        return true;
    }
}
