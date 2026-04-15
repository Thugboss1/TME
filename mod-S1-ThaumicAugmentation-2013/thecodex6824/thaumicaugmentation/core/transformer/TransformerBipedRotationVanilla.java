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

public class TransformerBipedRotationVanilla extends Transformer
{
    private static final String CLASS = "net.minecraft.client.model.ModelBiped";
    
    @Override
    public boolean needToComputeFrames() {
        return true;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("net.minecraft.client.model.ModelBiped");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode rot = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/client/model/ModelBiped", "func_78087_a", Type.VOID_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.FLOAT_TYPE, Type.getType("Lnet/minecraft/entity/Entity;")), "(FFFFFFLnet/minecraft/entity/Entity;)V");
            int ret = TransformUtil.findLastInstanceOfMethodCall(rot, rot.instructions.size(), TransformUtil.remapMethodName("net/minecraft/util/math/MathHelper", "func_76134_b", Type.FLOAT_TYPE, Type.FLOAT_TYPE), "(F)F", "net/minecraft/util/math/MathHelper");
            ret = TransformUtil.findLastInstanceOfMethodCall(rot, ret, TransformUtil.remapMethodName("net/minecraft/util/math/MathHelper", "func_76134_b", Type.FLOAT_TYPE, Type.FLOAT_TYPE), "(F)F", "net/minecraft/util/math/MathHelper");
            if (ret != -1) {
                AbstractInsnNode insertAfter = rot.instructions.get(ret).getPrevious();
                rot.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "correctRotationPoints", "(Lnet/minecraft/client/model/ModelBiped;)V", false));
                rot.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                for (ret = 0; (ret = TransformUtil.findFirstInstanceOfOpcode(rot, ret, 177)) != -1; ret += 4) {
                    insertAfter = rot.instructions.get(ret).getPrevious();
                    rot.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "handleBipedRotation", "(Lnet/minecraft/client/model/ModelBiped;Lnet/minecraft/entity/Entity;)V", false));
                    rot.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 7));
                    rot.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                }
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
