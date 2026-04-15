// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import pl.asie.patchy.TransformerFunction;

public class WorldServerRemovalPatch implements TransformerFunction<ClassNode>
{
    public static void a() {
        int a = 3;
        a = Math.round((float)a);
    }
    
    @Override
    public ClassNode apply(final ClassNode classNode) {
        for (final MethodNode method : classNode.methods) {
            if ("updateEntities".equals(method.name) || "func_72939_s".equals(method.name)) {
                final ListIterator<AbstractInsnNode> it = method.instructions.iterator();
                while (it.hasNext()) {
                    final AbstractInsnNode node = it.next();
                    if (node instanceof IntInsnNode && node.getOpcode() == 17 && ((IntInsnNode)node).operand == 300) {
                        final AbstractInsnNode node2 = it.next();
                        if (node2.getOpcode() != 161) {
                            continue;
                        }
                        it.add((AbstractInsnNode)new VarInsnNode(25, 0));
                        it.add((AbstractInsnNode)new MethodInsnNode(185, "pl/asie/foamfix/coremod/patches/IFoamFixWorldRemovable", "foamfix_removeUnloadedEntities", "()V", true));
                        System.out.println("Patched updateEntities in " + classNode.name + " " + method.name);
                    }
                }
            }
        }
        return classNode;
    }
}
