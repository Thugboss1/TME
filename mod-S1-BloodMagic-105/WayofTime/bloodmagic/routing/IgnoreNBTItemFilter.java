// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import java.util.Iterator;
import net.minecraft.item.ItemStack;

public class IgnoreNBTItemFilter extends TestItemFilter
{
    @Override
    public boolean doesStackMatchFilter(final ItemStack testStack) {
        for (final ItemStack filterStack : this.requestList) {
            if (this.doStacksMatch(filterStack, testStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean doStacksMatch(final ItemStack filterStack, final ItemStack testStack) {
        return ItemStack.func_179545_c(filterStack, testStack);
    }
}
