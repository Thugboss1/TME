// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import java.util.ListIterator;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldNode;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.launchwrapper.IClassTransformer;

public class LightingTransformer implements IClassTransformer
{
    Set<String> getLightFor;
    Set<String> getLightFromNeighborsFor;
    Set<String> getLightForExt;
    Set<String> exceptions;
    Set<String> getLightSubtracted;
    Set<String> world;
    
    public LightingTransformer() {
        this.getLightFor = Sets.newHashSet((Object[])new String[] { "getLightFor", "func_175642_b" });
        this.getLightFromNeighborsFor = Sets.newHashSet((Object[])new String[] { "getLightFromNeighborsFor", "func_175705_a" });
        this.getLightForExt = Sets.newHashSet((Object[])new String[] { "getLightForExt", "func_175629_a" });
        this.exceptions = Sets.newHashSet((Object[])new String[] { "checkLightFor", "getRawLight", "func_180500_c", "func_175638_a" });
        this.getLightSubtracted = Sets.newHashSet((Object[])new String[] { "getLightSubtracted", "func_177443_a" });
        this.world = Sets.newHashSet((Object[])new String[] { "world", "field_72815_e", "field_76637_e" });
    }
    
    public byte[] transform(final String s2, final String s, final byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        switch (s) {
            case "net.minecraft.world.chunk.Chunk": {
                final ClassNode classNode = new ClassNode();
                final ClassReader classReader = new ClassReader(bytes);
                classReader.accept((ClassVisitor)classNode, 0);
                String getLightSubtractedName = null;
                MethodNode m = null;
                final String passThru = "getLightSubtractedPassThru";
                for (final MethodNode method : classNode.methods) {
                    if (this.getLightSubtracted.contains(method.name)) {
                        m = method;
                        getLightSubtractedName = method.name;
                        method.name = passThru;
                    }
                }
                final String worldObjFieldName = this.getField(classNode, this.world);
                if (getLightSubtractedName == null || worldObjFieldName == null) {
                    ClassTransformerHandler.logger.info("Chunk Failed - " + getLightSubtractedName + " " + worldObjFieldName);
                    return bytes;
                }
                final MethodNode methodNode = new MethodNode(m.access, getLightSubtractedName, m.desc, m.signature, (String[])m.exceptions.toArray(new String[m.exceptions.size()]));
                methodNode.visitCode();
                methodNode.visitVarInsn(25, 0);
                methodNode.visitFieldInsn(180, "net/minecraft/world/chunk/Chunk", worldObjFieldName, "Lnet/minecraft/world/World;");
                methodNode.visitVarInsn(25, 1);
                methodNode.visitVarInsn(25, 0);
                methodNode.visitVarInsn(25, 1);
                methodNode.visitVarInsn(21, 2);
                methodNode.visitMethodInsn(182, "net/minecraft/world/chunk/Chunk", passThru, m.desc, false);
                methodNode.visitMethodInsn(184, "com/rwtema/extrautils2/asm/Lighting", "getCombinedLight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;I)I", false);
                methodNode.visitInsn(172);
                classNode.methods.add(methodNode);
                final ClassWriter writer = new ClassWriter(1);
                classNode.accept((ClassVisitor)writer);
                return writer.toByteArray();
            }
            case "net.minecraft.world.World": {
                final ClassNode classNode = new ClassNode();
                final ClassReader classReader = new ClassReader(bytes);
                classReader.accept((ClassVisitor)classNode, 0);
                if (this.overrideType(classNode, this.getLightFor, this.exceptions)) {
                    ClassTransformerHandler.logger.info("World failed -" + this.getLightFor.toString() + " " + this.exceptions.toString());
                    return bytes;
                }
                if (FMLLaunchHandler.side() == Side.CLIENT && this.overrideType(classNode, this.getLightFromNeighborsFor, null)) {
                    ClassTransformerHandler.logger.info("World failed -" + this.getLightFromNeighborsFor.toString());
                }
                final ClassWriter writer2 = new ClassWriter(1);
                classNode.accept((ClassVisitor)writer2);
                return writer2.toByteArray();
            }
            case "net.minecraft.world.ChunkCache": {
                if (FMLLaunchHandler.side() != Side.CLIENT) {
                    return bytes;
                }
                final ClassNode classNode = new ClassNode();
                final ClassReader classReader = new ClassReader(bytes);
                classReader.accept((ClassVisitor)classNode, 0);
                String getLightForExtName = null;
                MethodNode m = null;
                final String passThru = "getLightForExtPassThru";
                for (final MethodNode method : classNode.methods) {
                    if (this.getLightForExt.contains(method.name)) {
                        m = method;
                        getLightForExtName = method.name;
                        method.name = passThru;
                    }
                }
                final String worldObjFieldName = this.getField(classNode, this.world);
                if (getLightForExtName == null || worldObjFieldName == null) {
                    ClassTransformerHandler.logger.info("Chunk Failed - " + getLightForExtName + " " + worldObjFieldName);
                    return bytes;
                }
                final MethodNode methodNode = new MethodNode(m.access, getLightForExtName, m.desc, m.signature, (String[])m.exceptions.toArray(new String[m.exceptions.size()]));
                methodNode.visitCode();
                methodNode.visitVarInsn(25, 0);
                methodNode.visitFieldInsn(180, "net/minecraft/world/ChunkCache", worldObjFieldName, "Lnet/minecraft/world/World;");
                methodNode.visitVarInsn(25, 1);
                methodNode.visitVarInsn(25, 2);
                methodNode.visitVarInsn(25, 0);
                methodNode.visitVarInsn(25, 1);
                methodNode.visitVarInsn(25, 2);
                methodNode.visitMethodInsn(182, "net/minecraft/world/ChunkCache", passThru, m.desc, false);
                methodNode.visitMethodInsn(184, "com/rwtema/extrautils2/asm/Lighting", "getLightFor", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;I)I", false);
                methodNode.visitInsn(172);
                classNode.methods.add(methodNode);
                final ClassWriter writer = new ClassWriter(1);
                classNode.accept((ClassVisitor)writer);
                return writer.toByteArray();
            }
            default: {
                return bytes;
            }
        }
    }
    
