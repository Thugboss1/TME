// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import java.util.Iterator;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public class EntityPlayerTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.entity.player.EntityPlayer";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String methodName = isObfuscated ? "a" : "isWearing";
        final String methodDesc = isObfuscated ? "(Laee;)Z" : "(Lnet/minecraft/entity/player/EnumPlayerModelParts;)Z";
        for (final MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(methodName) && methodNode.desc.equals(methodDesc)) {
                final LabelNode MY_LABEL = new LabelNode(new Label());
                final InsnList insnToInsert = new InsnList();
                insnToInsert.add((AbstractInsnNode)new VarInsnNode(25, 0));
                insnToInsert.add((AbstractInsnNode)new VarInsnNode(25, 1));
                insnToInsert.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "isWearing", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/entity/player/EnumPlayerModelParts;)Ljava/lang/Boolean;", false));
                insnToInsert.add((AbstractInsnNode)new InsnNode(89));
                insnToInsert.add((AbstractInsnNode)new JumpInsnNode(198, MY_LABEL));
                insnToInsert.add((AbstractInsnNode)new FrameNode(4, 2, (Object[])null, 1, new Object[] { "java/lang/Boolean" }));
                insnToInsert.add((AbstractInsnNode)new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z", false));
                insnToInsert.add((AbstractInsnNode)new InsnNode(172));
                insnToInsert.add((AbstractInsnNode)MY_LABEL);
                insnToInsert.add((AbstractInsnNode)new FrameNode(4, 2, (Object[])null, 1, new Object[] { "java/lang/Boolean" }));
                insnToInsert.add((AbstractInsnNode)new InsnNode(87));
                final AbstractInsnNode firstInsn = methodNode.instructions.get(0);
                if (firstInsn instanceof LabelNode) {
                    methodNode.instructions.insert(firstInsn, insnToInsert);
                    break;
                }
                methodNode.instructions.insertBefore(firstInsn, insnToInsert);
                break;
            }
        }
        System.out.println();
    }
}
