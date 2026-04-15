// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

public class TransformerUpdateElytra extends Transformer
{
    private static final String CLASS = "net.minecraft.entity.EntityLivingBase";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("net.minecraft.entity.EntityLivingBase");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode update = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/entity/EntityLivingBase", "func_184616_r", Type.VOID_TYPE, new Type[0]), "()V");
            final int con = TransformUtil.findFirstInstanceOfOpcode(update, 0, 3);
            final int ret = TransformUtil.findFirstInstanceOfOpcode(update, con, 54);
            if (con != -1 && ret != -1 && ret == con + 1) {
                final AbstractInsnNode insertAfter = update.instructions.get(ret);
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(54, 1));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "updateElytraFlag", "(Lnet/minecraft/entity/EntityLivingBase;Z)Z", false));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(21, 1));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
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
