// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import java.util.ListIterator;
import org.objectweb.asm.tree.InsnList;
import java.util.Iterator;
import java.util.List;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

public class GlASM
{
    final TransformerSystem asm;
    
    public GlASM(final TransformerSystem asm) {
        this.asm = asm;
    }
    
    public byte[] patchForgeHooksASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        String targetMethod = "";
        String transformTypeName = "";
        if (obfuscated) {
            targetMethod = "handleCameraTransforms";
            transformTypeName = "Lbwc$b;";
        }
        else {
            targetMethod = "handleCameraTransforms";
            transformTypeName = "Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;";
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (m.name.compareTo(targetMethod) == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                int paramloc = -1;
                if (!obfuscated) {
                    paramloc = 1;
                }
                for (int i = 0; i < vars.size() && paramloc == -1; ++i) {
                    final LocalVariableNode p = vars.get(i);
                    if (p.desc.compareTo(transformTypeName) == 0) {
                        paramloc = i;
                    }
                }
                if (paramloc <= -1) {
                    continue;
                }
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "setTransform", "(" + transformTypeName + ")V", false);
                code.insertBefore(code.get(2), (AbstractInsnNode)method);
                code.insertBefore(code.get(2), (AbstractInsnNode)new VarInsnNode(25, paramloc));
                this.asm.info("Patched handleCameraTransforms!");
            }
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
    
