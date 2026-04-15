// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.item;

import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraft.item.ItemStack;

public class MorphicArmorWrappingTEISR extends MorphicWrappingTEISR
{
    public void func_179022_a(final ItemStack stack) {
        if (MorphicArmorHelper.hasMorphicArmor(stack)) {
            final ItemStack item = MorphicArmorHelper.getMorphicArmor(stack);
            item.func_77973_b().getTileEntityItemStackRenderer().func_179022_a(item);
        }
        else {
            stack.func_77973_b().getTileEntityItemStackRenderer().func_179022_a(stack);
        }
    }
}
