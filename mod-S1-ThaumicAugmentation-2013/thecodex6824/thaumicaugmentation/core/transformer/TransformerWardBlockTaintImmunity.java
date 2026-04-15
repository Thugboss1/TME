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
import thecodex6824.thaumicaugmentation.core.ThaumicAugmentationCore;

public class TransformerWardBlockTaintImmunity extends Transformer
{
    private static final String CLASS = "thaumcraft.common.blocks.world.taint.TaintHelper";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return !ThaumicAugmentationCore.getConfig().getBoolean("DisableWardFocus", "gameplay.ward", false, "") && transformedName.equals("thaumcraft.common.blocks.world.taint.TaintHelper");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode spread = TransformUtil.findMethod(classNode, "spreadFibres", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)V");
            final int offset = TransformUtil.findFirstInstanceOfMethodCall(spread, 0, TransformUtil.remapMethodName("net/minecraft/block/Block", "func_176195_g", Type.FLOAT_TYPE, Type.getType("Lnet/minecraft/block/state/IBlockState;"), Type.getType("Lnet/minecraft/world/World;"), Type.getType("Lnet/minecraft/util/math/BlockPos;")), "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F", "net/minecraft/block/Block");
            if (offset != -1) {
                final AbstractInsnNode insertAfter = spread.instructions.get(offset).getNext();
                spread.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(56, 10));
                spread.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(185, "net/minecraft/block/state/IBlockProperties", TransformUtil.remapMethodName("net/minecraft/block/state/IBlockProperties", "func_185887_b", Type.FLOAT_TYPE, Type.getType("Lnet/minecraft/world/World;"), Type.getType("Lnet/minecraft/util/math/BlockPos;")), "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F", true));
                spread.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 7));
                spread.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                spread.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 8));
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
