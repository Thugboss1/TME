// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraft.item.ItemStack;

public class ModIdItemFilter extends TestItemFilter
{
    @Override
    public boolean doStacksMatch(final ItemStack filterStack, final ItemStack testStack) {
        return this.getModID(filterStack).equalsIgnoreCase(this.getModID(testStack));
    }
    
    public String getModID(final ItemStack stack) {
        final String modid = stack.func_77973_b().getCreatorModId(stack);
        return (modid == null) ? "" : modid;
    }
}
