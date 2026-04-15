// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.item.filtering;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IItemFilter
{
    boolean matches(@Nonnull final ItemStack p0);
}
