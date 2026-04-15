// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.coremod;

import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.tree.LineNumberNode;
import java.util.List;
import java.util.ArrayList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.Type;
import net.minecraft.util.ResourceLocation;
import java.util.ListIterator;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.Opcodes;
import net.minecraft.launchwrapper.IClassTransformer;

public class ClsTransformer implements IClassTransformer, Opcodes
{
    public static final Logger LOG;
    private static final String OWNER_MAIN_SPLASH_RENDERER;
    private static final String OWNER_ASM_CALLBACKS;
    private static final String MC_FONT_RENDERER = "net.minecraft.client.gui.FontRenderer";
    private static String fontRendererUnderlineName;
    private static String fontRendererStrikethroughName;
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (name.equals("net.minecraftforge.fml.client.SplashProgress")) {
            return transformSplashProgress(basicClass);
        }
        if (name.equals("net.minecraftforge.fml.client.SplashProgress$Texture")) {
            return transformSplashProgress_Texture(basicClass);
        }
        if (name.startsWith("net.minecraftforge.fml.client.SplashProgress$")) {
            return transformSplashProgress_3(basicClass);
        }
        if (name.equals("alexiil.mc.mod.load.render.MainSplashRenderer")) {
            return transformMainSplashRenderer(basicClass);
        }
        if (name.equals("alexiil.mc.mod.load.render.FontRendererSeparate")) {
            return transformFontRendererSeparate(basicClass);
        }
        if (transformedName.equals("net.minecraft.client.gui.FontRenderer")) {
            return transformFontRenderer(basicClass);
        }
        return basicClass;
    }
    
    private static byte[] transformSplashProgress(final byte[] before) {
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        for (final FieldNode f : classNode.fields) {
            if (f.name.equals("logoTexture")) {
                f.access = 9;
            }
        }
        for (final MethodNode m : classNode.methods) {
            if (m.name.equals("finish")) {
                final InsnList list = new InsnList();
                final String owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                final String name = "finish";
                final String desc = "()V";
                list.add((AbstractInsnNode)new MethodInsnNode(184, owner, name, desc, false));
                AbstractInsnNode from = null;
                for (final AbstractInsnNode node : m.instructions) {
                    if (node instanceof MethodInsnNode) {
                        final MethodInsnNode method = (MethodInsnNode)node;
                        if (method.name.equals("checkThreadState")) {
                            from = node;
                            break;
                        }
                        continue;
                    }
                }
                m.instructions.insert(from, list);
            }
            else if (m.name.equals("pause")) {
                final InsnList list = new InsnList();
                list.add((AbstractInsnNode)new LdcInsnNode((Object)1));
                final String owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                final String name = "pause";
                final String desc = "Z";
                list.add((AbstractInsnNode)new FieldInsnNode(179, owner, name, desc));
                m.instructions.insert(list);
            }
            else {
                if (!m.name.equals("resume")) {
                    continue;
                }
                final InsnList list = new InsnList();
                list.add((AbstractInsnNode)new LdcInsnNode((Object)0));
                final String owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                final String name = "pause";
                final String desc = "Z";
                list.add((AbstractInsnNode)new FieldInsnNode(179, owner, name, desc));
                m.instructions.insert(list);
            }
        }
        changeLineNumbers(classNode);
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static byte[] transformSplashProgress_3(final byte[] before) {
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        final String desc_resource_location = Type.getDescriptor((Class)ResourceLocation.class);
        for (final MethodNode m : classNode.methods) {
            if (m.name.equals("run")) {
                final ListIterator<AbstractInsnNode> iter = m.instructions.iterator();
                boolean found = false;
                while (iter.hasNext()) {
                    final AbstractInsnNode node = iter.next();
                    if (found) {
                        iter.remove();
                    }
                    else {
                        if (!(node instanceof MethodInsnNode)) {
                            continue;
                        }
                        final MethodInsnNode method = (MethodInsnNode)node;
                        if (!method.name.equals("glDisable")) {
                            continue;
                        }
                        found = true;
                    }
                }
                String owner = "net/minecraftforge/fml/client/SplashProgress";
                String name = "logoTexture";
                String desc = "Lnet/minecraftforge/fml/client/SplashProgress$Texture;";
                m.instructions.add((AbstractInsnNode)new FieldInsnNode(178, owner, name, desc));
                owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                name = "mojangLogoTex";
                m.instructions.add((AbstractInsnNode)new FieldInsnNode(179, owner, name, desc));
                m.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
                owner = classNode.name;
                name = "val$fontLoc";
                desc = desc_resource_location;
                m.instructions.add((AbstractInsnNode)new FieldInsnNode(180, owner, name, desc));
                owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                name = "fontLoc";
                desc = desc_resource_location;
                m.instructions.add((AbstractInsnNode)new FieldInsnNode(179, owner, name, desc));
                owner = ClsTransformer.OWNER_MAIN_SPLASH_RENDERER;
                name = "run";
                desc = "()V";
                m.instructions.add((AbstractInsnNode)new MethodInsnNode(184, owner, name, desc, false));
                m.instructions.add((AbstractInsnNode)new InsnNode(177));
                m.tryCatchBlocks.clear();
            }
        }
        changeLineNumbers(classNode);
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static byte[] transformSplashProgress_Texture(final byte[] before) {
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        classNode.access = 1;
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static byte[] transformMainSplashRenderer(final byte[] before) {
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        final String nameTexture = "net/minecraftforge/fml/client/SplashProgress$Texture";
        final String descTexture = "L" + nameTexture + ";";
        for (final FieldNode field : classNode.fields) {
            if (field.desc.contains("DummyTexture")) {
                field.desc = descTexture;
            }
        }
        for (final MethodNode method : classNode.methods) {
            for (final AbstractInsnNode node : method.instructions) {
                if (node instanceof FieldInsnNode) {
                    final FieldInsnNode fld = (FieldInsnNode)node;
                    if (!fld.desc.contains("DummyTexture")) {
                        continue;
                    }
                    fld.desc = descTexture;
                }
                else {
                    if (!(node instanceof MethodInsnNode)) {
                        continue;
                    }
                    final MethodInsnNode m = (MethodInsnNode)node;
                    if (!m.owner.contains("DummyTexture")) {
                        continue;
                    }
                    m.owner = nameTexture;
                }
            }
        }
        changeLineNumbers(classNode);
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static byte[] transformFontRendererSeparate(final byte[] before) {
        ClsTransformer.LOG.info("Transforming CLS.FontRendererSeparate");
        if (ClsTransformer.fontRendererStrikethroughName.contains("ClsWentWrong")) {
            ClsTransformer.LOG.warn("Transformed before minecraft's FontRenderer!");
            ClsTransformer.LOG.warn(" (force-loading FontRenderer)");
            try {
                final Class<?> cls = Class.forName("net.minecraft.client.gui.FontRenderer");
                if (cls == null) {
                    throw new IllegalStateException("net.minecraft.client.gui.FontRenderer");
                }
                ClsTransformer.LOG.info("Loaded " + cls);
            }
            catch (final ClassNotFoundException e) {
                throw new Error(e);
            }
        }
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        for (final MethodNode m : classNode.methods) {
            for (final AbstractInsnNode i : m.instructions) {
                if (i instanceof FieldInsnNode) {
                    final FieldInsnNode fn = (FieldInsnNode)i;
                    if ("__cls__replaced__underline".equals(fn.name)) {
                        fn.name = ClsTransformer.fontRendererUnderlineName;
                    }
                    else {
                        if (!"__cls__replaced__strikethrough".equals(fn.name)) {
                            continue;
                        }
                        fn.name = ClsTransformer.fontRendererStrikethroughName;
                    }
                }
            }
        }
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static byte[] transformFontRenderer(final byte[] before) {
        ClsTransformer.LOG.info("Transforming Minecraft.FontRenderer");
        final ClassNode classNode = new ClassNode();
        final ClassReader reader = new ClassReader(before);
        reader.accept((ClassVisitor)classNode, 0);
        final List<FieldNode> fields = classNode.fields;
        final List<FieldNode> boolFields = new ArrayList<FieldNode>();
        for (final FieldNode n : fields) {
            if ("Z".equals(n.desc) && (n.access & 0x8) == 0x0) {
                boolFields.add(n);
            }
        }
        final FieldNode fldUnderline = boolFields.get(5);
        final FieldNode fldStrike = boolFields.get(6);
        ClsTransformer.fontRendererUnderlineName = fldUnderline.name;
        ClsTransformer.fontRendererStrikethroughName = fldStrike.name;
        if ((fldUnderline.access & 0x1) == 0x0) {
            final FieldNode fieldNode = fldUnderline;
            fieldNode.access &= 0xFFFFFFFD;
            final FieldNode fieldNode2 = fldUnderline;
            fieldNode2.access |= 0x4;
        }
        if ((fldStrike.access & 0x1) == 0x0) {
            final FieldNode fieldNode3 = fldStrike;
            fieldNode3.access &= 0xFFFFFFFD;
            final FieldNode fieldNode4 = fldStrike;
            fieldNode4.access |= 0x4;
        }
        final ClassWriter cw = new ClassWriter(3);
        classNode.accept((ClassVisitor)cw);
        return cw.toByteArray();
    }
    
    private static void changeLineNumbers(final ClassNode node) {
    }
    
    private static void changeLineNumbers(final MethodNode m) {
        for (final AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LineNumberNode) {
                final LineNumberNode lineNumberNode;
                final LineNumberNode ln = lineNumberNode = (LineNumberNode)insn;
                lineNumberNode.line += 10000;
            }
        }
    }
    
    protected static void showMethod(final MethodNode m, final int from) {
        ClsTransformer.LOG.info("Showing Method...");
        for (int i = from; i < m.instructions.size(); ++i) {
            ClsTransformer.LOG.info("  -" + getInsn(m.instructions.get(i)));
        }
    }
    
    protected static MethodNode getMethod(final ClassNode node, final String name) {
        for (final MethodNode m : node.methods) {
            if (m.name.equals(name)) {
                return m;
            }
        }
        return null;
    }
    
    protected static String getInsn(final AbstractInsnNode ins) {
        if (ins instanceof MethodInsnNode) {
            final MethodInsnNode n = (MethodInsnNode)ins;
            return n.owner + "," + n.name + "," + n.desc;
        }
        if (ins instanceof FieldInsnNode) {
            final FieldInsnNode n2 = (FieldInsnNode)ins;
            return n2.owner + "," + n2.name + "," + n2.desc;
        }
        if (ins instanceof VarInsnNode) {
            final VarInsnNode n3 = (VarInsnNode)ins;
            return n3.getOpcode() + " " + n3.var;
        }
        return ins.getOpcode() + ":" + ins.getClass().getSimpleName();
    }
    
    static {
        LOG = LogManager.getLogger("cls.transform");
        ClsTransformer.fontRendererUnderlineName = "ClsWentWrong_Underline";
        ClsTransformer.fontRendererStrikethroughName = "ClsWentWrong_Strikethrough";
        OWNER_MAIN_SPLASH_RENDERER = "alexiil/mc/mod/load/render/MainSplashRenderer";
        OWNER_ASM_CALLBACKS = "alexiil/mc/mod/load/coremod/Callbacks";
    }
}
