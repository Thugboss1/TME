// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.item.ItemStack;

public interface ICreativeItem extends ILeveledItem
{
    default boolean isCreative(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack);
        }
        return stack.func_77978_p().func_74767_n("Creative");
    }
    
    default ItemStack setCreativeTag(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, this.getMaxLevel(stack));
        }
        stack.func_77978_p().func_74757_a("Creative", true);
        return stack;
    }
}
