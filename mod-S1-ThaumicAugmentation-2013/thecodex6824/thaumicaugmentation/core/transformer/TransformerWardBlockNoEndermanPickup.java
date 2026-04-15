// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import thecodex6824.thaumicaugmentation.core.ThaumicAugmentationCore;

public class TransformerWardBlockNoEndermanPickup extends Transformer
{
    private static final String CLASS = "net.minecraft.entity.monster.EntityEnderman$AITakeBlock";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return !ThaumicAugmentationCore.getConfig().getBoolean("DisableWardFocus", "gameplay.ward", false, "") && transformedName.equals("net.minecraft.entity.monster.EntityEnderman$AITakeBlock");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode pickup = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/entity/monster/EntityEnderman$AITakeBlock", "func_75246_d", Type.VOID_TYPE, new Type[0]), "()V");
            boolean found = false;
            for (int ret = pickup.instructions.size(); (ret = TransformUtil.findLastInstanceOfOpcode(pickup, ret, 153)) != -1; ret -= 5, found = true) {
                final AbstractInsnNode insertAfter = pickup.instructions.get(ret);
                pickup.instructions.insert(insertAfter, (AbstractInsnNode)new JumpInsnNode(153, ((JumpInsnNode)insertAfter).label));
                pickup.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "checkWardGeneric", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false));
                pickup.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 6));
                pickup.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 2));
            }
            if (!found) {
                throw new TransformerException("Could not locate required instructions");
            }
            return true;
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
