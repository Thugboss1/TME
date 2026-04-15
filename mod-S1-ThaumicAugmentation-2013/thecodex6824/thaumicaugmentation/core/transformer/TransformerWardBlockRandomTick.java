// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import thecodex6824.thaumicaugmentation.core.ThaumicAugmentationCore;

public class TransformerWardBlockRandomTick extends Transformer
{
    private static final String CLASS = "net.minecraft.world.WorldServer";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return !ThaumicAugmentationCore.getConfig().getBoolean("DisableWardFocus", "gameplay.ward", false, "") && transformedName.equals("net.minecraft.world.WorldServer");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode update = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/world/WorldServer", "func_147456_g", Type.VOID_TYPE, new Type[0]), "()V");
            final int ret = TransformUtil.findFirstInstanceOfMethodCall(update, 0, TransformUtil.remapMethodName("net/minecraft/block/Block", "func_180645_a", Type.VOID_TYPE, Type.getType("Lnet/minecraft/world/World;"), Type.getType("Lnet/minecraft/util/math/BlockPos;"), Type.getType("Lnet/minecraft/block/state/IBlockState;"), Type.getType("Ljava/util/Random;")), "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V", "net/minecraft/block/Block");
            final int blockpos = TransformUtil.findLastInstanceOfMethodCall(update, ret, "<init>", "(III)V", "net/minecraft/util/math/BlockPos");
            if (ret != -1 && blockpos != -1) {
                final AbstractInsnNode insertAfter = update.instructions.get(ret).getPrevious();
                final AbstractInsnNode blockPosInit = update.instructions.get(blockpos);
                final LabelNode label = new LabelNode();
                update.instructions.insert(insertAfter.getNext(), (AbstractInsnNode)label);
                update.instructions.insert(blockPosInit, (AbstractInsnNode)new VarInsnNode(25, 19));
                update.instructions.insert(blockPosInit, (AbstractInsnNode)new VarInsnNode(58, 19));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new FieldInsnNode(180, "net/minecraft/world/WorldServer", TransformUtil.remapFieldName("net/minecraft/world/WorldServer", "field_73012_v"), "Ljava/util/Random;"));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 17));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 19));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 18));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new JumpInsnNode(153, label));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(21, 20));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new InsnNode(87));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(54, 20));
                update.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "checkWardRandomTick", "(Lnet/minecraft/world/WorldServer;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)Z", false));
                return true;
            }
            throw new TransformerException("Could not locate required instructions, locations: " + ret + ", " + blockpos);
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
