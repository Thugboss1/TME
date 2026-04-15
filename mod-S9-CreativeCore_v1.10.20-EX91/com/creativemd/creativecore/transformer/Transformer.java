// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.transformer;

import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import javax.annotation.Nullable;
import java.util.Iterator;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodNode;
import java.util.ListIterator;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import java.util.ArrayList;

public abstract class Transformer
{
    public static ArrayList<Transformer> transformers;
    public final String className;
    
    public Transformer(final String className) {
        Transformer.transformers.add(this);
        this.className = TransformerNames.patchClassName(className);
    }
    
    public static boolean areNodesEqual(final AbstractInsnNode node, final AbstractInsnNode node2) {
        if (node.getClass() == node2.getClass() && node.getOpcode() == node2.getOpcode()) {
            if (node instanceof MethodInsnNode) {
                return ((MethodInsnNode)node).name.equals(((MethodInsnNode)node2).name) && ((MethodInsnNode)node).desc.equals(((MethodInsnNode)node2).desc) && ((MethodInsnNode)node).owner.equals(((MethodInsnNode)node2).owner);
            }
            if (node instanceof VarInsnNode) {
                return ((VarInsnNode)node).var == ((VarInsnNode)node2).var;
            }
            if (node instanceof InsnNode) {
                return true;
            }
            if (node instanceof TypeInsnNode) {
                return ((TypeInsnNode)node).desc.equals(((TypeInsnNode)node2).desc);
            }
            if (node instanceof JumpInsnNode) {
                return ((JumpInsnNode)node).label == ((JumpInsnNode)node2).label;
            }
            if (node instanceof LabelNode) {
                return node == node2;
            }
            if (node instanceof LineNumberNode) {
                return ((LineNumberNode)node).line == ((LineNumberNode)node2).line;
            }
            if (node instanceof FieldInsnNode) {
                return ((FieldInsnNode)node).name.equals(((FieldInsnNode)node2).name) && ((FieldInsnNode)node).desc.equals(((FieldInsnNode)node2).desc) && ((FieldInsnNode)node).owner.equals(((FieldInsnNode)node2).owner);
            }
            if (node instanceof LdcInsnNode) {
                return ((LdcInsnNode)node).cst.equals(((LdcInsnNode)node2).cst);
            }
        }
        return false;
    }
    
    public AbstractInsnNode findNode(final InsnList instructions, final AbstractInsnNode node) {
        for (final AbstractInsnNode insn : instructions) {
            if (areNodesEqual(insn, node)) {
                return insn;
            }
        }
        return null;
    }
    
    public int getIndexOfVar(final MethodNode m, String desc, String signature) {
        desc = this.patchDESC(desc);
        signature = ((signature == null) ? null : this.patchDESC(signature));
        for (final LocalVariableNode local : m.localVariables) {
            if (local.desc.equals(desc) && (signature == null || signature.equals(local.signature))) {
                return local.index;
            }
        }
        return -1;
    }
    
    public int getIndexOfVar(final MethodNode m, final String desc) {
        return this.getIndexOfVar(m, desc, null);
    }
    
    public LabelNode findPreviousLabel(AbstractInsnNode node) {
        while (node.getPrevious() != null) {
            if (node.getPrevious() instanceof LabelNode) {
                return (LabelNode)node.getPrevious();
            }
            node = node.getPrevious();
        }
        return null;
    }
    
    public LabelNode findNextLabel(AbstractInsnNode node) {
        while (node.getNext() != null) {
            if (node.getNext() instanceof LabelNode) {
                return (LabelNode)node.getNext();
            }
            node = node.getNext();
        }
        return null;
    }
    
    public void removeLabel(final InsnList instructions, final AbstractInsnNode node, final int labels) {
        this.replaceLabel(instructions, node, null, labels, false);
    }
    
    public void replaceLabel(final InsnList instructions, final AbstractInsnNode node, @Nullable final ArrayList<AbstractInsnNode> replaceInstructions, final int labels, final boolean keepFirstLabel) {
        this.replaceLabelBefore(instructions, node, replaceInstructions, labels, 0, keepFirstLabel, true);
    }
    
    public void replaceLabelBefore(final InsnList instructions, final AbstractInsnNode node, @Nullable final ArrayList<AbstractInsnNode> replaceInstructions, int labels, final int labelsBefore, final boolean keepFirstLabel, final boolean deleteFrame) {
        ListIterator<AbstractInsnNode> iterator = instructions.iterator();
        LabelNode searchedLabel = null;
        final ArrayList<LabelNode> foundLabels = new ArrayList<LabelNode>();
        while (iterator.hasNext()) {
            final AbstractInsnNode insn = iterator.next();
            if (insn instanceof LabelNode) {
                foundLabels.add((LabelNode)insn);
            }
            if (areNodesEqual(insn, node)) {
                int index = foundLabels.size() - 1;
                index -= labelsBefore;
                if (index >= 0) {
                    searchedLabel = foundLabels.get(index);
                }
                labels += labelsBefore;
                break;
            }
        }
        if (searchedLabel != null) {
            boolean found = false;
            int labelCounter = 0;
            iterator = instructions.iterator();
            while (iterator.hasNext()) {
                final AbstractInsnNode insn2 = iterator.next();
                if (found && insn2 instanceof LabelNode && ++labelCounter >= labels) {
                    if (replaceInstructions != null) {
                        for (int i = 0; i < replaceInstructions.size(); ++i) {
                            instructions.insertBefore(insn2, (AbstractInsnNode)replaceInstructions.get(i));
                        }
                        break;
                    }
                    break;
                }
                else {
                    if (insn2 == searchedLabel) {
                        found = true;
                        if (keepFirstLabel) {
                            continue;
                        }
                    }
                    if (!found || (!deleteFrame && insn2 instanceof FrameNode)) {
                        continue;
                    }
                    instructions.remove(insn2);
                }
            }
        }
        else if (node instanceof LineNumberNode) {
            System.out.println("COULD NOT FIND NODE line=" + ((LineNumberNode)node).line);
        }
    }
    
    public boolean is(final String className) {
        return className.equals(this.className);
    }
    
    public String patchDESC(final String desc) {
        return TransformerNames.patchDESC(desc);
    }
    
    public String patchClassName(final String className) {
        return TransformerNames.patchClassName(className);
    }
    
    public String patchFieldName(final String fieldName) {
        return TransformerNames.patchFieldName(fieldName, this.patchClassName(this.className.replace(".", "/")));
    }
    
    public String patchMethodName(final String methodName, final String desc) {
        return TransformerNames.patchMethodName(methodName, desc, this.patchClassName(this.className.replace(".", "/")));
    }
    
    public abstract void transform(final ClassNode p0);
    
    public MethodNode findMethod(final ClassNode node, String name, String desc) {
        if (TransformerNames.obfuscated) {
            name = this.patchMethodName(name, desc);
            desc = this.patchDESC(desc);
        }
        for (final MethodNode m : node.methods) {
            if (m.name.equals(name) && m.desc.equals(desc)) {
                return m;
            }
        }
        return null;
    }
    
    public FieldNode findField(final ClassNode node, final String name) {
        for (final FieldNode f : node.fields) {
            if (f.name.equals(name)) {
                return f;
            }
        }
        return null;
    }
    
    public void done() {
        if (Transformer.transformers.size() == 0) {
            TransformerNames.emptyLists();
        }
    }
    
    static {
        Transformer.transformers = new ArrayList<Transformer>();
    }
}
