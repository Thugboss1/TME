// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;

public class PlayerListTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.server.management.PlayerList";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String methodNameWorldInfo = isObfuscated ? "b" : "updateTimeAndWeatherForPlayer";
        final String methodDescWorldInfo = isObfuscated ? "(Loq;Loo;)V" : "(Lnet/minecraft/entity/player/EntityPlayerMP;Lnet/minecraft/world/WorldServer;)V";
        for (final MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(methodNameWorldInfo) && methodNode.desc.equals(methodDescWorldInfo)) {
                this.insertWorldInfoCall(methodNode);
                break;
            }
        }
    }
    
    private void insertWorldInfoCall(final MethodNode methodNode) {
        final InsnList patchList = new InsnList();
        patchList.add((AbstractInsnNode)new VarInsnNode(25, 1));
        patchList.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/server/core/XaeroMinimapServerCore", "onServerWorldInfo", "(Lnet/minecraft/entity/player/EntityPlayer;)V", false));
        final AbstractInsnNode firstInsn = methodNode.instructions.get(0);
        if (firstInsn instanceof LabelNode) {
            methodNode.instructions.insert(firstInsn, patchList);
        }
        else {
            methodNode.instructions.insertBefore(firstInsn, patchList);
        }
    }
}
