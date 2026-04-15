// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import java.util.Iterator;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public class GuiBossOverlayTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.client.gui.GuiBossOverlay";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String methodName = isObfuscated ? "a" : "renderBossHealth";
        final String methodDesc = isObfuscated ? "()V" : "()V";
        for (final MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(methodName) && methodNode.desc.equals(methodDesc)) {
                final InsnList instructions = methodNode.instructions;
                boolean foundFirst = false;
                AbstractInsnNode hasNextInsn = null;
                int i = 0;
                while (i < instructions.size()) {
                    final AbstractInsnNode insn = instructions.get(i);
                    if (foundFirst) {
                        if (insn.getOpcode() == 185 && "java/util/Iterator".equals(((MethodInsnNode)insn).owner) && "hasNext".equals(((MethodInsnNode)insn).name)) {
                            hasNextInsn = insn;
                            break;
                        }
                        break;
                    }
                    else {
                        if (insn.getOpcode() == 25 && ((VarInsnNode)insn).var == 4) {
                            foundFirst = true;
                        }
                        ++i;
                    }
                }
                if (hasNextInsn == null) {
                    break;
                }
                final InsnList patchList = new InsnList();
                patchList.add((AbstractInsnNode)new VarInsnNode(21, 3));
                patchList.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "onBossHealthRender", "(I)V", false));
                instructions.insertBefore(hasNextInsn, patchList);
                break;
            }
        }
    }
}
