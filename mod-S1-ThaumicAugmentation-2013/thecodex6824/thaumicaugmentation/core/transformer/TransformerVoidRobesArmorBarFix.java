// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.ClassNode;

public class TransformerVoidRobesArmorBarFix extends Transformer
{
    private static final String CLASS = "thaumcraft.common.items.armor.ItemVoidRobeArmor";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("thaumcraft.common.items.armor.ItemVoidRobeArmor");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode disp = TransformUtil.findMethod(classNode, "getArmorDisplay", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/item/ItemStack;I)I");
            final int offset = TransformUtil.findFirstInstanceOfOpcode(disp, 0, 172);
            if (offset != -1) {
                final AbstractInsnNode insertAfter = disp.instructions.get(offset).getPrevious();
                disp.instructions.insert(insertAfter, (AbstractInsnNode)new InsnNode(3));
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
