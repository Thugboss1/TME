// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core.transformer;

import java.util.Iterator;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.ClassNode;

public class ModelRendererTransformer extends ClassNodeTransformer
{
    @Override
    public byte[] transform(final String name, final String transformedName, final byte[] basicClass) {
        this.className = "net.minecraft.client.model.ModelRenderer";
        return super.transform(name, transformedName, basicClass);
    }
    
    @Override
    protected void transformNode(final ClassNode classNode, final boolean isObfuscated) {
        final String modelBaseClass = isObfuscated ? "bqf" : "net/minecraft/client/model/ModelBase";
        final String methodNameInit = "<init>";
        final String methodDescInit = String.format("(L%s;Ljava/lang/String;)V", modelBaseClass);
        boolean methodInitTranformed = false;
        final String methodNameRender = isObfuscated ? "a" : "render";
        final String methodDescRender = "(F)V";
        boolean methodRenderTransformed = false;
        final String methodNameRenderWithRotation = isObfuscated ? "b" : "renderWithRotation";
        final String methodDescRenderWithRotation = "(F)V";
        boolean methodRenderWithRotationTransformed = false;
        classNode.interfaces.add("xaero/common/core/IXaeroMinimapModelRenderer");
        classNode.fields.add(new FieldNode(2, "xaero_model", "Lnet/minecraft/client/model/ModelBase;", (String)null, (Object)null));
        this.addGetter(classNode, "xaero_model", "Lnet/minecraft/client/model/ModelBase;");
        for (final MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals(methodNameInit) && methodNode.desc.equals(methodDescInit)) {
                final InsnList instructions = methodNode.instructions;
                final InsnList patchList = new InsnList();
                patchList.add((AbstractInsnNode)new VarInsnNode(25, 0));
                patchList.add((AbstractInsnNode)new VarInsnNode(25, 1));
                patchList.add((AbstractInsnNode)new FieldInsnNode(181, classNode.name, "xaero_model", "Lnet/minecraft/client/model/ModelBase;"));
                for (int i = 0; i < instructions.size(); ++i) {
                    final AbstractInsnNode insn = instructions.get(i);
                    if (insn.getOpcode() == 177) {
                        instructions.insertBefore(insn, patchList);
                    }
                }
                methodInitTranformed = true;
            }
            else if (methodNode.name.equals(methodNameRender) && methodNode.desc.equals(methodDescRender)) {
                final InsnList instructions = methodNode.instructions;
                final InsnList patchList = new InsnList();
                patchList.add((AbstractInsnNode)new VarInsnNode(25, 0));
                patchList.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "onEntityIconsModelPartRenderDetection", "(Lnet/minecraft/client/model/ModelRenderer;)V", false));
                instructions.insert(instructions.get(0), patchList);
                methodRenderTransformed = true;
            }
            else if (methodNode.name.equals(methodNameRenderWithRotation) && methodNode.desc.equals(methodDescRenderWithRotation)) {
                final InsnList instructions = methodNode.instructions;
                final InsnList patchList = new InsnList();
                patchList.add((AbstractInsnNode)new VarInsnNode(25, 0));
                patchList.add((AbstractInsnNode)new MethodInsnNode(184, "xaero/common/core/XaeroMinimapCore", "onEntityIconsModelPartRenderDetection", "(Lnet/minecraft/client/model/ModelRenderer;)V", false));
                instructions.insert(instructions.get(0), patchList);
                methodRenderWithRotationTransformed = true;
            }
            if (methodInitTranformed && methodRenderTransformed && methodRenderWithRotationTransformed) {
                break;
            }
        }
        System.out.println();
    }
}
