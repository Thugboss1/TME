// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.asm;

import java.util.function.Consumer;
import java.util.ListIterator;
import com.google.common.collect.Maps;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.ClassReader;
import java.util.Map;
import net.minecraft.launchwrapper.IClassTransformer;

public class IEClassTransformer implements IClassTransformer
{
    private static Map<String, MethodTransformer[]> transformerMap;
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (basicClass != null && IEClassTransformer.transformerMap.containsKey(transformedName)) {
            final MethodTransformer[] transformers = IEClassTransformer.transformerMap.get(transformedName);
            final ClassReader reader = new ClassReader(basicClass);
            final ClassNode node = new ClassNode();
            reader.accept((ClassVisitor)node, 0);
            for (final MethodNode method : node.methods) {
                for (final MethodTransformer methodTransformer : transformers) {
                    if ((methodTransformer.functionName.equals(method.name) || methodTransformer.srgName.equals(method.name)) && methodTransformer.functionDesc.equals(method.desc)) {
                        methodTransformer.function.accept(method);
                    }
                }
            }
            final ClassWriter writer = new ClassWriter(3);
            node.accept((ClassVisitor)writer);
            return writer.toByteArray();
        }
        return basicClass;
    }
    
    static {
        (IEClassTransformer.transformerMap = Maps.newHashMap()).put("net.minecraft.client.model.ModelBiped", new MethodTransformer[] { new MethodTransformer("setRotationAngles", "func_78087_a", "(FFFFFFLnet/minecraft/entity/Entity;)V", methodNode -> {
                for (final AbstractInsnNode anode : methodNode.instructions) {
                    if (anode.getOpcode() == 177) {
                        final InsnList newInstructions = new InsnList();
                        newInstructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
                        newInstructions.add((AbstractInsnNode)new VarInsnNode(25, 7));
                        newInstructions.add((AbstractInsnNode)new MethodInsnNode(184, "blusunrize/immersiveengineering/client/ClientUtils", "handleBipedRotations", "(Lnet/minecraft/client/model/ModelBiped;Lnet/minecraft/entity/Entity;)V", false));
                        methodNode.instructions.insertBefore(anode, newInstructions);
                    }
                }
                return;
            }) });
        IEClassTransformer.transformerMap.put("net.minecraft.entity.Entity", new MethodTransformer[] { new MethodTransformer("doBlockCollisions", "func_145775_I", "()V", m -> {
                for (final AbstractInsnNode anode2 : m.instructions) {
                    if (anode2.getOpcode() == 182) {
                        final MethodInsnNode n = (MethodInsnNode)anode2;
                        if (n.name.equals("onEntityCollision") || n.name.equals("func_180634_a")) {
                            final InsnList newInstructions2 = new InsnList();
                            newInstructions2.add((AbstractInsnNode)new VarInsnNode(25, 4));
                            newInstructions2.add((AbstractInsnNode)new VarInsnNode(25, 0));
                            newInstructions2.add((AbstractInsnNode)new MethodInsnNode(184, "blusunrize/immersiveengineering/api/energy/wires/ImmersiveNetHandler", "handleEntityCollision", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;)V", false));
                            m.instructions.insert((AbstractInsnNode)n, newInstructions2);
                        }
                        else {
                            continue;
                        }
                    }
                }
            }) });
    }
    
    private static class MethodTransformer
    {
        final String functionName;
        final String srgName;
        final String functionDesc;
        final Consumer<MethodNode> function;
        
        private MethodTransformer(final String funcName, final String srgName, final String funcDesc, final Consumer<MethodNode> function) {
            this.functionName = funcName;
            this.srgName = srgName;
            this.functionDesc = funcDesc;
            this.function = function;
        }
    }
}
