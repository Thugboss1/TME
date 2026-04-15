// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import thaumicenergistics.api.ThEApi;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import appeng.api.config.TerminalStyle;
import appeng.api.config.SortOrder;
import java.util.EnumSet;
import thaumicenergistics.item.ItemDummyAspect;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;

public class ThEUtil
{
    public static int divide(final int x, final int y) {
        return (x == 0 || y == 0) ? 0 : (x / y);
    }
    
    public static ItemStack setAspect(final ItemStack stack, final Aspect aspect) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemDummyAspect)) {
            return stack;
        }
        final ItemDummyAspect item = (ItemDummyAspect)stack.func_77973_b();
        item.setAspect(stack, aspect);
        return stack;
    }
    
    public static <T extends Enum> T rotateEnum(final T e, final EnumSet options, final boolean backwards) {
        if (e == null || options == null) {
            return e;
        }
        int i = e.ordinal();
        if (i == 0) {
            i = (backwards ? (options.size() - 1) : 1);
        }
        else if (i >= options.size() - 1) {
            i = (backwards ? (i - 1) : 0);
        }
        else {
            i += (backwards ? -1 : 1);
        }
        final T next = (T)options.toArray()[i];
        return (T)(isInvalidSetting(next) ? rotateEnum((Enum)next, options, backwards) : next);
    }
    
    public static boolean isInvalidSetting(final Enum e) {
        return e == SortOrder.INVTWEAKS || e == TerminalStyle.FULL;
    }
    
    @Deprecated
    public static int getEssentiaCapacity(final ItemStack stack) {
        if (stack == null || !(stack.func_77973_b() instanceof IEssentiaContainerItem) || stack.func_77973_b().getRegistryName() == null) {
            return 0;
        }
        return ThEApi.instance().config().essentiaContainerCapacity().getOrDefault(stack.func_77973_b().getRegistryName().toString() + ":" + stack.func_77960_j(), 0);
    }
}
