// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

public class TransformerElytraServerCheck extends Transformer
{
    private static final String CLASS = "net.minecraft.network.NetHandlerPlayServer";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("net.minecraft.network.NetHandlerPlayServer");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode check = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/network/NetHandlerPlayServer", "func_147357_a", Type.VOID_TYPE, Type.getType("Lnet/minecraft/network/play/client/CPacketEntityAction;")), "(Lnet/minecraft/network/play/client/CPacketEntityAction;)V");
            final int ret = TransformUtil.findFirstInstanceOfMethodCall(check, 3, TransformUtil.remapMethodName("net/minecraft/entity/player/EntityPlayerMP", "func_184582_a", Type.getType("Lnet/minecraft/item/ItemStack;"), Type.getType("Lnet/minecraft/inventory/EntityEquipmentSlot;")), "(Lnet/minecraft/inventory/EntityEquipmentSlot;)Lnet/minecraft/item/ItemStack;", "net/minecraft/entity/player/EntityPlayerMP");
            if (ret != -1) {
                final AbstractInsnNode insertAfter = check.instructions.get(ret).getNext();
                check.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "checkElytra", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/EntityPlayerMP;)V", false));
                check.instructions.insert(insertAfter, (AbstractInsnNode)new FieldInsnNode(180, "net/minecraft/network/NetHandlerPlayServer", TransformUtil.remapFieldName("net/minecraft/network/NetHandlerPlayServer", "field_147369_b"), "Lnet/minecraft/entity/player/EntityPlayerMP;"));
                check.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                check.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 2));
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
