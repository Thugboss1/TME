// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

public class TransformerRenderEntities extends Transformer
{
    private static final String CLASS = "net.minecraft.client.renderer.RenderGlobal";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("net.minecraft.client.renderer.RenderGlobal");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode render = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/client/renderer/RenderGlobal", "func_180446_a", Type.VOID_TYPE, Type.getType("Lnet/minecraft/entity/Entity;"), Type.getType("Lnet/minecraft/client/renderer/culling/ICamera;"), Type.FLOAT_TYPE), "(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/renderer/culling/ICamera;F)V");
            final int call = TransformUtil.findLastInstanceOfMethodCall(render, render.instructions.size(), TransformUtil.remapMethodName("net/minecraft/client/renderer/RenderGlobal", "func_180443_s", Type.VOID_TYPE, new Type[0]), "()V", "net/minecraft/client/renderer/RenderGlobal");
            if (call != -1) {
                final AbstractInsnNode insertAfter = render.instructions.get(call).getPrevious();
                render.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "onRenderEntities", "(I)V", false));
                render.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(21, 4));
                return true;
            }
            throw new TransformerException("Could not locate required instructions");
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
