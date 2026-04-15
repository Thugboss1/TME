// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util.item.matcher;

import net.minecraft.item.ItemStack;

public enum ItemMetaMatcher implements ItemMatcher
{
    DEFAULT {
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return !stack1.func_77981_g() || ItemMetaMatcher$1.EQUAL.match(stack1, stack2);
        }
    }, 
    EQUAL {
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return stack1.func_77952_i() == stack2.func_77952_i();
        }
    }, 
    IGNORE {
        @Override
        public boolean match(final ItemStack stack1, final ItemStack stack2) {
            return true;
        }
    };
}
