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

public class EntityPlayerSPTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.client.entity.EntityPlayerSP";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String methodName = isObfuscated ? "cY" : "respawnPlayer";
        final String methodDesc = isObfuscated ? "()V" : "()V";
        for (final MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(methodName) && methodNode.desc.equals(methodDesc)) {
                final InsnList patchList = new InsnList();
                patchList.add((AbstractInsnNode)new VarInsnNode(25, 0));
                patchList.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "beforeRespawn", "(Lnet/minecraft/entity/player/EntityPlayer;)V", false));
                final AbstractInsnNode firstInsn = methodNode.instructions.get(0);
                if (firstInsn instanceof LabelNode) {
                    methodNode.instructions.insert(firstInsn, patchList);
                    break;
                }
                methodNode.instructions.insertBefore(firstInsn, patchList);
                break;
            }
        }
        System.out.println();
    }
}
