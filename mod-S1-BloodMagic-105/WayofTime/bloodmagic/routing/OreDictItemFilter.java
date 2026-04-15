// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import net.minecraft.item.ItemStack;

public class OreDictItemFilter extends TestItemFilter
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
        if (filterStack.func_190926_b() || testStack.func_190926_b()) {
            return false;
        }
        final int[] filterIds = OreDictionary.getOreIDs(filterStack);
        final int[] testIds = OreDictionary.getOreIDs(testStack);
        if (filterIds.length <= 0 || testIds.length <= 0) {
            return false;
        }
        for (final int filterId : filterIds) {
            for (final int testId : testIds) {
                if (filterId == testId) {
                    return true;
                }
            }
        }
        return false;
    }
}
