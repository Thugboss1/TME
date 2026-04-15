// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.asm;

import com.rwtema.extrautils2.utils.Lang;
import org.objectweb.asm.tree.AbstractInsnNode;
import java.util.Iterator;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import java.util.ArrayList;
import net.minecraft.launchwrapper.IClassTransformer;

public class LangGetterTransformer implements IClassTransformer
{
    static String LANG_CLASS;
    boolean initLoading;
    String LANG_TYPE;
    ArrayList<String> translating;
    
    public LangGetterTransformer() {
        this.initLoading = false;
        this.LANG_TYPE = LangGetterTransformer.LANG_CLASS.replace('.', '/');
        this.translating = null;
    }
    
    public byte[] transform(final String s, final String s2, final byte[] bytes) {
        if (CoreXU2.runtimeDeobfuscationEnabled) {
            return bytes;
        }
        if (!s2.startsWith("com.rwtema.extrautils2")) {
            return bytes;
        }
        if (LangGetterTransformer.LANG_CLASS.equals(s2)) {
            return bytes;
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader classReader = new ClassReader(bytes);
        classReader.accept((ClassVisitor)classNode, 0);
        for (final MethodNode method : classNode.methods) {
            final AbstractInsnNode[] nodes = method.instructions.toArray();
            for (int i = 0; i < nodes.length; ++i) {
                final AbstractInsnNode node = nodes[i];
                if (i > 0 && node.getOpcode() == 184) {
                    final MethodInsnNode node2 = (MethodInsnNode)node;
                    if (this.LANG_TYPE.equals(node2.owner)) {
                        if ("translate".equals(node2.name) && "(Ljava/lang/String;)Ljava/lang/String;".equals(node2.desc)) {
                            final AbstractInsnNode node3 = nodes[i - 1];
                            if (node3.getOpcode() == 18) {
                                final LdcInsnNode ldc = (LdcInsnNode)node3;
                                if (ldc.cst instanceof String) {
                                    this.addTranslate((String)ldc.cst);
                                }
                            }
                        }
                        if (("translateArgs".equals(node2.name) && "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;".equals(node2.desc)) || ("chat".equals(node2.name) && "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/util/text/TextComponentTranslation;".equals(node2.desc))) {
                            int j = i - 1;
                            while (j >= 2) {
                                if (nodes[j].getType() == 15) {
                                    break;
                                }
                                if (nodes[j].getOpcode() == 189) {
                                    if (nodes[j - 2].getOpcode() == 18) {
                                        final LdcInsnNode node4 = (LdcInsnNode)nodes[j - 2];
                                        if (node4.cst instanceof String) {
                                            this.addTranslate((String)node4.cst);
                                        }
                                        break;
                                    }
                                    break;
                                }
                                else {
                                    --j;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bytes;
    }
    
    protected void addTranslate(final String cst) {
        final ArrayList<String> list = this.translating;
        if (list != null) {
            list.add(cst);
        }
        else {
            final ArrayList<String> strings = new ArrayList<String>();
            strings.add(cst);
            this.translating = strings;
            Lang.init();
            this.translating = null;
            for (final String string : strings) {
                Lang.translate(string);
            }
        }
    }
    
    static {
        LangGetterTransformer.LANG_CLASS = "com.rwtema.extrautils2.utils.Lang";
    }
}
