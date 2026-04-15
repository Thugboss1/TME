// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.Type;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;

public final class TransformUtil
{
    public static final String HOOKS_COMMON = "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon";
    public static final String HOOKS_CLIENT = "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient";
    
    private TransformUtil() {
    }
    
    public static String remapFieldName(final String internalName, final String fieldName) {
        final String internal = FMLDeobfuscatingRemapper.INSTANCE.unmap(internalName);
        return FMLDeobfuscatingRemapper.INSTANCE.mapFieldName(internal, fieldName, (String)null);
    }
    
    public static String remapMethodName(final String internalName, final String methodName, final Type returnType, final Type... parameterTypes) {
        final String internal = FMLDeobfuscatingRemapper.INSTANCE.unmap(internalName);
        final String desc = Type.getMethodDescriptor(returnType, parameterTypes);
        return FMLDeobfuscatingRemapper.INSTANCE.mapMethodName(internal, methodName, desc);
    }
    
    public static MethodNode findMethod(final ClassNode classNode, final String name) {
        for (final MethodNode m : classNode.methods) {
            if (m.name.equals(name)) {
                return m;
            }
        }
        return null;
    }
    
    public static MethodNode findMethod(final ClassNode classNode, final String name, final String desc) {
        for (final MethodNode m : classNode.methods) {
            if (m.name.equals(name) && m.desc.equals(desc)) {
                return m;
            }
        }
        return null;
    }
    
    public static int findFirstInstanceOfOpcode(final MethodNode node, final int startIndex, final int opcode) {
        if (startIndex < 0 || startIndex >= node.instructions.size()) {
            return -1;
        }
        for (int i = startIndex; i < node.instructions.size(); ++i) {
            if (node.instructions.get(i).getOpcode() == opcode) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findLastInstanceOfOpcode(final MethodNode node, final int endIndex, final int opcode) {
        if (endIndex - 1 < 0 || endIndex - 1 >= node.instructions.size()) {
            return -1;
        }
        for (int i = endIndex - 1; i >= 0; --i) {
            if (node.instructions.get(i).getOpcode() == opcode) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findFirstInstanceOfMethodCall(final MethodNode node, final int startIndex, final String name, final String desc, final String owningClass) {
        if (startIndex < 0 || startIndex >= node.instructions.size()) {
            return -1;
        }
        for (int i = startIndex; i < node.instructions.size(); ++i) {
            final AbstractInsnNode insn = node.instructions.get(i);
            if (insn instanceof MethodInsnNode) {
                final MethodInsnNode method = (MethodInsnNode)insn;
                if (method.name.equals(name) && method.desc.equals(desc) && method.owner.equals(owningClass)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static int findLastInstanceOfMethodCall(final MethodNode node, final int endIndex, final String name, final String desc, final String owningClass) {
        if (endIndex - 1 < 0 || endIndex - 1 >= node.instructions.size()) {
            return -1;
        }
        for (int i = endIndex - 1; i >= 0; --i) {
            final AbstractInsnNode insn = node.instructions.get(i);
            if (insn instanceof MethodInsnNode) {
                final MethodInsnNode method = (MethodInsnNode)insn;
                if (method.name.equals(name) && method.desc.equals(desc) && method.owner.equals(owningClass)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static int findFirstLabel(final MethodNode node, final int startIndex) {
        if (startIndex < 0 || startIndex >= node.instructions.size()) {
            return -1;
        }
        for (int i = startIndex; i < node.instructions.size(); ++i) {
            final AbstractInsnNode insn = node.instructions.get(i);
            if (insn instanceof LabelNode) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findLastLabel(final MethodNode node, final int endIndex) {
        if (endIndex - 1 < 0 || endIndex - 1 >= node.instructions.size()) {
            return -1;
        }
        for (int i = endIndex - 1; i >= 0; --i) {
            final AbstractInsnNode insn = node.instructions.get(i);
            if (insn instanceof LabelNode) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findLineNumber(final MethodNode node, final int number) {
        for (int i = 0; i < node.instructions.size(); ++i) {
            final AbstractInsnNode insn = node.instructions.get(i);
            if (insn instanceof LineNumberNode && ((LineNumberNode)insn).line == number) {
                return i;
            }
        }
        return -1;
    }
}
