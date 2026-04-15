// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util.item.matcher;

import net.minecraft.item.ItemStack;

public enum ItemNBTMatcher implements ItemMatcher
{
    DEFAULT {
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return ItemStack.func_77970_a(stack1, stack2);
        }
    }, 
    IGNORE {
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return true;
        }
    };
}
