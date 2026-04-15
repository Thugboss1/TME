// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.ClassNode;

public class TransformerBaubleSlotChanged extends Transformer
{
    private static final String CLASS = "baubles.api.cap.BaublesContainer";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("baubles.api.cap.BaublesContainer");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode set = TransformUtil.findMethod(classNode, "setChanged", "(IZ)V");
            for (int ret = 0; (ret = TransformUtil.findFirstInstanceOfOpcode(set, ret, 177)) != -1; ret += 4) {
                final AbstractInsnNode insertAfter = set.instructions.get(ret).getPrevious();
                set.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "onBaubleChanged", "(Lnet/minecraft/entity/EntityLivingBase;)V", false));
                set.instructions.insert(insertAfter, (AbstractInsnNode)new FieldInsnNode(180, "baubles/api/cap/BaublesContainer", "player", "Lnet/minecraft/entity/EntityLivingBase;"));
                set.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
            }
            return true;
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
