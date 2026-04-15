// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.patches;

import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import pl.asie.foamfix.coremod.common.FoamyArrayBackedDataManagerMap;
import net.minecraft.network.datasync.EntityDataManager;
import java.util.Map;
import org.objectweb.asm.tree.ClassNode;
import pl.asie.patchy.TransformerFunction;

public class EntityDataManagerPatch implements TransformerFunction<ClassNode>
{
    public static Map<Integer, EntityDataManager.DataEntry<?>> newArrayBackedMap() {
        return new FoamyArrayBackedDataManagerMap.OneTwelve<EntityDataManager.DataEntry<?>>();
    }
    
    @Override
    public ClassNode apply(final ClassNode classNode) {
        for (final MethodNode method : classNode.methods) {
            final ListIterator<AbstractInsnNode> it = method.instructions.iterator();
            while (it.hasNext()) {
                final AbstractInsnNode node = it.next();
                if (node instanceof MethodInsnNode && node.getOpcode() == 184 && "com/google/common/collect/Maps".equals(((MethodInsnNode)node).owner) && "newHashMap".equals(((MethodInsnNode)node).name)) {
                    final AbstractInsnNode node2 = it.next();
                    if (!(node2 instanceof FieldInsnNode) || node2.getOpcode() != 181 || !"net/minecraft/network/datasync/EntityDataManager".equals(((FieldInsnNode)node2).owner) || (!"entries".equals(((FieldInsnNode)node2).name) && !"field_187234_c".equals(((FieldInsnNode)node2).name))) {
                        continue;
                    }
                    while (!(it.previous() instanceof MethodInsnNode)) {}
                    it.next();
                    it.set((AbstractInsnNode)new MethodInsnNode(184, "pl/asie/foamfix/coremod/patches/EntityDataManagerPatch", "newArrayBackedMap", "()Ljava/util/Map;", false));
                    it.next();
                    System.out.println("Replaced Maps.newHashMap() in " + classNode.name + " " + method.name);
                }
            }
        }
        return classNode;
    }
}
