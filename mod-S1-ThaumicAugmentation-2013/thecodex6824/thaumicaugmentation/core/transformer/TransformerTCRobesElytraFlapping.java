// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

public class TransformerTCRobesElytraFlapping extends Transformer
{
    private static final String CLASS = "thaumcraft.client.renderers.models.gear.ModelRobe";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("thaumcraft.client.renderers.models.gear.ModelRobe");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode render = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("thaumcraft/client/renderers/models/gear/ModelRobe", "func_78088_a", Type.VOID_TYPE, Type.getType("Lnet/minecraft/entity/Entity;"), Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE), "(Lnet/minecraft/entity/Entity;FFFFFF)V");
            final int offset = TransformUtil.findFirstInstanceOfMethodCall(render, 0, "min", "(FF)F", "java/lang/Math");
            if (offset != -1) {
                final AbstractInsnNode insertAfter = render.instructions.get(offset);
                render.instructions.insert(insertAfter, (AbstractInsnNode)new InsnNode(110));
                render.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "getRobeRotationDivisor", "(Lnet/minecraft/entity/Entity;)F", false));
                render.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 1));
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
