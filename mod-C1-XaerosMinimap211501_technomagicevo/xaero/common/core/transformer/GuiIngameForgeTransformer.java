// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import java.util.Iterator;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public class GuiIngameForgeTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraftforge.client.GuiIngameForge";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String methodName = "renderGameOverlay";
        final String obfMethodName = "a";
        final String methodDesc = "(F)V";
        for (final MethodNode methodNode : classNode.methods) {
            if ((methodNode.name.equals(methodName) || methodNode.name.equals(obfMethodName)) && methodNode.desc.equals(methodDesc)) {
                final InsnList insnToInsert = new InsnList();
                insnToInsert.add((AbstractInsnNode)new VarInsnNode(23, 1));
                insnToInsert.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "beforeIngameGuiRender", "(F)V", false));
                final AbstractInsnNode firstInsn = methodNode.instructions.get(0);
                if (firstInsn instanceof LabelNode) {
                    methodNode.instructions.insert(firstInsn, insnToInsert);
                    break;
                }
                methodNode.instructions.insertBefore(firstInsn, insnToInsert);
                break;
            }
        }
    }
}
