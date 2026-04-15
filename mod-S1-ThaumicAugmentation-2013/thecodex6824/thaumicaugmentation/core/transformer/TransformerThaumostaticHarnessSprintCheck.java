// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.core.transformer;

import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

public class TransformerThaumostaticHarnessSprintCheck extends Transformer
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
            final MethodNode sprint = TransformUtil.findMethod(classNode, TransformUtil.remapMethodName("net/minecraft/client/entity/EntityPlayerSP", "func_70031_b", Type.VOID_TYPE, Type.BOOLEAN_TYPE), "(Z)V");
            int ret = TransformUtil.findFirstInstanceOfOpcode(sprint, 0, 183);
            if (ret != -1) {
                final AbstractInsnNode insertAfter = sprint.instructions.get(ret).getPrevious();
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new InsnNode(95));
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "checkPlayerSprintState", "(Lnet/minecraft/client/entity/EntityPlayerSP;Z)Z", false));
            }
            else {
                ret = TransformUtil.findFirstInstanceOfMethodCall(sprint, 0, "setSprinting", "(Lapi/player/client/IClientPlayerAPI;Z)V", "api/player/client/ClientPlayerAPI");
                if (ret == -1) {
                    throw new TransformerException("Could not locate required instructions");
                }
                final AbstractInsnNode insertAfter = sprint.instructions.get(ret).getPrevious();
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new InsnNode(95));
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
                sprint.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/client/internal/TAHooksClient", "checkPlayerSprintState", "(Lnet/minecraft/client/entity/EntityPlayerSP;Z)Z", false));
            }
            return true;
        }
        catch (final Throwable anything) {
            this.error = new RuntimeException(anything);
            return false;
        }
    }
}