    public byte[] patchGlStateManagerASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        String enableLighting = "";
        String disableLighting = "";
        if (obfuscated) {
            enableLighting = "func_179145_e";
            disableLighting = "func_179140_f";
        }
        else {
            enableLighting = "enableLighting";
            disableLighting = "disableLighting";
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (m.desc.compareTo("()V") != 0) {
                continue;
            }
            if (m.name.compareTo(enableLighting) == 0 || m.name.compareTo("e") == 0) {
                final InsnList code = m.instructions;
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "enableLighting", "()V", false);
                code.insertBefore(code.get(2), (AbstractInsnNode)method);
                this.asm.info("Patched enableLighting!");
            }
            if (m.name.compareTo(disableLighting) != 0 && m.name.compareTo("f") != 0) {
                continue;
            }
            final InsnList code = m.instructions;
            final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "disableLighting", "()V", false);
            code.insertBefore(code.get(2), (AbstractInsnNode)method);
            this.asm.info("Patched disableLighting!");
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
    
    public byte[] patchTERendererASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        String entityName = "";
        String targetMethod = "";
        String targetDesc = "";
        if (obfuscated) {
            targetMethod = "a";
            entityName = "Lavj;";
            targetDesc = "(Lavj;FI)V";
        }
        else {
            targetMethod = "render";
            entityName = "Lnet/minecraft/tileentity/TileEntity;";
            targetDesc = "(Lnet/minecraft/tileentity/TileEntity;FI)V";
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (m.name.compareTo(targetMethod) == 0 && m.desc.compareTo(targetDesc) == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                final int paramloc = 1;
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (returnNode == null || paramloc <= -1) {
                    continue;
                }
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "renderTileEntity", "(" + entityName + ")V", false);
                code.insertBefore(code.get(2), (AbstractInsnNode)method);
                code.insertBefore(code.get(2), (AbstractInsnNode)new VarInsnNode(25, paramloc));
                this.asm.info("Patched render!");
            }
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
    
    public byte[] patchRenderManagerASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        String entityName = "";
        final String entityFieldName = "";
        String targetMethod = "";
        String targetDesc = "";
        if (obfuscated) {
            targetMethod = "a";
            entityName = "Lvg;";
            targetDesc = "(Lvg;DDDFFZ)V";
        }
        else {
            targetMethod = "renderEntity";
            entityName = "Lnet/minecraft/entity/Entity;";
            targetDesc = "(Lnet/minecraft/entity/Entity;DDDFFZ)V";
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (m.name.compareTo(targetMethod) == 0 && m.desc.compareTo(targetDesc) == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                final int paramloc = 1;
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (returnNode == null || paramloc <= -1) {
                    continue;
                }
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "renderEntity", "(" + entityName + ")V", false);
                code.insertBefore(code.get(2), (AbstractInsnNode)method);
                code.insertBefore(code.get(2), (AbstractInsnNode)new VarInsnNode(25, paramloc));
                this.asm.info("Patched renderEntity!");
            }
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
    
    public byte[] patchProfilerASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        String targetMethod = "";
        if (obfuscated) {
            targetMethod = "c";
        }
        else {
            targetMethod = "endStartSection";
        }
        String targetMethod2 = "";
        if (obfuscated) {
            targetMethod2 = "a";
        }
        else {
            targetMethod2 = "startSection";
        }
        String targetMethod3 = "";
        if (obfuscated) {
            targetMethod3 = "b";
        }
        else {
            targetMethod3 = "endSection";
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (m.name.compareTo(targetMethod2) == 0 && m.desc.compareTo("(Ljava/lang/String;)V") == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                final int paramloc = 1;
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (paramloc > -1) {
                    final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "profilerStart", "(Ljava/lang/String;)V", false);
                    code.insertBefore(code.get(2), (AbstractInsnNode)method);
                    code.insertBefore(code.get(2), (AbstractInsnNode)new VarInsnNode(25, paramloc));
                    this.asm.info("Patched startSection!");
                }
            }
            if (m.name.compareTo(targetMethod) == 0 && m.desc.compareTo("(Ljava/lang/String;)V") == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                final int paramloc = 1;
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (paramloc > -1) {
                    final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "profilerEndStart", "(Ljava/lang/String;)V", false);
                    code.insertBefore(code.get(2), (AbstractInsnNode)method);
                    code.insertBefore(code.get(2), (AbstractInsnNode)new VarInsnNode(25, paramloc));
                    this.asm.info("Patched endStartSection!");
                }
            }
            if (m.name.compareTo(targetMethod3) == 0 && m.desc.compareTo("()V") == 0) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                final int paramloc = 1;
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (paramloc <= -1) {
                    continue;
                }
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "profilerEnd", "()V", false);
                code.insertBefore(code.get(2), (AbstractInsnNode)method);
                this.asm.info("Patched endSection!");
            }
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
    
    public byte[] patchRenderChunkASM(final String name, final byte[] bytes, final boolean obfuscated, final String transformedName) {
        this.asm.info("Transforming " + transformedName + " (" + name + ")...");
        this.asm.push();
        final HammerCoreTransformer.MethodSignature preRenderChunk = new HammerCoreTransformer.MethodSignature("preRenderChunk", "func_178003_a", "a", "(Lnet/minecraft/client/renderer/chunk/RenderChunk;)V", "(Lbxr;)V");
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        final List<MethodNode> methods = classNode.methods;
        for (final MethodNode m : methods) {
            if (preRenderChunk.isThisMethod(m)) {
                final InsnList code = m.instructions;
                final List<LocalVariableNode> vars = m.localVariables;
                int paramloc = -1;
                if (!obfuscated) {
                    paramloc = 1;
                }
                for (int i = 0; i < vars.size() && paramloc == -1; ++i) {
                    final LocalVariableNode p = vars.get(i);
                    if (preRenderChunk.isThisDesc("(" + p.desc + ")V")) {
                        paramloc = i;
                    }
                }
                AbstractInsnNode returnNode = null;
                for (final AbstractInsnNode insn : code) {
                    if (insn.getOpcode() == 177) {
                        returnNode = insn;
                        break;
                    }
                }
                if (returnNode == null || paramloc <= -1) {
                    continue;
                }
                code.insertBefore(returnNode, (AbstractInsnNode)new VarInsnNode(25, paramloc));
                final MethodInsnNode method = new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "preRenderChunk", m.desc, false);
                code.insertBefore(returnNode, (AbstractInsnNode)method);
                this.asm.info("Patched preRenderChunk!");
            }
        }
        final ClassWriter writer = new ClassWriter(3);
        classNode.accept((ClassVisitor)writer);
        this.asm.pop();
        return writer.toByteArray();
    }
}
