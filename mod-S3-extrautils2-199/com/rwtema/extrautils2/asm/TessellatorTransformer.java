// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.launchwrapper.IClassTransformer;

public class TessellatorTransformer implements IClassTransformer
{
    Set<String> draw;
    String name;
    
    public TessellatorTransformer() {
        this.draw = Sets.newHashSet((Object[])new String[] { "draw", "func_78381_a" });
        this.name = "net.minecraft.client.renderer.Tessellator";
    }
    
    public byte[] transform(final String s, final String s1, final byte[] bytes) {
        if (!this.name.equals(s1)) {
            return bytes;
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        for (final MethodNode method : classNode.methods) {
            if (this.draw.contains(method.name)) {
                for (final AbstractInsnNode next : method.instructions) {
                    if (next.getOpcode() == 177) {
                        method.instructions.insertBefore(next, (AbstractInsnNode)new MethodInsnNode(184, "com/rwtema/extrautils2/utils/client/GLState", "resetStateQuads", "()V", false));
                        break;
                    }
                }
            }
        }
        final ClassWriter writer = new ClassWriter(1);
        classNode.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }
}
