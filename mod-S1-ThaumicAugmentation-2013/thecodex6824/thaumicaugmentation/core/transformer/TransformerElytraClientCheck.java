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

public class TransformerElytraClientCheck extends Transformer
{
    private static final String CLASS = "net.minecraft.client.entity.EntityPlayerSP";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("net.minecraft.client.entity.EntityPlayerSP");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            MethodNode livingUpdate = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/client/entity/EntityPlayerSP", "func_70636_d", Type.VOID_TYPE, new Type[0]), "()V");
            int ret = TransformUtil.findFirstInstanceOfMethodCall(livingUpdate, 0, TransformUtil.remapMethodName("net/minecraft/client/entity/EntityPlayerSP", "func_184582_a", Type.getType("Lnet/minecraft/item/ItemStack;"), Type.getType("Lnet/minecraft/inventory/EntityEquipmentSlot;")), "(Lnet/minecraft/inventory/EntityEquipmentSlot;)Lnet/minecraft/item/ItemStack;", "net/minecraft/client/entity/EntityPlayerSP");
            if (ret != -1) {
                final AbstractInsnNode insertAfter = livingUpdate.instructions.get(ret).getNext();
                livingUpdate.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "checkElytra", "(Lnet/minecraft/client/entity/EntityPlayerSP;)V", false));
                livingUpdate.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
            }
            else {
                livingUpdate = TransformUtil.findMethod(classNode, "localOnLivingUpdate", "()V");
                ret = TransformUtil.findFirstInstanceOfMethodCall(livingUpdate, 0, TransformUtil.remapMethodName("net/minecraft/client/entity/EntityPlayerSP", "func_184582_a", Type.getType("Lnet/minecraft/item/ItemStack;"), Type.getType("Lnet/minecraft/inventory/EntityEquipmentSlot;")), "(Lnet/minecraft/inventory/EntityEquipmentSlot;)Lnet/minecraft/item/ItemStack;", "net/minecraft/client/entity/EntityPlayerSP");
                if (ret == -1) {
                    throw new TransformerException("Could not locate required instructions");
                }
                final AbstractInsnNode insertAfter = livingUpdate.instructions.get(ret).getNext();
                livingUpdate.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "checkElytra", "(Lnet/minecraft/client/entity/EntityPlayerSP;)V", false));
                livingUpdate.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
            }
            return true;
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
