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

public class TransformerEldritchGuardianFog extends Transformer
{
    private static final String CLASS = "thaumcraft.common.entities.monster.EntityEldritchGuardian";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("thaumcraft.common.entities.monster.EntityEldritchGuardian");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode check = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/entity/Entity", "func_70071_h_", Type.VOID_TYPE, new Type[0]), "()V");
            final int ret = TransformUtil.findFirstInstanceOfOpcode(check, 0, 159);
            if (ret != -1) {
                final JumpInsnNode insertAfter = (JumpInsnNode)check.instructions.get(ret);
                check.instructions.insert((AbstractInsnNode)insertAfter, (AbstractInsnNode)new JumpInsnNode(154, insertAfter.label));
                check.instructions.insert((AbstractInsnNode)insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "isInOuterLands", "(Lnet/minecraft/entity/Entity;)Z", false));
                check.instructions.insert((AbstractInsnNode)insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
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