    public String getField(final ClassNode classNode, final Set<String> fieldNames) {
        String fieldName = null;
        for (final FieldNode field : classNode.fields) {
            if (fieldNames.contains(field.name)) {
                fieldName = field.name;
                break;
            }
        }
        return fieldName;
    }
    
    private boolean overrideType(final ClassNode classNode, final Set<String> methodName, final Set<String> exceptions) {
        String getLightForName = null;
        MethodNode m = null;
        String passThru = null;
        for (final MethodNode method : classNode.methods) {
            if (methodName.contains(method.name)) {
                m = method;
                getLightForName = method.name;
                passThru = getLightForName + "Implementation";
                method.name = passThru;
                break;
            }
        }
        if (getLightForName == null) {
            return true;
        }
        if (exceptions != null) {
            for (final MethodNode method : classNode.methods) {
                if (exceptions.contains(method.name)) {
                    for (final AbstractInsnNode next : method.instructions) {
                        if (next.getType() == 5) {
                            final MethodInsnNode methodNode = (MethodInsnNode)next;
                            if (!getLightForName.equals(methodNode.name)) {
                                continue;
                            }
                            methodNode.name = passThru;
                        }
                    }
                }
            }
        }
        final MethodNode methodNode2 = new MethodNode(m.access, getLightForName, m.desc, m.signature, (String[])m.exceptions.toArray(new String[0]));
        methodNode2.visitCode();
        methodNode2.visitVarInsn(25, 0);
        methodNode2.visitVarInsn(25, 1);
        methodNode2.visitVarInsn(25, 2);
        methodNode2.visitVarInsn(25, 0);
        methodNode2.visitVarInsn(25, 1);
        methodNode2.visitVarInsn(25, 2);
        methodNode2.visitMethodInsn(182, "net/minecraft/world/World", passThru, m.desc, false);
        methodNode2.visitMethodInsn(184, "com/rwtema/extrautils2/asm/Lighting", "getLightFor", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;I)I", false);
        methodNode2.visitInsn(172);
        classNode.methods.add(methodNode2);
        return false;
    }
}
