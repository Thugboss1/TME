// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.item.ItemStack;

public interface ILeveledItem
{
    int getMaxLevel(final ItemStack p0);
    
    default int getLevel(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack);
        }
        return stack.func_77978_p().func_74771_c("Level");
    }
    
    default ItemStack setLevel(final ItemStack stack, final int level) {
        if (stack.func_77978_p() == null) {
            return this.setDefaultTag(stack, level);
        }
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        return stack;
    }
    
    default ItemStack setDefaultTag(final ItemStack stack) {
        return this.setDefaultTag(stack, 0);
    }
    
    ItemStack setDefaultTag(final ItemStack p0, final int p1);
}
