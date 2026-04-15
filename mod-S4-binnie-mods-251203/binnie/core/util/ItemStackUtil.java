// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.item.ItemStack;

public class ItemStackUtil
{
    public static boolean isItemEqual(final ItemStack a, final ItemStack b, final boolean matchDamage, final boolean matchNBT) {
        if (a.func_190926_b() || b.func_190926_b()) {
            return false;
        }
        if (a.func_77973_b() != b.func_77973_b()) {
            return false;
        }
        if (matchDamage && a.func_77981_g()) {
            if (a.func_77952_i() == 32767 || b.func_77952_i() == 32767) {
                return true;
            }
            if (a.func_77952_i() != b.func_77952_i()) {
                return false;
            }
        }
        return !matchNBT || ItemStack.func_77970_a(a, b);
    }
}
