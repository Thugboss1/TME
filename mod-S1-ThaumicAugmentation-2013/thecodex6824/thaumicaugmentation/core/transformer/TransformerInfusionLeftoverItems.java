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

public class TransformerInfusionLeftoverItems extends Transformer
{
    private static final String CLASS = "thaumcraft.common.tiles.crafting.TileInfusionMatrix";
    
    @Override
    public boolean needToComputeFrames() {
        return false;
    }
    
    @Override
    public boolean isTransformationNeeded(final String transformedName) {
        return transformedName.equals("thaumcraft.common.tiles.crafting.TileInfusionMatrix");
    }
    
    @Override
    public boolean transform(final ClassNode classNode, final String name, final String transformedName) {
        try {
            final MethodNode finish = TransformUtil.findMethod(classNode, "craftCycle", "()V");
            final int offset = TransformUtil.findLastInstanceOfMethodCall(finish, finish.instructions.size(), "getContainerItem", "(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;", "net/minecraft/item/Item");
            if (offset != -1) {
                final AbstractInsnNode insertAfter = finish.instructions.get(offset);
                finish.instructions.insert(insertAfter, (AbstractInsnNode)new MethodInsnNode(184, "thecodex6824/thaumicaugmentation/common/internal/TAHooksCommon", "getLeftoverInfusionIngredientStack", "(Lnet/minecraft/item/ItemStack;Ljava/lang/Object;)Lnet/minecraft/item/ItemStack;", false));
                finish.instructions.insert(insertAfter, (AbstractInsnNode)new FieldInsnNode(180, "thaumcraft/common/tiles/crafting/TileInfusionMatrix", "recipeOutput", "Ljava/lang/Object;"));
                finish.instructions.insert(insertAfter, (AbstractInsnNode)new VarInsnNode(25, 0));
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
