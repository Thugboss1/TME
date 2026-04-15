// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util.item.matcher;

import net.minecraft.item.ItemStack;

public class ItemComplexMatcher implements ItemMatcher
{
    private final ItemMatcher[] matchers;
    
    public ItemComplexMatcher(final ItemMatcher... matchers) {
        this.matchers = matchers;
    }
    
    @Override
    public boolean match(final ItemStack stack1, final ItemStack stack2) {
        for (final ItemMatcher matcher : this.matchers) {
            if (!matcher.match(stack1, stack2)) {
                return false;
            }
        }
        return true;
    }
}
