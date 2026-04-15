// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.ClassNode;

public class TransformerRunicShieldingAllowBaublesCap extends Transformer
{
    private static final String CLASS = "thaumcraft.common.lib.crafting.InfusionRunicAugmentRecipe";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("thaumcraft.common.lib.crafting.InfusionRunicAugmentRecipe");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode match = TransformUtil.findMethod(classNode, "matches", "(Ljava/util/List;Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)Z");
            for (int offset = 0; (offset = TransformUtil.findFirstInstanceOfOpcode(match, offset, 193)) != -1; offset += 2) {
                final TypeInsnNode check = (TypeInsnNode)match.instructions.get(offset);
                if (check.desc.equals("baubles/api/IBauble")) {
                    final AbstractInsnNode insertAfter = match.instructions.get(offset).getNext();
                    match.instructions.insert(insertAfter, (AbstractInsnNode)new JumpInsnNode(154, ((JumpInsnNode)insertAfter).label));
                    match.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "shouldAllowRunicShield", "(Lnet/minecraft/item/ItemStack;)Z", false));
                    match.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 2));
                    return true;
                }
            }
            throw new RuntimeException("Could not locate required instructions");
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
