// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import java.util.ListIterator;
import java.util.List;
import java.util.Iterator;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LocalVariableNode;
import java.util.HashSet;
import org.objectweb.asm.Type;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import java.util.TreeSet;
import net.minecraft.launchwrapper.IClassTransformer;

public class ItemStackChecker implements IClassTransformer
{
    TreeSet<String> found_errors;
    
    public ItemStackChecker() {
        this.found_errors = new TreeSet<String>();
    }
    
    public byte[] transform(final String s, final String s1, final byte[] bytes) {
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 8);
        final String itemStackTypeDesc = "Lnet/minecraft/item/ItemStack;";
        final Type type = Type.getType(itemStackTypeDesc);
        boolean shouldReport = false;
        final HashSet<LocalVariableNode> itemStackVariables = new HashSet<LocalVariableNode>();
        final HashSet<LabelNode> visitedLabels = new HashSet<LabelNode>();
        for (final MethodNode method : classNode.methods) {
            final Type returnType = Type.getReturnType(method.desc);
            visitedLabels.clear();
            itemStackVariables.clear();
            final List<LocalVariableNode> localVariables = method.localVariables;
            if (localVariables != null) {
                for (final LocalVariableNode localVariable : localVariables) {
                    if (type.equals((Object)Type.getType(localVariable.desc))) {
                        itemStackVariables.add(localVariable);
                    }
                }
            }
            final boolean checkReturn = returnType.equals((Object)type);
            boolean foundAconstNull = false;
            int lineNumber = -1;
            for (final AbstractInsnNode insnNode : method.instructions) {
                final int opcode = insnNode.getOpcode();
                if (opcode == 1) {
                    foundAconstNull = true;
                }
                else if (opcode == -1) {
                    if (insnNode instanceof LabelNode) {
                        visitedLabels.add((LabelNode)insnNode);
                    }
                    if (!(insnNode instanceof LineNumberNode)) {
                        continue;
                    }
                    lineNumber = ((LineNumberNode)insnNode).line;
                }
                else if (opcode == 58 && foundAconstNull) {
                    final VarInsnNode varInsnNode = (VarInsnNode)insnNode;
                    for (final LocalVariableNode itemStackVariable : itemStackVariables) {
                        if (itemStackVariable.index == varInsnNode.var && visitedLabels.contains(itemStackVariable.start)) {
                            if (visitedLabels.contains(itemStackVariable.end)) {
                                continue;
                            }
                            this.report(classNode, method, lineNumber);
                            shouldReport = true;
                            break;
                        }
                    }
                    foundAconstNull = false;
                }
                else if (checkReturn && opcode == 176 && foundAconstNull) {
                    this.report(classNode, method, lineNumber);
                    shouldReport = true;
                    foundAconstNull = false;
                }
                else if ((opcode == 181 || opcode == 179) && foundAconstNull) {
                    final FieldInsnNode fieldInsnNode = (FieldInsnNode)insnNode;
                    if (type.equals((Object)Type.getType(fieldInsnNode.desc))) {
                        this.report(classNode, method, lineNumber);
                        shouldReport = true;
                    }
                    foundAconstNull = false;
                }
                else {
                    foundAconstNull = false;
                }
            }
        }
        if (shouldReport) {
            final StringBuilder builder = new StringBuilder("Found null ItemStack assignments:");
            for (final String s2 : this.found_errors) {
                builder.append('\n').append('\t').append(s2);
            }
            ClassTransformerHandler.logger.info(builder.toString());
        }
        return bytes;
    }
    
    private void report(final ClassNode classNode, final MethodNode method, final int lineNumber) {
        final String s = new StackTraceElement(classNode.name.replace('/', '.'), method.name, classNode.sourceFile, lineNumber).toString();
        this.found_errors.add(s);
    }
}
