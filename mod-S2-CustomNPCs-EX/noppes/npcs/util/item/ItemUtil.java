// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util.item;

import noppes.npcs.util.item.matcher.ItemComplexMatcher;
import noppes.npcs.util.item.matcher.ItemNBTMatcher;
import noppes.npcs.util.item.matcher.ItemMetaMatcher;
import net.minecraft.item.ItemStack;
import noppes.npcs.util.item.matcher.ItemMatcher;

public class ItemUtil
{
    public static final ItemMatcher DEFAULT_MATCHER;
    
    public static boolean canMerge(final ItemStack stack1, final ItemStack stack2) {
        return stack1.func_77985_e() && isEquals(stack1, stack2);
    }
    
    public static boolean isEquals(final ItemStack stack1, final ItemStack stack2) {
        return isEquals(stack1, stack2, ItemUtil.DEFAULT_MATCHER);
    }
    
    public static boolean isEquals(final ItemStack stack1, final ItemStack stack2, final ItemMatcher matcher) {
        return stack1.func_77973_b() == stack2.func_77973_b() && matcher.match(stack1, stack2);
    }
    
    public static boolean isTagEquals(final ItemStack stack1, final ItemStack stack2) {
        return ItemStack.func_77970_a(stack1, stack2);
    }
    
    static {
        DEFAULT_MATCHER = new ItemComplexMatcher(new ItemMatcher[] { ItemMetaMatcher.DEFAULT, ItemNBTMatcher.DEFAULT });
    }
}
