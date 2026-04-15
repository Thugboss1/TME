// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.ClassNode;
import pl.asie.patchy.TransformerFunction;

public class FastAirLookupPatch implements TransformerFunction<ClassNode>
{
    @Override
    public ClassNode apply(final ClassNode classNode) {
        for (final MethodNode method : classNode.methods) {
            final ListIterator<AbstractInsnNode> it = method.instructions.iterator();
            while (it.hasNext()) {
                final AbstractInsnNode node = it.next();
                if (node instanceof FieldInsnNode && node.getOpcode() == 178 && "net/minecraft/init/Blocks".equals(((FieldInsnNode)node).owner) && ("AIR".equals(((FieldInsnNode)node).name) || "field_190931_a".equals(((FieldInsnNode)node).name))) {
                    final AbstractInsnNode node2 = it.next();
                    if (!(node2 instanceof MethodInsnNode) || node2.getOpcode() != 184 || !"net/minecraft/item/Item".equals(((MethodInsnNode)node2).owner) || (!"getItemFromBlock".equals(((MethodInsnNode)node2).name) && !"func_150898_a".equals(((MethodInsnNode)node2).name))) {
                        continue;
                    }
                    it.remove();
                    it.previous();
                    it.set((AbstractInsnNode)new MethodInsnNode(184, "pl/asie/foamfix/FoamFix", "getItemAir", "()Lnet/minecraft/item/Item;", false));
                    System.out.println("Replaced Item.getItemFromBlock(Blocks.AIR) in " + classNode.name + " " + method.name);
                }
            }
        }
        return classNode;
    }
}
