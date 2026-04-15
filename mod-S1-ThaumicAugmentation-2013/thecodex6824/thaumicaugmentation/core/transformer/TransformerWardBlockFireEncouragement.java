// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.ClassNode;
import thecodex6824.thaumicaugmentation.core.ThaumicAugmentationCore;

public class TransformerWardBlockFireEncouragement extends Transformer
{
    private static final String CLASS = "net.minecraft.block.Block";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return !ThaumicAugmentationCore.getConfig().getBoolean("DisableWardFocus", "gameplay.ward", false, "") && transformedName.equals("net.minecraft.block.Block");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode fire = TransformUtil.findMethod(classNode, "getFireSpreadSpeed", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)I");
            boolean found = false;
            for (int ret = 0; (ret = TransformUtil.findFirstInstanceOfOpcode(fire, ret, 172)) != -1; ret += 4, found = true) {
                final AbstractInsnNode insertAfter = fire.instructions.get(ret).getPrevious();
                fire.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "checkWardFireEncouragement", "(ILnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I", false));
                fire.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 2));
                fire.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 1));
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
