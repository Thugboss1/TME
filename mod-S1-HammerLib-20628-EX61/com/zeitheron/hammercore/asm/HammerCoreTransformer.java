// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.Properties;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import java.util.function.Consumer;
import java.util.Iterator;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.Label;
import java.util.HashMap;
import java.util.Objects;
import org.objectweb.asm.tree.FieldNode;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import java.util.ArrayList;
import org.objectweb.asm.tree.MethodNode;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.io.IOException;
import java.io.File;
import org.objectweb.asm.tree.ClassNode;
import java.util.Map;
import net.minecraft.launchwrapper.IClassTransformer;

public class HammerCoreTransformer implements IClassTransformer
{
    public static final ClassnameMap CLASS_MAPPINGS;
    public static final TransformerSystem asm;
    public static final boolean CFG_ASM_WORLD_ITICKABLE_OVERRIDE;
    final GlASM gl;
    public static final Map<String, String> MC_CLASS_MAP;
    
    public HammerCoreTransformer() {
        this.gl = new GlASM(HammerCoreTransformer.asm);
    }
    
    public static void save(final ClassNode node) {
        File dir = new File("HammerCore", "asm");
        dir = new File(dir, node.name + ".class");
        dir.mkdirs();
        dir.delete();
        try {
            ObjectWebUtils.writeClassToFile(node, dir);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        if (transformedName.startsWith("net.minecraft.") && name.compareTo(transformedName) != 0) {
            HammerCoreTransformer.MC_CLASS_MAP.put(transformedName, name);
        }
        if (transformedName.compareTo("net.minecraft.client.renderer.ChunkRenderContainer") == 0) {
            return this.gl.patchRenderChunkASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        if (transformedName.compareTo("net.minecraft.client.renderer.entity.RenderManager") == 0) {
            return this.gl.patchRenderManagerASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        if (transformedName.compareTo("net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher") == 0) {
            return this.gl.patchTERendererASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        if (transformedName.compareTo("net.minecraft.client.renderer.GlStateManager") == 0) {
            return this.gl.patchGlStateManagerASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        if (transformedName.compareTo("net.minecraft.profiler.Profiler") == 0) {
            return this.gl.patchProfilerASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        if (transformedName.compareTo("net.minecraftforge.client.ForgeHooksClient") == 0) {
            return this.gl.patchForgeHooksASM(name, basicClass, name.compareTo(transformedName) != 0, transformedName);
        }
        return HammerCoreTransformer.asm.transform(name, transformedName, basicClass);
    }
    
    public static Predicate<String> cv(final String c) {
        return s -> c.compareTo(s) == 0;
    }
    
    public static void hook(final BiConsumer<ClassNode, Boolean> handle, final String desc, final Predicate<String> acceptor) {
        HammerCoreTransformer.asm.addHook(new TransformerSystem.iASMHook() {
            @Override
            public void transform(final ClassNode node, final boolean obf) {
                handle.accept(node, obf);
            }
            
            @Override
            public String opName() {
                return desc;
            }
            
            @Override
            public boolean accepts(final String name) {
                return acceptor.test(name);
            }
        });
    }
    
    private MethodNode getMoonPhase(final String name) {
        final MethodNode func_72853_d = new MethodNode(327680);
        func_72853_d.desc = "()I";
        func_72853_d.access = 1;
        func_72853_d.exceptions = new ArrayList();
        func_72853_d.name = name;
        final InsnList list = new InsnList();
        list.add((AbstractInsnNode)new VarInsnNode(25, 0));
        list.add((AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/utils/WorldUtil", "getMoonPhase", "(Lamu;)I", false));
        list.add((AbstractInsnNode)new InsnNode(172));
        func_72853_d.instructions = list;
        return func_72853_d;
    }
    
    public static void toString(final ClassNode classNode, final MethodNode $) {
        final StringBuilder builder = new StringBuilder();
        builder.append("ClassBuilder builder = ObjectWebASM.classBuilder(\"name.to.ur.Cls\");\n\n");
        builder.append("builder.extendsClass(" + JSONObject.quote(classNode.superName).replaceAll("/", ".") + ");\n");
        for (final String implement : classNode.interfaces) {
            builder.append("builder.implementsClass(" + JSONObject.quote(implement).replaceAll("/", ".") + ");\n");
        }
        for (final FieldNode node : classNode.fields) {
            String val = "null";
            if (node.value instanceof String) {
                val = JSONObject.quote(node.value.toString());
            }
            else {
                val = Objects.toString(node.value);
            }
            builder.append("\nbuilder.field(new FieldNode(" + node.access + ", " + JSONObject.quote(node.name) + ", " + JSONObject.quote(node.desc) + ", " + JSONObject.quote(node.signature) + ", " + val + "));");
        }
        builder.append("\n");
        for (final MethodNode node2 : classNode.methods) {
            if ($ != null && node2 != $) {
                continue;
            }
            final Map<Label, String> nodes = new HashMap<Label, String>();
            final String mnodes = "new MethodNode(" + node2.access + ", " + JSONObject.quote(node2.name) + ", " + JSONObject.quote(node2.desc) + ", " + JSONObject.quote(node2.signature) + ", new String" + (node2.exceptions.isEmpty() ? "[0]" : ("[]" + node2.exceptions.toString().replaceAll("[", "{").replaceAll("]", "}"))) + ")";
            builder.append("\nbuilder.method(" + mnodes + ", node ->\n{");
            final Consumer<String> toList = ln -> builder.append("\n\tinsn.add(" + ln + ");");
            builder.append("\n\tInsnList insn = node.instructions;");
            for (final AbstractInsnNode i : node2.instructions.toArray()) {
                if (i instanceof LabelNode) {
                    toString(classNode, i, nodes, toList, ln -> builder.append("\n\t" + ln), true);
                }
            }
            for (final AbstractInsnNode i : node2.instructions.toArray()) {
                toString(classNode, i, nodes, toList, ln -> builder.append("\n\t" + ln), false);
            }
            builder.append("\n});\n");
        }
        builder.append("\nClass<?> generatedClass = builder.buildClass();");
        System.out.println(builder.toString());
    }
    
    public static void toString(final ClassNode classNode, final AbstractInsnNode node, final Map<Label, String> nodes, final Consumer<String> toList, final Consumer<String> append, final boolean prerun) {
        if (node instanceof LabelNode) {
            final Label lbl = ((LabelNode)node).getLabel();
            final String var = nodes.containsKey(lbl) ? nodes.get(lbl) : ("l" + nodes.size());
            if (prerun) {
                append.accept("LabelNode " + var + " = new LabelNode();");
            }
            else {
                toList.accept(var);
            }
            nodes.put(lbl, var);
        }
        else if (node instanceof LineNumberNode) {
            final LineNumberNode nd = (LineNumberNode)node;
            final String var = nodes.get(nd.start.getLabel());
            toList.accept("new LineNumberNode(" + nd.line + ", " + ((var == null) ? "new LabelNode()" : var) + ")");
        }
        else if (node instanceof MethodInsnNode) {
            final MethodInsnNode nd2 = (MethodInsnNode)node;
            toList.accept("new MethodInsnNode(" + opcodeName(nd2.getOpcode()) + ", \"" + nd2.owner + "\", \"" + nd2.name + "\", \"" + nd2.desc + "\")");
        }
        else if (node instanceof VarInsnNode) {
            final VarInsnNode nd3 = (VarInsnNode)node;
            toList.accept("new VarInsnNode(" + opcodeName(nd3.getOpcode()) + ", " + nd3.var + ")");
        }
        else if (node instanceof TypeInsnNode) {
            final TypeInsnNode nd4 = (TypeInsnNode)node;
            toList.accept("new TypeInsnNode(" + opcodeName(nd4.getOpcode()) + ", \"" + nd4.desc + "\")");
        }
        else if (node instanceof LdcInsnNode) {
            final LdcInsnNode nd5 = (LdcInsnNode)node;
            final Object tostr = nd5.cst;
            String str = tostr.toString();
            if (tostr instanceof Type) {
                final Type type = (Type)tostr;
                str = type.toString();
            }
            else if (tostr instanceof String) {
                str = JSONObject.quote(tostr.toString());
            }
            toList.accept("new LdcInsnNode(" + str + ")");
        }
        else if (node instanceof IntInsnNode) {
            final IntInsnNode nd6 = (IntInsnNode)node;
            toList.accept("new IntInsnNode(" + opcodeName(nd6.getOpcode()) + ", " + nd6.operand + ")");
        }
        else if (node instanceof FieldInsnNode) {
            final FieldInsnNode nd7 = (FieldInsnNode)node;
            final String owner = (nd7.owner.compareTo(classNode.name) == 0) ? "builder.cname()" : JSONObject.quote(nd7.owner);
            toList.accept("new FieldInsnNode(" + opcodeName(nd7.getOpcode()) + ", " + owner + ", " + JSONObject.quote(nd7.name) + "," + JSONObject.quote(nd7.desc) + ")");
        }
        else if (node instanceof InsnNode) {
            final InsnNode nd8 = (InsnNode)node;
            toList.accept("new InsnNode(" + opcodeName(nd8.getOpcode()) + ")");
        }
        else if (node instanceof JumpInsnNode) {
            final JumpInsnNode nd9 = (JumpInsnNode)node;
            final String var = nodes.get(nd9.label.getLabel());
            toList.accept("new JumpInsnNode(" + opcodeName(nd9.getOpcode()) + ", " + ((var == null) ? "new LabelNode()" : var) + ")");
        }
        else {
            append.accept("// Failed to parse: " + node.toString() + " @OP " + opcodeName(node.getOpcode()));
        }
    }
    
    public static String opcodeName(final int opcode) {
        for (final Field f : Opcodes.class.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers()) && Integer.TYPE.isAssignableFrom(f.getType())) {
                try {
                    if (f.getInt(null) == opcode) {
                        return "Opcodes." + f.getName();
                    }
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return "0x" + Integer.toHexString(opcode);
    }
    
    public static boolean parsePropertyBool(final Properties props, final String key, final boolean defValue, final String comment) {
        props.setProperty(key + "_comment", comment);
        if (props.getProperty(key) == null) {
            props.setProperty(key, Boolean.toString(defValue));
        }
        final String val = props.getProperty(key);
        try {
            return Boolean.parseBoolean(val);
        }
        catch (final Throwable err) {
            props.setProperty(key, Boolean.toString(defValue));
            return defValue;
        }
    }
    
    static {
        CLASS_MAPPINGS = new ClassnameMap(new String[] { "net/minecraft/entity/Entity", "vg", "net/minecraft/item/ItemStack", "aip", "net/minecraft/client/renderer/block/model/IBakedModel", "cfy", "net/minecraft/entity/EntityLivingBase", "vp", "net/minecraft/inventory/EntityEquipmentSlot", "vl", "net/minecraft/client/renderer/entity/RenderLivingBase", "caa", "net/minecraft/client/model/ModelBase", "bqf", "net/minecraft/util/DamageSource", "ur", "net/minecraft/entity/item/EntityBoat", "afd", "net/minecraft/world/World", "amu", "net/minecraft/util/math/BlockPos", "et", "net/minecraft/util/EnumFacing", "fa", "net/minecraft/entity/player/EntityPlayer", "aed", "net/minecraft/block/state/IBlockState", "awt", "net/minecraft/client/renderer/BufferBuilder", "buk", "net/minecraft/world/IBlockAccess", "amy", "net/minecraft/client/renderer/block/model/BakedQuad", "bvp", "net/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType", "bwc$b" });
        asm = new TransformerSystem();
        final Properties props = new Properties();
        final File asmDir = new File("asm");
        if (!asmDir.isDirectory()) {
            asmDir.mkdirs();
        }
        final File propsXML = new File(asmDir, "hammercore.xml");
        if (propsXML.isFile()) {
            try (final InputStream in = new FileInputStream(propsXML)) {
                props.loadFromXML(in);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        CFG_ASM_WORLD_ITICKABLE_OVERRIDE = parsePropertyBool(props, "World.ITickable.Override", true, "Should HammerCore transform world update method: Enhance ITickable.update method call with TickSlip technology? This is probably incompatible with Sponge.");
        try (final OutputStream out = new FileOutputStream(propsXML)) {
            props.storeToXML(out, "What ASM parts should be active in Hammer Core?");
        }
        catch (final IOException ioe) {
            ioe.printStackTrace();
        }
        hook((node, obf) -> {
            final MethodSignature sig1 = new MethodSignature("renderItem", "func_180454_a", "a", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/IBakedModel;)V");
            final MethodSignature sig2 = new MethodSignature("renderEffect", "func_191966_a", "a", "(Lnet/minecraft/client/renderer/block/model/IBakedModel;)V");
            final MethodSignature sig3 = new MethodSignature("renderItemModel", "func_184394_a", "a", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/IBakedModel;Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;Z)V");
            final MethodSignature sig4 = new MethodSignature("renderItemModelIntoGUI", "func_191962_a", "a", "(Lnet/minecraft/item/ItemStack;IILnet/minecraft/client/renderer/block/model/IBakedModel;)V");
            node.methods.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final MethodNode method = iterator.next();
                if (method.name.equals(sig1.funcName) || method.name.equals(sig1.obfName) || method.name.equals(sig1.srgName)) {
                    if (!method.desc.equals(sig1.funcDesc) && !method.desc.equals(sig1.obfDesc)) {
                        continue;
                    }
                    else {
                        final InsnList insn = method.instructions;
                        final InsnList newInstructions = new InsnList();
                        newInstructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
                        newInstructions.add((AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/utils/ItemColorHelper", "setTargetStackAndHandleRender", "(Lnet/minecraft/item/ItemStack;)V", false));
                        insn.insertBefore(insn.get(0), newInstructions);
                        HammerCoreTransformer.asm.info("Sending instructions to RenderItem for function renderItem");
                    }
                }
            }
            node.methods.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final MethodNode method2 = iterator2.next();
                if (method2.name.equals(sig2.funcName) || method2.name.equals(sig2.obfName) || method2.name.equals(sig2.srgName)) {
                    if (!method2.desc.equals(sig2.funcDesc) && !method2.desc.equals(sig2.obfDesc)) {
                        continue;
                    }
                    else {
                        final InsnList insn2 = method2.instructions;
                        boolean worked = false;
                        for (int i = 0; i < insn2.size(); ++i) {
                            final AbstractInsnNode n = insn2.get(i);
                            if (n.getOpcode() == 18 && ((LdcInsnNode)n).cst.equals(-8372020)) {
                                insn2.insert(n, (AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/utils/ItemColorHelper", "getCustomColor", "(I)I", false));
                                worked = true;
                            }
                        }
                        if (worked) {
                            HammerCoreTransformer.asm.info("Sending instructions to RenderItem for function renderEffect");
                        }
                        else {
                            continue;
                        }
                    }
                }
            }
            node.methods.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final MethodNode method3 = iterator3.next();
                if (!method3.desc.equals("(Laip;Lcfy;Lbwc$b;Z)V") || !method3.name.equals("a")) {
                    if (method3.name.equals(sig3.funcName) || method3.name.equals(sig3.obfName) || method3.name.equals(sig3.srgName)) {
                        if (!method3.desc.equals(sig3.funcDesc) && !method3.desc.equals(sig3.obfDesc)) {
                            continue;
                        }
                    }
                    else {
                        continue;
                    }
                }
                final MethodSignature sigRet = new MethodSignature("renderItemModel", "func_184394_a", "a", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/IBakedModel;Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;)V");
                final String desc = method3.desc.equals(sig3.obfDesc) ? sigRet.obfDesc : sigRet.funcDesc;
                final InsnList insn3 = method3.instructions;
                final InsnList newInstructions2 = new InsnList();
                newInstructions2.add((AbstractInsnNode)new VarInsnNode(25, 1));
                newInstructions2.add((AbstractInsnNode)new VarInsnNode(25, 2));
                newInstructions2.add((AbstractInsnNode)new VarInsnNode(25, 3));
                newInstructions2.add((AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/utils/ItemColorHelper", "renderItemModel", desc, false));
                insn3.insert(newInstructions2);
                HammerCoreTransformer.asm.info("Sending instructions to RenderItem for function renderItemModel");
            }
            node.methods.iterator();
            final Iterator iterator4;
            while (iterator4.hasNext()) {
                final MethodNode method4 = iterator4.next();
                if (method4.name.equals(sig4.funcName) || method4.name.equals(sig4.obfName) || method4.name.equals(sig4.srgName)) {
                    if (!method4.desc.equals(sig4.funcDesc) && !method4.desc.equals(sig4.obfDesc)) {
                        continue;
                    }
                    else {
                        final InsnList insn4 = method4.instructions;
                        final InsnList newInstructions3 = new InsnList();
                        newInstructions3.add((AbstractInsnNode)new VarInsnNode(25, 1));
                        newInstructions3.add((AbstractInsnNode)new VarInsnNode(21, 2));
                        newInstructions3.add((AbstractInsnNode)new VarInsnNode(21, 3));
                        newInstructions3.add((AbstractInsnNode)new VarInsnNode(25, 4));
                        newInstructions3.add((AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/utils/ItemColorHelper", "renderItemModelIntoGUIPre", method4.desc, false));
                        insn4.insert(newInstructions3);
                        final InsnList newInstructions4 = new InsnList();
                        newInstructions4.add((AbstractInsnNode)new VarInsnNode(25, 1));
                        newInstructions4.add((AbstractInsnNode)new VarInsnNode(21, 2));
                        newInstructions4.add((AbstractInsnNode)new VarInsnNode(21, 3));
                        newInstructions4.add((AbstractInsnNode)new VarInsnNode(25, 4));
                        newInstructions4.add((AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/utils/ItemColorHelper", "renderItemModelIntoGUIPost", method4.desc, false));
                        insn4.insertBefore(insn4.getLast(), newInstructions4);
                        HammerCoreTransformer.asm.info("Sending instructions to RenderItem for function renderItemModelIntoGUI");
                    }
                }
            }
            return;
        }, "Coloring Item Glint...", cv("net.minecraft.client.renderer.RenderItem"));
        hook((node, obf) -> {
            for (int j = 0; j < node.methods.size(); ++j) {
                final MethodNode mn = node.methods.get(j);
                if (mn.name.equalsIgnoreCase("renderMainMenu")) {
                    final InsnList list = mn.instructions;
                    final AbstractInsnNode n2 = list.get(list.size() - 2);
                    list.insertBefore(n2, (AbstractInsnNode)new MethodInsnNode(184, "com/zeitheron/hammercore/client/witty/SplashTextHelper", "handle", "(Ljava/lang/String;)Ljava/lang/String;", false));
                }
            }
            return;
        }, "Patching ForgeHooksClient", cv("net.minecraftforge.client.ForgeHooksClient"));
        hook((node, obf) -> {
            final MethodSignature onItemUseFinish = new MethodSignature("onItemUseFinish", "func_71036_o", "v", "()V");
            for (int k = 0; k < node.methods.size(); ++k) {
                final MethodNode mn2 = node.methods.get(k);
                if (onItemUseFinish.isThisMethod(mn2)) {
                    final InsnList l = new InsnList();
                    l.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    new MethodInsnNode(184, "com/zeitheron/hammercore/asm/hooks/EntityHooks", "onItemUseFinish", "(L" + node.name + ";)V", false);
                    final MethodInsnNode methodInsnNode;
                    final Object o;
                    ((InsnList)o).add((AbstractInsnNode)methodInsnNode);
                    mn2.instructions.insert(l);
                    HammerCoreTransformer.asm.info("Modified method 'onItemUseFinish': added event call.");
                }
            }
            return;
        }, "Patching EntityLivingBase", cv("net.minecraft.entity.EntityLivingBase"));
        hook((node, obf) -> {
            node.methods.iterator();
            final Iterator iterator5;
            while (iterator5.hasNext()) {
                final MethodNode mn3 = iterator5.next();
                if ((mn3.name.equals("postRenderBlocks") || mn3.name.equals("func_178584_a") || mn3.name.equals("a")) && mn3.desc.startsWith("(L") && mn3.desc.contains(";FFFL") && mn3.desc.endsWith(";)V")) {
                    final InsnList insns = new InsnList();
                    insns.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    insns.add((AbstractInsnNode)new VarInsnNode(25, 1));
                    insns.add((AbstractInsnNode)new VarInsnNode(23, 2));
                    insns.add((AbstractInsnNode)new VarInsnNode(23, 3));
                    insns.add((AbstractInsnNode)new VarInsnNode(23, 4));
                    insns.add((AbstractInsnNode)new VarInsnNode(25, 5));
                    insns.add((AbstractInsnNode)new VarInsnNode(25, 6));
                    new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "postRenderChunk", mn3.desc.replaceFirst("[(L]", "(L" + node.name + ";"), false);
                    final MethodInsnNode methodInsnNode2;
                    final Object o2;
                    ((InsnList)o2).add((AbstractInsnNode)methodInsnNode2);
                    mn3.instructions.insert(insns);
                    HammerCoreTransformer.asm.info("Modified method 'postRenderChunk': added event call.");
                }
            }
            return;
        }, "Patching RenderChunk", cv("net.minecraft.client.renderer.chunk.RenderChunk"));
        hook((node, obf) -> {
            final MethodSignature atk = new MethodSignature("attackEntityFrom", "func_70097_a", "a", "(Lnet/minecraft/util/DamageSource;F)Z", "(Lur;F)Z");
            node.methods.iterator();
            final Iterator iterator6;
            while (iterator6.hasNext()) {
                final MethodNode mn4 = iterator6.next();
                if (atk.isThisMethod(mn4)) {
                    final InsnList insns2 = new InsnList();
                    insns2.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    insns2.add((AbstractInsnNode)new VarInsnNode(25, 1));
                    insns2.add((AbstractInsnNode)new VarInsnNode(23, 2));
                    new(org.objectweb.asm.tree.MethodInsnNode.class)();
                    new StringBuilder().append("(");
                    String string;
                    if (obf) {
                        string = "Lacl;Lur;";
                    }
                    else {
                        string = "L" + node.name + ";Lnet/minecraft/util/DamageSource;";
                    }
                    final int n4;
                    final String s;
                    final String s2;
                    final StringBuilder sb;
                    new MethodInsnNode(n4, s, s2, sb.append(string).append("F)Z").toString(), false);
                    final AbstractInsnNode abstractInsnNode;
                    final InsnList list2;
                    list2.add(abstractInsnNode);
                    final LabelNode n3 = new LabelNode();
                    insns2.add((AbstractInsnNode)new JumpInsnNode(153, n3));
                    insns2.add((AbstractInsnNode)new InsnNode(3));
                    insns2.add((AbstractInsnNode)new InsnNode(172));
                    insns2.add((AbstractInsnNode)n3);
                    mn4.instructions.insert(insns2);
                    HammerCoreTransformer.asm.info("Modified method 'attackEntityFrom': added event call.");
                }
            }
            return;
        }, "Patching EntityItem", cv("net.minecraft.entity.item.EntityItem"));
        hook((node, obf) -> {
            final String itickableDeobf = "net/minecraft/util/ITickable";
            final String itickableObf = "nx";
            node.methods.iterator();
            final Iterator iterator7;
            while (iterator7.hasNext()) {
                final MethodNode mn5 = iterator7.next();
                final InsnList insns3 = mn5.instructions;
                for (int m = 0; m < insns3.size(); ++m) {
                    final AbstractInsnNode inode = insns3.get(m);
                    if (inode instanceof MethodInsnNode) {
                        final MethodInsnNode min = (MethodInsnNode)inode;
                        if (min.owner.compareTo(itickableDeobf) == 0 || min.owner.compareTo(itickableObf) == 0) {
                            if (HammerCoreTransformer.CFG_ASM_WORLD_ITICKABLE_OVERRIDE) {
                                new MethodInsnNode(184, "com/zeitheron/hammercore/asm/McHooks", "tickTile", "(L" + (obf ? itickableObf : itickableDeobf) + ";)V", false);
                                final MethodInsnNode methodInsnNode3;
                                final Object o3;
                                final AbstractInsnNode abstractInsnNode2;
                                ((InsnList)o3).set(abstractInsnNode2, (AbstractInsnNode)methodInsnNode3);
                                HammerCoreTransformer.asm.info("Modified method '" + mn5.name + "', replaced " + min.owner + "." + min.name + min.desc + " with HC call.");
                            }
                            else {
                                HammerCoreTransformer.asm.info("NOT modified method '" + mn5.name + "', replaced " + min.owner + "." + min.name + min.desc + " with HC call. (disabled in hc-asm.xml)");
                            }
                        }
                    }
                }
            }
            return;
        }, "Patching World", cv("net.minecraft.world.World"));
        MC_CLASS_MAP = new HashMap<String, String>();
    }
    
    public static class MethodSignature
    {
        String funcName;
        String srgName;
        String obfName;
        String funcDesc;
        String obfDesc;
        
        public MethodSignature(final String funcName, final String srgName, final String obfName, final String funcDesc, final String obfDesc) {
            this.funcName = funcName;
            this.srgName = srgName;
            this.obfName = obfName;
            this.funcDesc = funcDesc;
            this.obfDesc = obfDesc;
        }
        
        public MethodSignature(final String funcName, final String srgName, final String obfName, final String funcDesc) {
            this.funcName = funcName;
            this.srgName = srgName;
            this.obfName = obfName;
            this.funcDesc = funcDesc;
            this.obfDesc = obfuscate(funcDesc);
        }
        
        @Override
        public String toString() {
            return "Names [" + this.funcName + ", " + this.srgName + ", " + this.obfName + "] Descriptor " + this.funcDesc + " / " + this.obfDesc;
        }
        
        private static String obfuscate(String desc) {
            for (final String s : ((HashMap<String, V>)HammerCoreTransformer.CLASS_MAPPINGS).keySet()) {
                if (!desc.contains(s)) {
                    continue;
                }
                desc = desc.replaceAll(s, ((HashMap<K, String>)HammerCoreTransformer.CLASS_MAPPINGS).get(s));
            }
            return desc;
        }
        
        public boolean isThisDesc(final String desc) {
            return this.obfDesc.compareTo(desc) == 0 || this.funcDesc.compareTo(desc) == 0;
        }
        
        public boolean isThisMethod(final MethodNode node) {
            return (node.name.equals(this.funcName) || node.name.equals(this.obfName) || node.name.equals(this.srgName)) && (node.desc.equals(this.funcDesc) || node.desc.equals(this.obfDesc));
        }
    }
}
